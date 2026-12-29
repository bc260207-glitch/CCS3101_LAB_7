package p2;

import java.util.*;
import java.io.*;
import java.net.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Z_TestSubscribers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<NewspaperSubscriber> subscribers = new ArrayList<>();

        while (true) {
            System.out.print("Enter subscriber's street address (or type 'exit' to finish): ");
            String address = input.nextLine().trim();

            if (address.equalsIgnoreCase("exit")) {
                break;
            }
            if (address.isEmpty()) {
                System.out.println("Address cannot be empty. Please try again.\n");
                continue;
            }

            System.out.println("Select service type:");
            System.out.println("1. Seven Day Subscriber (RM4.50/week)");
            System.out.println("2. Weekday Subscriber (RM3.50/week)");
            System.out.println("3. Weekend Subscriber (RM2.00/week)");
            System.out.print("Enter choice (1-3): ");

            int choice;
            try {
                choice = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter 1, 2, or 3.\n");
                continue;
            }

            NewspaperSubscriber newSub;
            switch (choice) {
                case 1:
                    newSub = new SevenDaySubscriber(address);
                    break;
                case 2:
                    newSub = new WeekdaySubscriber(address);
                    break;
                case 3:
                    newSub = new WeekendSubscriber(address);
                    break;
                default:
                    System.out.println("Invalid service type. Please try again.\n");
                    continue;
            }

            if (subscribers.contains(newSub)) {
                System.out.println("Error: This street address already has a subscription. Duplicate entry rejected.\n");
            } else {
                subscribers.add(newSub);
                System.out.println("Subscription added successfully!\n");
            }
        }

        System.out.println("\n=== All Newspaper Subscribers ===");
        for (NewspaperSubscriber sub : subscribers) {
            System.out.println(sub.toString());
        }

        input.close();
    }
}