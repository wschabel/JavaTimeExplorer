package com.javatimeexplorer;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.Instant;

public class TimeTools {

    public void showCurrentDateAndTime() {
        LocalDateTime dateTime = LocalDateTime.now();
        LocalDate date = dateTime.toLocalDate();
        LocalTime time = dateTime.toLocalTime().withNano(0);

        System.out.println("Current Date and Time");
        System.out.println("------------------------------");

        System.out.println("Current Date: " + date);
        System.out.println("Current Time: " + time);
        System.out.println("Current Date and Time: " + dateTime.withNano(0));
    }

    public void formatDate() {
        LocalDate date = LocalDate.now();

        DateTimeFormatter shortFormat =
                DateTimeFormatter.ofPattern("MM/dd/yyyy");

        DateTimeFormatter longFormat =
                DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy");

        System.out.println("Date Formatting");
        System.out.println("------------------------------");

        System.out.println("Default Format: " + date);
        System.out.println("Short Format: " + date.format(shortFormat));
        System.out.println("Long Format: " + date.format(longFormat));
    }

    public void parseDate(Scanner scanner) {
        System.out.println("Date Parsing");
        System.out.println("------------------------------");

        DateTimeFormatter inputFormat =
                DateTimeFormatter.ofPattern("MM/dd/uuuu")
                        .withResolverStyle(ResolverStyle.STRICT);

        DateTimeFormatter outputFormat =
                DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy");

        System.out.print("Enter a date using MM/dd/yyyy format: ");
        String input = scanner.nextLine().trim();

        try {
            LocalDate date = LocalDate.parse(input, inputFormat);

            System.out.println("You entered: " + date.format(outputFormat));
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Please use MM/dd/yyyy format.");
        }
    }

    public void calculateDateDifference(Scanner scanner) {
        System.out.println("Age or Event Difference Calculator");
        System.out.println("------------------------------");

        DateTimeFormatter inputFormat =
                DateTimeFormatter.ofPattern("MM/dd/uuuu")
                        .withResolverStyle(ResolverStyle.STRICT);

        System.out.print("Enter a past date using MM/dd/yyyy format: ");
        String input = scanner.nextLine().trim();

        try {
            LocalDate pastDate = LocalDate.parse(input, inputFormat);
            LocalDate today = LocalDate.now();

            if (pastDate.isAfter(today)) {
                System.out.println("Please enter a date that is not in the future.");
                return;
            }

            Period difference = Period.between(pastDate, today);

            System.out.println("\nTime since that date:");
            System.out.println(difference.getYears() + " years, "
                    + difference.getMonths() + " months, and "
                    + difference.getDays() + " days");

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Please use MM/dd/yyyy format.");
        }
    }

    public void countdownToFutureDate(Scanner scanner) {
        System.out.println("Countdown to a Future Date");
        System.out.println("------------------------------");

        DateTimeFormatter inputFormat =
                DateTimeFormatter.ofPattern("MM/dd/uuuu")
                        .withResolverStyle(ResolverStyle.STRICT);

        System.out.print("Enter a future date using MM/dd/yyyy format: ");
        String input = scanner.nextLine().trim();

        try {
            LocalDate futureDate = LocalDate.parse(input, inputFormat);
            LocalDate today = LocalDate.now();

            if (futureDate.isBefore(today)) {
                System.out.println("The entered date is in the past.");
                return;
            }

            long daysRemaining = ChronoUnit.DAYS.between(today, futureDate);

            System.out.println("\nDays until that date: " + daysRemaining);

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Please use MM/dd/yyyy format.");
        }
    }

    public void calculateTimeDuration(Scanner scanner) {
        System.out.println("Time Duration Calculator");
        System.out.println("------------------------------");

        DateTimeFormatter inputFormat =
                DateTimeFormatter.ofPattern("HH:mm")
                        .withResolverStyle(ResolverStyle.STRICT);

        System.out.print("Enter start time using HH:mm format: ");
        String startInput = scanner.nextLine().trim();

        System.out.print("Enter end time using HH:mm format: ");
        String endInput = scanner.nextLine().trim();

        try {
            LocalTime startTime = LocalTime.parse(startInput, inputFormat);
            LocalTime endTime = LocalTime.parse(endInput, inputFormat);

            if (endTime.isBefore(startTime)) {
                System.out.println("End time cannot be before start time.");
                return;
            }

            Duration duration = Duration.between(startTime, endTime);

            System.out.println("\nDuration:");
            System.out.println(duration.toHours() + " hours and "
                    + duration.toMinutesPart() + " minutes");

        } catch (DateTimeParseException e) {
            System.out.println("Invalid time. Please use HH:mm format.");
        }
    }

    public void convertTimeZones(Scanner scanner) {
        System.out.println("Time Zone Converter");
        System.out.println("------------------------------");

        DateTimeFormatter inputFormat =
                DateTimeFormatter.ofPattern("MM/dd/uuuu HH:mm")
                        .withResolverStyle(ResolverStyle.STRICT);

        DateTimeFormatter outputFormat =
                DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy h:mm a");

        System.out.print("Enter meeting date and time (MM/dd/yyyy HH:mm): ");
        String input = scanner.nextLine().trim();

        try {
            LocalDateTime meetingTime =
                    LocalDateTime.parse(input, inputFormat);

            ZonedDateTime chicago =
                    meetingTime.atZone(ZoneId.of("America/Chicago"));

            ZonedDateTime newYork =
                    chicago.withZoneSameInstant(ZoneId.of("America/New_York"));

            ZonedDateTime losAngeles =
                    chicago.withZoneSameInstant(ZoneId.of("America/Los_Angeles"));

            ZonedDateTime london =
                    chicago.withZoneSameInstant(ZoneId.of("Europe/London"));

            ZonedDateTime tokyo =
                    chicago.withZoneSameInstant(ZoneId.of("Asia/Tokyo"));

            System.out.println("\nMeeting Time:");
            System.out.println("Chicago: " + chicago.format(outputFormat));
            System.out.println("New York: " + newYork.format(outputFormat));
            System.out.println("Los Angeles: " + losAngeles.format(outputFormat));
            System.out.println("London: " + london.format(outputFormat));
            System.out.println("Tokyo: " + tokyo.format(outputFormat));

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date or time. Please use MM/dd/yyyy HH:mm format.");
        }
    }

    public void showInstantTimestamp() {
        System.out.println("Current Instant");
        System.out.println("------------------------------");

        Instant now = Instant.now();

        System.out.println(now);

        System.out.println("\nAn Instant is useful for timestamps, logs, APIs, "
                + "and databases because it represents a specific moment in time.");
    }
}
