package com.smarthome.commands;

import com.smarthome.controller.HomeController;

public class ArrivesHomeCommand extends EventCommand {

    private HomeController controller;

    public ArrivesHomeCommand(HomeController controller) {
        this.controller = controller;
    }

    @Override
    public void execute() {
        System.out.println("--> Arrive home event");
        controller.onArrivesHome();
    }
}