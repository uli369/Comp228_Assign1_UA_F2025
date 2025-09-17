package com.ua.week1.assign1;

import java.util.Scanner;

public class MilesToKilometers {

    public void run(Scanner sc) {
        System.out.print("Enter distance in miles: ");
        double miles = sc.nextDouble();

        
        double km = miles * 1.60934;

        System.out.println(miles + " miles = " + km + " kilometers");
    }
}
