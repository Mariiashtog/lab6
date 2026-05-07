package com.example.shop;

import javax.inject.Inject;

public class Heater {
    private final Electricity electricity;

    @Inject // Тут 1 залежність
    public Heater(Electricity electricity) {
        this.electricity = electricity;
    }

    public void heat() {
        electricity.on();
        System.out.println("Heater is working!");
    }
}