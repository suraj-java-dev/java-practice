package com.pattern.factory;

public class ThirdTier implements Booking{
    @Override
    public String getACClass() {
        return "Third class-AC- Seat availability: 2";
    }
}
