package p2;

import java.util.*;
import java.io.*;
import java.net.*;

public class SevenDaySubscriber extends NewspaperSubscriber {
    public SevenDaySubscriber(String streetAddress) {
        super(streetAddress);
        setSubscriptionRate();
    }

    @Override
    public void setSubscriptionRate() {
        this.subscriptionRate = 4.50;
    }

    @Override
    public String toString() {
        return "Street Address: " + getStreetAddress()
                + " | Rate: RM" + String.format("%.2f", getSubscriptionRate()) + "/week"
                + " | Service Type: Seven Day Subscriber";
    }
}