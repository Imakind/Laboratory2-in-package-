package com.akzhan.springmvc.lab2;

import java.math.BigInteger;
import java.util.Scanner;

public class ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        BigInteger sum = BigInteger.ONE;
        for(int i=n;i>=2;i--){
            sum = sum.multiply(BigInteger.valueOf(i));
        }
        System.out.println(sum.toString());
    }
}
