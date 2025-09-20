package com.akzhan.springmvc.lab2;

import java.util.ArrayList;
import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String[] str = line.trim().split("\\s+");
        int x = sc.nextInt();
        ArrayList<Integer> numbers = new ArrayList<>();
        for (String p : str){
            if(Integer.parseInt(p)==x) System.out.println("bar");
        }
    }
}
