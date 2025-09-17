package com.ua.week1.assign1;

import java.util.Scanner;

public class LitersToGallons {

    public void run(Scanner sc) {
        System.out.print("Enter volume in liters: ");
        double liters = sc.nextDouble();

        
        double gallons = liters * 0.264172;

        System.out.println(liters + " liters = " + gallons + " gallons");
    }
}
