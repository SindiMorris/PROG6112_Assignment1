/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seriesmodel;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class Main {
   public static void main(String[] args) {
    Series seriesApp = new Series();
    Scanner scanner = new Scanner(System.in);

    while(true) {
        System.out.println("\n==== TV Series Management Application ====");
        System.out.println("1. Capture New Series");
        System.out.println("2. Search Series");
        System.out.println("3. Update Series");
        System.out.println("4. Delete Series");
        System.out.println("5. View Series Report");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                seriesApp.captureNewSeries(scanner);
                break;
            case "2":
                seriesApp.searchSeries(scanner);
                break;
            case "3":
                seriesApp.updateSeries(scanner);
                break;
            case "4":
                seriesApp.deleteSeries(scanner);
                break;
            case "5":
                seriesApp.viewSeriesReport();
                break;
            case "6":
                System.out.println("Exiting...");
                return;
            default:
                System.out.println("Invalid choice, try again.");
        }
    }
}
}
