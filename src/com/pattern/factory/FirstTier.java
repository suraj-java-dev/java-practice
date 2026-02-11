package com.pattern.factory;

public class FirstTier implements Booking{
    @Override
    public String getACClass() {
        return "First class-AC- Seat availability: 10";
    }
}
