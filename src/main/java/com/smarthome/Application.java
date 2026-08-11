package com.smarthome;

import com.smarthome.commands.*;
import com.smarthome.controller.HomeController;
import com.smarthome.domain.observer.MessageObserver;

public class Application {

    public static void main(String[] args) {
        new Application().run();
    }

    private void run() {

        MessageObserver observer = new MessageObserver();

        HomeController controller = new HomeController
                .HomeControllerBuilder(observer)
                .build();

        EventCommandFactory factory = new EventCommandFactory(controller);

        factory.createEventCommand(EventCommandType.CHANGE_TO_HOLIDAY).execute();
        factory.createEventCommand(EventCommandType.GOING_HOME).execute();
        factory.createEventCommand(EventCommandType.MOVEMENT).execute();
        factory.createEventCommand(EventCommandType.ARRIVES_HOME).execute();
        factory.createEventCommand(EventCommandType.MOVEMENT).execute();
        factory.createEventCommand(EventCommandType.CHANGE_TO_WORKING_DAY).execute();
        factory.createEventCommand(EventCommandType.GOING_HOME).execute();
        factory.createEventCommand(EventCommandType.ARRIVES_HOME).execute();
        factory.createEventCommand(EventCommandType.MOVEMENT).execute();
    }
}