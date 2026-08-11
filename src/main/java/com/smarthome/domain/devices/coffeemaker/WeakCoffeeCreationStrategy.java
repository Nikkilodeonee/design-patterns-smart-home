package com.smarthome.domain.devices.coffeemaker;

public class WeakCoffeeCreationStrategy implements CoffeeCreationStrategy {

    @Override
    public int getCaffeineInMg() {
        return 20;
    }
}