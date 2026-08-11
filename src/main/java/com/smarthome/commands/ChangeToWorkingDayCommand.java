package com.smarthome.commands;

import com.smarthome.controller.HomeController;

public class ChangeToWorkingDayCommand extends EventCommand {

    private HomeController controller;

    public ChangeToWorkingDayCommand(HomeController controller) {
        this.controller = controller;
    }

    @Override
    public void execute() {
        System.out.println("--> Change to working day event");
        controller.onChangeToWorkingDay();
    }
}