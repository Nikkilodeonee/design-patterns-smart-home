package com.smarthome.domain.devices.coffeemaker;

import com.smarthome.domain.observer.Observable;

public class CoffeeMaker extends Observable {

    private CoffeeCreationStrategy strategy;

    public CoffeeMaker(CoffeeCreationStrategy strategy) {
        this.strategy = strategy;
    }

    public void createCoffee() {
        int mg = strategy.getCaffeineInMg();
        String msg = "[CoffeeMaker] create coffee with " + mg + " mg caffeine";
        System.out.println(msg);
        notifyObservers(msg);
    }

    public void setStrategy(CoffeeCreationStrategy strategy) {
        this.strategy = strategy;
        String msg = "[CoffeeMaker] change the type of coffee";
        System.out.println(msg);
        notifyObservers(msg);
    }
}