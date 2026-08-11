package com.smarthome.commands;

import com.smarthome.controller.HomeController;

public class EventCommandFactory {

    private HomeController controller;

    public EventCommandFactory(HomeController controller) {
        this.controller = controller;
    }

    public EventCommand createEventCommand(EventCommandType type) {
        switch (type) {
            case MOVEMENT:
                return new MovementCommand(controller);
            case GOING_HOME:
                return new GoingHomeCommand(controller);
            case ARRIVES_HOME:
                return new ArrivesHomeCommand(controller);
            case CHANGE_TO_HOLIDAY:
                return new ChangeToHolidayCommand(controller);
            case CHANGE_TO_WORKING_DAY:
                return new ChangeToWorkingDayCommand(controller);
            default:
                throw new IllegalArgumentException("Unsupported event");
        }
    }
}