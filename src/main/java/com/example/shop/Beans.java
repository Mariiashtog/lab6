package com.example.shop;

import javax.inject.Inject;

public class Beans {
    @Inject
    public Beans() {}

    public void prepare() { System.out.println("Beans are ready!"); }
}