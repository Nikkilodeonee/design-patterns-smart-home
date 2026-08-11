package com.smarthome.commands;

import com.smarthome.controller.HomeController;

public class GoingHomeCommand extends EventCommand {

    private HomeController controller;

    public GoingHomeCommand(HomeController controller) {
        this.controller = controller;
    }

    @Override
    public void execute() {
        System.out.println("--> Going home event");
        controller.onGoingHome();
    }
}