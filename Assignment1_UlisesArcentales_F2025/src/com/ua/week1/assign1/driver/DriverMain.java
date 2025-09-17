package com.ua.week1.assign1.driver;

import java.util.Scanner;
import com.ua.week1.assign1.GradeCalculation;
import com.ua.week1.assign1.MilesToKilometers;
import com.ua.week1.assign1.LitersToGallons;
import com.ua.week1.assign1.CadToUsd;

public class DriverMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Grade Calculation");
            System.out.println("2. Miles to Kilometers");
            System.out.println("3. Liters to Gallons");
            System.out.println("4. CAD to USD");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    GradeCalculation gc = new GradeCalculation();
                    gc.run(sc);
                    break;
                case 2:
                    MilesToKilometers mk = new MilesToKilometers();
                    mk.run(sc);
                    break;
                case 3:
                    LitersToGallons lg = new LitersToGallons();
                    lg.run(sc);
                    break;
                case 4:
                    CadToUsd cu = new CadToUsd();
                    cu.run(sc);
                    break;
                case 0:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}
