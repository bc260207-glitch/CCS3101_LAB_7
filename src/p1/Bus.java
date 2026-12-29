package p1;

import java.io.*;
import java.util.*;

public class Bus extends Vehicle implements Taxable, printObject {
    private int noOfSeat;

    public Bus(String regNo, double value, int noOfSeat) {
        super(regNo, value,0);
        this.noOfSeat = noOfSeat;
    }

    public int getNoOfSeat() {
        return noOfSeat;
    }

    @Override
    public double getTaxAmount() {
        return (getValue() / 10.0) + (105 * noOfSeat);
    }

    @Override
    public String toString() {
        return super.toString() + "\nNumber of Seats: " + noOfSeat;
    }

    @Override
    public void printInfo() {
        System.out.println("=== Bus Information ===");
        System.out.println(toString());
        System.out.printf("Price After 5%% Discount: RM%.2f%n", priceAfterDiscount());
        System.out.printf("Tax Amount: RM%.2f%n%n", getTaxAmount());
    }
}