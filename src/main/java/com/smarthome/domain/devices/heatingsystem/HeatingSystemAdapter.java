package com.smarthome.domain.devices.heatingsystem;

import com.smarthome.domain.observer.Observable;

public class HeatingSystemAdapter extends Observable implements HeatingSystem {

    private LegacyHeatingSystem legacy;

    public HeatingSystemAdapter(LegacyHeatingSystem legacy) {
        this.legacy = legacy;
    }

    @Override
    public void turnOn() {
        legacy.operate(true);
        String msg = "[HeatingSystem] turn on";
        System.out.println(msg);
        notifyObservers(msg);
    }

    @Override
    public void turnOff() {
        legacy.operate(false);
        String msg = "[HeatingSystem] turn off";
        System.out.println(msg);
        notifyObservers(msg);
    }

    @Override
    public boolean isTurnedOn() {
        return legacy.isTurnedOn();
    }
}