package com.example.shop;

import javax.inject.Inject;

public class CoffeeMaker {
    private final Heater heater;
    private final Pump pump;

    @Inject // Тут 2 залежності
    public CoffeeMaker(Heater heater, Pump pump) {
        this.heater = heater;
        this.pump = pump;
    }

    public void brew() {
        heater.heat();
        pump.pumpWater();
        System.out.println("Brewing coffee...");
    }
}