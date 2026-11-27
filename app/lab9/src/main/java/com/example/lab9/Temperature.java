package com.example.lab9;

public class Temperature {
    private int day;
    private double minimum;
    private double maximum;

    public Temperature(int day, double minimum, double maximum) {
        this.day = day;
        this.minimum = minimum;
        this.maximum = maximum;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    @Override
    public String toString() {
        return "Temperature{" +
                "day=" + day +
                ", minimum=" + minimum +
                ", maximum=" + maximum +
                '}';
    }
}
