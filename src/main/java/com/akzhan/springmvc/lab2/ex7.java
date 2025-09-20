package com.akzhan.springmvc.lab2;

import java.util.Scanner;

public class ex7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder s = new StringBuilder();
        s = s.append(str);
        System.out.println(s.reverse().toString());
    }
}
