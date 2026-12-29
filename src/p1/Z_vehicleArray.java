package p1;

import java.io.*;
import java.util.*;

public class Z_vehicleArray {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[5];

        vehicles[0] = new Bus("WAA1234", 250000.00, 44);
        vehicles[1] = new MPV("VBB5678", 120000.00, 7);
        vehicles[2] = new Bus("JCC9012", 310000.00, 40);
        vehicles[3] = new MPV("PDD3456", 155000.00, 8);
        vehicles[4] = new MPV("BEE7890", 98000.00, 7);

        for (int i = 0; i < vehicles.length; i++) {
            if (vehicles[i] instanceof printObject) {
                ((printObject) vehicles[i]).printInfo();
            }
        }
    }
}