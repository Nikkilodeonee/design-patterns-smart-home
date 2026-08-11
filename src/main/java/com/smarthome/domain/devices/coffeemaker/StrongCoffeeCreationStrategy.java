package com.smarthome.domain.devices.coffeemaker;

public class StrongCoffeeCreationStrategy implements CoffeeCreationStrategy {

    @Override
    public int getCaffeineInMg() {
        return 40;
    }
}