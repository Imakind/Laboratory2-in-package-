package com.akzhan.springmvc.lab2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String[] str = line.trim().split("\\s+");
        List<Integer> number = new ArrayList<>();
        int sum = 0;
        for(String p : str){
            sum += Integer.parseInt(p);
        }
        System.out.println(sum);
    }
}
