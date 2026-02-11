package com.pattern.factory;

public class SecondTier implements Booking{
    @Override
    public String getACClass() {
        return "Second class-AC- Seat availability: 8";
    }
}
