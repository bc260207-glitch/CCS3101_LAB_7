package p1;

import java.io.*;
import java.util.*;

public abstract class Vehicle {
    private String regNo;
    private double value;

    public Vehicle(String regNo, double value) {
        this.regNo = regNo;
        this.value = value;
    }

    public Vehicle(String regNo, double value, int cc) {
        this(regNo, value);
    }

    public String getRegNo() {
        return regNo;
    }

    public double getValue() {
        return value;
    }

    public double priceAfterDiscount() {
        return value - (value * 0.05);
    }

    @Override
    public String toString() {
        return "Registration No: " + regNo
                + "\nMarket Value: RM" + String.format("%.2f", value);
    }
}