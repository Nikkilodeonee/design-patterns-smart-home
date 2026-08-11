package com.smarthome.commands;

import com.smarthome.controller.HomeController;

public class ChangeToHolidayCommand extends EventCommand {

    private HomeController controller;

    public ChangeToHolidayCommand(HomeController controller) {
        this.controller = controller;
    }

    @Override
    public void execute() {
        System.out.println("--> Change to holiday event");
        controller.onChangeToHoliday();
    }
}