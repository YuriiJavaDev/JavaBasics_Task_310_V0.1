### Imagine you're programming a receptionist robot that needs to politely greet people. Sometimes it only knows a person's first name, and sometimes it knows both their first and last names. The robot needs to adapt its greeting.

#### - Create a Greetings class. Inside the Greetings class, you'll need two methods named sayHello. The first, sayHello, will accept one String parameter (the guest's name) and should display a personalized greeting, for example: "Hello, <name>!" The second, sayHello, method will be more descriptive: it should accept two String parameters (the first and last name) and display the full greeting, for example: "Hello, <first name> <last name>!"

#### - In the main method, create an object of your polite Greetings robot. Now demonstrate its capabilities: call the first sayHello method, passing only the first name (e.g., "Alex"), and then call the second sayHello method, passing both the first and last name (e.g., "John", "Doe"). Your program will demonstrate how the robot can adapt its greetings based on the completeness of the information provided.

```java
public class RobotLauncherApp {
    public static void main(String[] args) {
        // Create a greeting robot object
        Greetings robot = new Greetings();
        
        // Greeting by first name
        robot.sayHello("Alex");
        
        // Full greeting by first and last name
        robot.sayHello("John", "Doe");
    }
}
```
