package p2;

import java.util.*;
import java.io.*;
import java.net.*;

public abstract class NewspaperSubscriber {
    private String streetAddress;
    protected double subscriptionRate;

    public NewspaperSubscriber(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public double getSubscriptionRate() {
        return subscriptionRate;
    }

    public abstract void setSubscriptionRate();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof NewspaperSubscriber)) return false;
        NewspaperSubscriber other = (NewspaperSubscriber) obj;
        return streetAddress.equalsIgnoreCase(other.streetAddress);
    }
}