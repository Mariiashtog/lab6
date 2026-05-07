package com.example.shop;

import javax.inject.Inject;

public class CoffeeShop {
    private final CoffeeMaker maker;
    private final Beans beans;
    private final Electricity electricity;

    @Inject // Тут 3 залежності, як просили в умові
    public CoffeeShop(CoffeeMaker maker, Beans beans, Electricity electricity) {
        this.maker = maker;
        this.beans = beans;
        this.electricity = electricity;
    }

    public void start() {
        System.out.println("Opening the Coffee Shop...");
        electricity.on();
        beans.prepare();
        maker.brew();
        System.out.println("Your coffee is ready! Have a nice day!");
    }
}