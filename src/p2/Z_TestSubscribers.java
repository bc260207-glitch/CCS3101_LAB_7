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
        
        System.out.println("--- Newspaper Subscription System ---");
        String continueChoice = "";
        do {
        	
            System.out.print("\nEnter subscriber's street address (or type 'exit' to finish): ");
            String address = input.nextLine();

            NewspaperSubscriber tempCheck = new WeekdaySubscriber(address); 
            boolean exists = false;
            for (NewspaperSubscriber sub : subscribers) {
                if (sub.equals(tempCheck)) {
                    exists = true;
                    break;
                }
            }
            
            if (exists) {
                System.out.println("Error: A subscription already exists for this street address!");
            } else {
            	if (address.isEmpty()) {
                    System.out.println("Address cannot be empty. Please try again.\n");
                } else {
                    System.out.println("Select service type:");
                    System.out.println("1. Seven Day Subscriber (RM4.50/week)");
                    System.out.println("2. Weekday Subscriber (RM3.50/week)");
                    System.out.println("3. Weekend Subscriber (RM2.00/week)");
                    System.out.print("Enter choice (1-3): ");

                    String choice = input.nextLine();
                    NewspaperSubscriber newSub = null;

                    switch (choice) {
                        case "1":
                            newSub = new SevenDaySubscriber(address);
                            break;
                        case "2":
                            newSub = new WeekdaySubscriber(address);
                            break;
                        case "3":
                            newSub = new WeekendSubscriber(address);
                            break;
                        default:
                            System.out.println("Invalid service type. Please try again.\n");
                            break;
                    }

                    if (newSub != null) {
                    	subscribers.add(newSub);
                        System.out.println("Subscription added successfully!");
                    }
                }
            }
             
            System.out.print("Add another subscriber? (Y/N): ");
            continueChoice = input.nextLine();
        } while (continueChoice.equalsIgnoreCase("Y"));

        System.out.println("\n=== All Newspaper Subscribers ===");
        for (NewspaperSubscriber sub : subscribers) {
            System.out.println(sub.toString());
        }

        input.close();
    }
}