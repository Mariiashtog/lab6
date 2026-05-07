package com.example.shop;

import dagger.Component;

@Component
public interface ShopComponent {
    // Цей метод каже Дагеру: "Збери мені повний об'єкт CoffeeShop"
    CoffeeShop getCoffeeShop();
}