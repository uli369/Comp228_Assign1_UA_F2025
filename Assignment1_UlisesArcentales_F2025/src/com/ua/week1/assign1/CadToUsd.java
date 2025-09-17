package com.ua.week1.assign1;

import java.util.Scanner;

public class CadToUsd {

    public void run(Scanner sc) {
        System.out.print("Enter amount in CAD: ");
        double cad = sc.nextDouble();

        double rate = 0.73;
        double usd = cad * rate;

        System.out.println(cad + " CAD = " + usd + " USD");
    }
}
