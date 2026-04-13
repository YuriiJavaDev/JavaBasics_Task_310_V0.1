# Receptionist Robot: Flexible Greetings (JavaBasics_Task_310_V0.1)

## 📖 Description
User experience is often determined by how well a system handles varying levels of input data. This project demonstrates **Method Overloading by Parameter Count** through a "Receptionist Robot" simulation. The `Greetings` class provides two versions of the `sayHello` method: one for casual interactions (first name only) and one for formal settings (full name). This architectural approach allows the robot to remain polite and functional regardless of how much information is available about a guest, maintaining a clean and intuitive API.

## 📋 Requirements Compliance
- **Parameter Overloading**: Implemented multiple methods with the same name but different numbers of arguments.
- **Dynamic Greeting Logic**: Built distinct string formatting for single and dual-parameter inputs.
- **Encapsulated Utilities**: Isolated greeting logic within a specialized `Greetings` service class.
- **API Flexibility**: Demonstrated how overloading reduces the need for complex conditional logic at the call site.

## 🚀 Architectural Stack
- Java 8+ (Method Overloading, String Formatting, Console Output)

## 🏗️ Implementation Details
- **Greetings**: The logic provider that handles adaptive greetings.
- **RobotLauncherApp**: The bootstrap class that simulates the receptionist's interaction.

## 📋 Expected result
```text
Hello, Alex!
Hello, John Doe!
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_310/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── RobotLauncherApp.java
    │                 └── service/
    │                     └── Greetings.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.service.Greetings;

public class RobotLauncherApp {

    public static void main(String[] args) {

        Greetings robot = new Greetings();

        robot.sayHello("Alex");
        robot.sayHello("John", "Doe");
    }
}
```
```java
package com.yurii.pavlenko.service;

public class Greetings {

    public void sayHello(String firstName) {
        System.out.println("Hello, " + firstName + "!");
    }

    public void sayHello(String firstName, String lastName) {
        System.out.println("Hello, " + firstName + " " + lastName + "!");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
