/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seriesmodel;

import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
// The Series class manages a list of SeriesModel objects.
// It allows capturing, searching, updating, deleting, and viewing reports of series.
import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    private ArrayList<SeriesModel> seriesList;

    // Constructor
    public Series() {
        seriesList = new ArrayList<>();
    }

    // Capture a new series
    public void captureNewSeries(Scanner scanner) {
        System.out.print("Enter Series ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Series Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age Restriction: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Number of Episodes: ");
        int episodes = Integer.parseInt(scanner.nextLine());

        SeriesModel newSeries = new SeriesModel(id, name, age, episodes);
        seriesList.add(newSeries);

        System.out.println("Series captured successfully!");
    }

    // View series report (loop through all series)
    public void viewSeriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series found. Please capture a series first.");
            return;
        }

        System.out.println("\n======= Series Report - 2025 =======\n");

        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel s = seriesList.get(i);

            System.out.println("Series " + (i + 1));
            System.out.println("====================================");
            System.out.println("SERIES ID: " + s.getId());
            System.out.println("SERIES NAME: " + s.getName());
            System.out.println("SERIES AGE RESTRICTION: " + s.getAgeRestriction());
            System.out.println("NUMBER OF EPISODES: " + s.getEpisodes());
            System.out.println("====================================\n");
        }

        System.out.println("Enter (1) to launch menu or any other key to exit");
    }

    // Stub methods for now
    public void searchSeries(Scanner scanner) {
        System.out.println("Search function not implemented yet.");
    }

    public void updateSeries(Scanner scanner) {
        System.out.println("Update function not implemented yet.");
    }

    public void deleteSeries(Scanner scanner) {
        System.out.println("Delete function not implemented yet.");
    }
}
