package com.yurii.pavlenko.service;

/**
 * Service class representing a polite receptionist robot.
 */
public class Greetings {

    /**
     * Greets a guest using only their first name.
     * @param firstName the name of the guest.
     */
    public void sayHello(String firstName) {
        System.out.println("Hello, " + firstName + "!");
    }

    /**
     * Greets a guest using their full name.
     * @param firstName the guest's first name.
     * @param lastName the guest's last name.
     */
    public void sayHello(String firstName, String lastName) {
        System.out.println("Hello, " + firstName + " " + lastName + "!");
    }
}