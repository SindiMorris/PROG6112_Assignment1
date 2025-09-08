/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.seriesmodel;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */

//Class represent a model of a TV series which will storeID,name,age restriction and number of episodes
public class SeriesModel {
    public String Id;
    public String Name;
    public int Age;//minimun viewer age
    public int Episodes;

    //Constructor with parameters that are used to create a SeriesModel with all the details
    public SeriesModel(String id, String name,int age,int episodes){
        this.Id = id;
        this.Name = name;
        this.Age = age;
        this.Episodes = episodes;
    }
    
    public SeriesModel(){}
    //Getter and Setter for ID
    public String getId() { return Id; }
    public void setId(String id) { this.Id = id; }

    //Getter and Setter for Name
    public String getName() { return Name; }
    public void setName(String name) { this.Name = name; }

    //Getter and Setter for AgeRestriction
    public int getAgeRestriction() { return Age; }
    public void setAgeRestriction(int age) { this.Age = age; }

    //Getter and Setter for Episodes
    public int getEpisodes() { return Episodes; }
    public void setEpisodes(int episodes) { this.Episodes = episodes; }

// Main class to run the TV Series Management Application
public static void main(String[] args) {
     // Create an instance of Series (manages the list of series)
    Series seriesApp = new Series();
    // Scanner for user input
    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter (1) or any other key to exit");
        String validate = scanner.nextLine();

        if (!validate.equals("1")) {
            System.out.println("Exiting...");
            return;
        }
    // Main program loop (keeps running until user chooses Exit)
    while(true) {
        // Displaying menu options
        System.out.println("\n==== TV Series Management Application ====");
        System.out.println("1. Capture New Series");
        System.out.println("2. Search Series");
        System.out.println("3. Update Series");
        System.out.println("4. Delete Series");
        System.out.println("5. View Series Report - 2025");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");

        // Read user choice as a string
        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                // Add a new series
                seriesApp.captureNewSeries(scanner);
                break;
            case "2":
                // Search for a series
                seriesApp.searchSeries(scanner);
                break;
            case "3":
                // Update a series
                seriesApp.updateSeries(scanner);
                break;
            case "4":
                // Delete a series
                seriesApp.deleteSeries(scanner);
                break;
            case "5":
                // View all captured series
                seriesApp.viewSeriesReport();
                break;
            case "6":
                // Exit program
                System.out.println("Exiting...");
                return;
            default:
                // Handle invalid choices
                System.out.println("Invalid choice, try again.");
        }
    }
}
}





   
