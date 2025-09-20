package com.akzhan.springmvc.lab2;

import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(i + "*" + n + "=" + n*i);
        }
    }
}
