package com.akzhan.springmvc.lab2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class ex8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String[] str = line.trim().split("\\s+");

        List<Integer> number = new ArrayList<>();
        for (String p : str) {
            number.add(Integer.parseInt(p));
        }

        int max = Collections.max(number);
        System.out.println(max);
    }
}
