package com.example.shop;

public class Main {
    public static void main(String[] args) {
        // DaggerShopComponent з'явиться тільки ПІСЛЯ того, як проект збереться (Build)
        ShopComponent component = DaggerShopComponent.create();

        CoffeeShop shop = component.getCoffeeShop();
        shop.start();
    }
}