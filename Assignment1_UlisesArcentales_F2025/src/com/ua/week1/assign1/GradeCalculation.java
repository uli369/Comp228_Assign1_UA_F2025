package com.ua.week1.assign1;

import java.util.Scanner;

public class GradeCalculation {

    public void run(Scanner sc) {
        int[] marks = new int[6];
        float total = 0;

        
        for (int i = 0; i < 6; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            total += marks[i];
        }

        
        float avg = total / 6;

        
        System.out.println("Total = " + total + ", Average = " + avg);

        if (avg >= 90) {
            System.out.println("Grade: A+");
        } else if (avg >= 80) {
            System.out.println("Grade: A");
        } else if (avg >= 70) {
            System.out.println("Grade: B");
        } else if (avg >= 60) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: F");
        }
    }
}
