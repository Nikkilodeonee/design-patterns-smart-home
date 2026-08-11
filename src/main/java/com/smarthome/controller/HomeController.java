package com.smarthome.controller;

import com.smarthome.domain.devices.*;
import com.smarthome.domain.devices.coffeemaker.*;
import com.smarthome.domain.devices.heatingsystem.*;
import com.smarthome.domain.observer.MessageObserver;

public class HomeController {

    private Light light;
    private AlarmSystem alarmSystem;
    private FrontDoor frontDoor;
    private HeatingSystem heatingSystem;
    private CoffeeMaker coffeeMaker;

    private HomeController() {}

    // ================= EVENTS =================

    public void onMovement() {
        if (alarmSystem.isTurnedOn()) {
            alarmSystem.alarm();
        }

        if (!light.isTurnedOn()) {
            light.turnOn();
        } else {
            System.out.println("[HomeController] nothing to do (light is already turned on)");
        }
    }

    public void onGoingHome() {
        if (!heatingSystem.isTurnedOn()) {
            heatingSystem.turnOn();
        } else {
            System.out.println("[HomeController] nothing to do (heating system is already turned on)");
        }
    }

    public void onArrivesHome() {
        if (alarmSystem.isTurnedOn()) {
            alarmSystem.turnOff();
        } else {
            System.out.println("[HomeController] nothing to do (alarm system is already turned off)");
        }

        if (!frontDoor.isOpen()) {
            frontDoor.open();
        } else {
            System.out.println("[HomeController] nothing to do (front door is already opened)");
        }

        coffeeMaker.createCoffee();
    }

    public void onChangeToHoliday() {
        coffeeMaker.setStrategy(new WeakCoffeeCreationStrategy());
    }

    public void onChangeToWorkingDay() {
        coffeeMaker.setStrategy(new StrongCoffeeCreationStrategy());
    }

    // ================= BUILDER =================

    public static class HomeControllerBuilder {

        private Light light;
        private AlarmSystem alarmSystem;
        private FrontDoor frontDoor;
        private HeatingSystem heatingSystem;
        private CoffeeMaker coffeeMaker;
        private MessageObserver observer;

        public HomeControllerBuilder(MessageObserver observer) {
            this.observer = observer;
        }

        public HomeControllerBuilder light(Light light) {
            this.light = light;
            return this;
        }

        public HomeControllerBuilder alarmSystem(AlarmSystem alarmSystem) {
            this.alarmSystem = alarmSystem;
            return this;
        }

        public HomeControllerBuilder frontDoor(FrontDoor frontDoor) {
            this.frontDoor = frontDoor;
            return this;
        }

        public HomeControllerBuilder coffeeMaker(CoffeeMaker coffeeMaker) {
            this.coffeeMaker = coffeeMaker;
            return this;
        }

        public HomeControllerBuilder heatingSystemAdapter(HeatingSystemAdapter heatingSystem) {
            this.heatingSystem = heatingSystem;
            return this;
        }

        public HomeController build() {

            HomeController controller = new HomeController();

            if (light == null) light = new Light(false);
            if (alarmSystem == null) alarmSystem = new AlarmSystem(false);
            if (frontDoor == null) frontDoor = new FrontDoor(false);
            if (heatingSystem == null)
                heatingSystem = new HeatingSystemAdapter(new LegacyHeatingSystem(false));
            if (coffeeMaker == null)
                coffeeMaker = new CoffeeMaker(new StrongCoffeeCreationStrategy());

            light.addObserver(observer);
            alarmSystem.addObserver(observer);
            frontDoor.addObserver(observer);
            ((HeatingSystemAdapter) heatingSystem).addObserver(observer);
            coffeeMaker.addObserver(observer);

            controller.light = light;
            controller.alarmSystem = alarmSystem;
            controller.frontDoor = frontDoor;
            controller.heatingSystem = heatingSystem;
            controller.coffeeMaker = coffeeMaker;

            return controller;
        }
    }
}