package com.smarthome.domain.devices;

import com.smarthome.domain.observer.Observable;

public class AlarmSystem extends Observable {

    private boolean isTurnedOn;

    public AlarmSystem(boolean isTurnedOn) {
        this.isTurnedOn = isTurnedOn;
    }

    public void turnOn() {
        isTurnedOn = true;
        String msg = "[AlarmSystem] turn on";
        System.out.println(msg);
        notifyObservers(msg);
    }

    public void turnOff() {
        isTurnedOn = false;
        String msg = "[AlarmSystem] turn off";
        System.out.println(msg);
        notifyObservers(msg);
    }

    public void alarm() {
        String msg = "[AlarmSystem] alarm";
        System.out.println(msg);
        notifyObservers(msg);
    }

    public boolean isTurnedOn() {
        return isTurnedOn;
    }
}