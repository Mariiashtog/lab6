package com.example.shop;

import javax.inject.Inject;

public class Pump {
    @Inject
    public Pump() {}

    public void pumpWater() { System.out.println("Water is pumping..."); }
}