package com.example.shop;

import javax.inject.Inject;

public class Electricity {
    @Inject
    public Electricity() {}

    public void on() { System.out.println("Power is ON!"); }
}