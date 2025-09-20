package com.akzhan.springmvc.lab2;

import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        int n = 0;
        for(int i=0;i<a.length();i++){
            switch(a.toLowerCase().charAt(i)){
                case 'a': n++; break;
                case 'i': n++; break;
                case 'e': n++; break;
                case 'o': n++; break;
                case 'u': n++;
                break;
            }
        }
        System.out.println(n);
    }
}
