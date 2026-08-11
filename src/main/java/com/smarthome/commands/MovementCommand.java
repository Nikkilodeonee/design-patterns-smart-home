package com.smarthome.commands;

import com.smarthome.controller.HomeController;

public class MovementCommand extends EventCommand {

    private HomeController controller;

    public MovementCommand(HomeController controller) {
        this.controller = controller;
    }

    @Override
    public void execute() {
        System.out.println("--> Movement event");
        controller.onMovement();
    }
}