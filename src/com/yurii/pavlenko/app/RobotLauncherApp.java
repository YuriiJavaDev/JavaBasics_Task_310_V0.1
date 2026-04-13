package com.yurii.pavlenko.app;

import com.yurii.pavlenko.service.Greetings;

/**
 * Entry point for demonstrating the flexible greeting robot.
 */
public class RobotLauncherApp {

    public static void main(String[] args) {
        // Create the receptionist robot instance
        Greetings robot = new Greetings();

        // Scenario: Robot only knows the first name
        robot.sayHello("Alex");

        // Scenario: Robot knows the full name
        robot.sayHello("John", "Doe");
    }
}