package com.smarthome.domain.devices;

import com.smarthome.domain.observer.Observable;

public class Light extends Observable {

    private boolean isTurnedOn;

    public Light(boolean isTurnedOn) {
        this.isTurnedOn = isTurnedOn;
    }

    public void turnOn() {
        if (!isTurnedOn) {
            isTurnedOn = true;
            String msg = "[Light] turn on";
            System.out.println(msg);
            notifyObservers(msg);
        }
    }

    public boolean isTurnedOn() {
        return isTurnedOn;
    }
}