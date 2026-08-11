package com.smarthome.domain.devices;

import com.smarthome.domain.observer.Observable;

public class FrontDoor extends Observable {

    private boolean isOpen;

    public FrontDoor(boolean isOpen) {
        this.isOpen = isOpen;
    }

    public void open() {
        if (!isOpen) {
            isOpen = true;
            String msg = "[FrontDoor] open";
            System.out.println(msg);
            notifyObservers(msg);
        }
    }

    public void close() {
        if (isOpen) {
            isOpen = false;
            String msg = "[FrontDoor] close";
            System.out.println(msg);
            notifyObservers(msg);
        }
    }

    public boolean isOpen() {
        return isOpen;
    }
}