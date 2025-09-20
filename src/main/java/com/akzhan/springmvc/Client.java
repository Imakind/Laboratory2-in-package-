package com.akzhan.springmvc;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;

public class Client {
    public static void main(String[] args) throws Exception {
        String host = System.getenv().getOrDefault("SERVER_HOST", "server");
        int tcpPort = Integer.parseInt(System.getenv().getOrDefault("TCP_PORT", "5000"));
        int udpPort = Integer.parseInt(System.getenv().getOrDefault("UDP_PORT", "5001"));
        String message = System.getenv().getOrDefault("MESSAGE", "Hello from Client!");

        // TCP
        Instant t1 = Instant.now();
        String tcpResp = sendTcp(host, tcpPort, message);
        long tcpMs = Duration.between(t1, Instant.now()).toMillis();

        // UDP
        Instant u1 = Instant.now();
        String udpResp = sendUdp(host, udpPort, message, 2000);
        long udpMs = Duration.between(u1, Instant.now()).toMillis();

        System.out.println("=== RESULTS ===");
        System.out.println("TCP: " + tcpMs + " ms, resp=" + tcpResp);
        System.out.println("UDP: " + udpMs + " ms, resp=" + udpResp);
        System.out.println("Note: UDP без установления соединения; возможна потеря пакетов и порядок не гарантирован.");
    }

    static String sendTcp(String host, int port, String msg) {
        try (Socket s = new Socket(host, port);
             PrintWriter out = new PrintWriter(new OutputStreamWriter(s.getOutputStream(), StandardCharsets.UTF_8), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream(), StandardCharsets.UTF_8))) {
            out.println(msg);
            return in.readLine();
        } catch (IOException e) {
            return "TCP ERROR: " + e.getMessage();
        }
    }

    static String sendUdp(String host, int port, String msg, int timeoutMs) {
        try (DatagramSocket ds = new DatagramSocket()) {
            ds.setSoTimeout(timeoutMs);
            byte[] data = msg.getBytes(StandardCharsets.UTF_8);
            InetAddress addr = InetAddress.getByName(host);
            ds.send(new DatagramPacket(data, data.length, addr, port));
            byte[] buf = new byte[2048];
            DatagramPacket resp = new DatagramPacket(buf, buf.length);
            ds.receive(resp);
            return new String(resp.getData(), resp.getOffset(), resp.getLength(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            return "UDP ERROR: " + e.getMessage();
        }
    }
}
