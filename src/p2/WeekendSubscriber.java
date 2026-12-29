package p2;

import java.util.*;
import java.io.*;
import java.net.*;

public class WeekendSubscriber extends NewspaperSubscriber {
    public WeekendSubscriber(String streetAddress) {
        super(streetAddress);
        setSubscriptionRate();
    }

    @Override
    public void setSubscriptionRate() {
        this.subscriptionRate = 2.00;
    }

    @Override
    public String toString() {
        return "Street Address: " + getStreetAddress()
                + " | Rate: RM" + String.format("%.2f", getSubscriptionRate()) + "/week"
                + " | Service Type: Weekend Subscriber";
    }
}