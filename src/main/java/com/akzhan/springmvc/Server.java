package com.akzhan.springmvc;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;

public class Server {
    static final int TCP_PORT = Integer.parseInt(System.getenv().getOrDefault("TCP_PORT", "5000"));
    static final int UDP_PORT = Integer.parseInt(System.getenv().getOrDefault("UDP_PORT", "5001"));
    static final int HTTP_PORT = Integer.parseInt(System.getenv().getOrDefault("HTTP_PORT", "8081"));

    static final AtomicLong tcpCount = new AtomicLong();
    static final AtomicLong udpCount = new AtomicLong();

    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(3);
        pool.submit(Server::runTcp);
        pool.submit(Server::runUdp);
        pool.submit(Server::runHttp);
        System.out.printf("[SERVER] started. tcp=%d, udp=%d, http=%d%n", TCP_PORT, UDP_PORT, HTTP_PORT);
    }

    // ===== TCP echo =====
    static void runTcp() {
        try (ServerSocket ss = new ServerSocket(TCP_PORT)) {
            System.out.println("[TCP] listening on " + TCP_PORT);
            while (true) {
                Socket s = ss.accept();
                new Thread(() -> handleTcpClient(s)).start();
            }
        } catch (IOException e) {
            System.err.println("[TCP] failed: " + e.getMessage());
        }
    }
    static void handleTcpClient(Socket socket) {
        try (socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)) {
            String line = in.readLine();
            tcpCount.incrementAndGet();
            System.out.printf("[TCP] %s -> %s%n", socket.getRemoteSocketAddress(), line);
            out.println("TCP ECHO: " + line);
        } catch (IOException e) {
            System.err.println("[TCP] client error: " + e.getMessage());
        }
    }

    // ===== UDP echo =====
    static void runUdp() {
        byte[] buf = new byte[2048];
        try (DatagramSocket ds = new DatagramSocket(UDP_PORT)) {
            System.out.println("[UDP] listening on " + UDP_PORT);
            while (true) {
                DatagramPacket pkt = new DatagramPacket(buf, buf.length);
                ds.receive(pkt);
                String msg = new String(pkt.getData(), pkt.getOffset(), pkt.getLength(), StandardCharsets.UTF_8);
                udpCount.incrementAndGet();
                System.out.printf("[UDP] %s -> %s%n", pkt.getSocketAddress(), msg);
                byte[] out = ("UDP ECHO: " + msg).getBytes(StandardCharsets.UTF_8);
                ds.send(new DatagramPacket(out, out.length, pkt.getAddress(), pkt.getPort()));
            }
        } catch (IOException e) {
            System.err.println("[UDP] failed: " + e.getMessage());
        }
    }

    // ===== HTTP status =====
    static void runHttp() {
        try {
            HttpServer http = HttpServer.create(new InetSocketAddress(HTTP_PORT), 0);
            http.createContext("/status", Server::handleStatus);
            http.setExecutor(Executors.newCachedThreadPool());
            http.start();
            System.out.println("[HTTP] listening on " + HTTP_PORT + " (GET /status)");
        } catch (IOException e) {
            System.err.println("[HTTP] failed: " + e.getMessage());
        }
    }
    static void handleStatus(HttpExchange ex) throws IOException {
        String json = """
                {"time":"%s","tcpCount":%d,"udpCount":%d}
                """.formatted(Instant.now(), tcpCount.get(), udpCount.get());
        byte[] body = json.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        ex.sendResponseHeaders(200, body.length);
        try (OutputStream os = ex.getResponseBody()) { os.write(body); }
    }
}
