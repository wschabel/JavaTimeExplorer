package com.javatimeexplorer;

import java.util.Scanner;

public class Menu {

    private final Scanner scanner = new Scanner(System.in);
    private final TimeTools timeTools = new TimeTools();

    public void start() {
        boolean running = true;

        while (running) {
            printMenu();

            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();

            System.out.println();

            switch (choice) {
                case "1" -> timeTools.showCurrentDateAndTime();
                case "2" -> timeTools.formatDate();
                case "3" -> timeTools.parseDate(scanner);
                case "4" -> timeTools.calculateDateDifference(scanner);
                case "5" -> timeTools.countdownToFutureDate(scanner);
                case "6" -> timeTools.calculateTimeDuration(scanner);
                case "7" -> timeTools.convertTimeZones(scanner);
                case "8" -> timeTools.showInstantTimestamp();
                case "9" -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid menu option.");
            }

            System.out.println();
        }

        scanner.close();
    }

    private void printMenu() {
        System.out.println("Java Time Explorer");
        printDivider();

        System.out.println("1. Show current date and time");
        System.out.println("2. Format a date");
        System.out.println("3. Parse a date from text");
        System.out.println("4. Calculate age or event difference");
        System.out.println("5. Countdown to a future date");
        System.out.println("6. Calculate time duration");
        System.out.println("7. Convert time zones");
        System.out.println("8. Show current timestamp");
        System.out.println("9. Exit");

        printDivider();
    }

    private void printDivider() {
        System.out.println("------------------------------");
    }
}