## Method overloading

### 1. Method Overloading

Method overloading is the ability to declare multiple methods in a single class with the same name but different parameter lists (types, number, or order of arguments). When you call such a method, the compiler automatically decides which version to use based on the arguments passed.

**Real-Life Analogy**

Imagine calling a bank's customer support. You might call different numbers—for individuals, for businesses, for VIP clients. The numbers are different, but the goal is the same—to get help. In programming, method overloading is like a single support number that automatically connects you to the right operator depending on your question (or the parameters you passed).

#### Overloading Syntax in Java

In Java, method overloading is very simple: you declare multiple methods with the same name but different parameters.

**Important rule:**

Overloading is differentiated only by the parameter list (type, number, order).

**Overloading by return type alone is not allowed!**

The compiler will not be able to distinguish between methods if they have the same name and the same parameters, even if the return type is different.

#### Simple example

```java
public class Printer {
    // Print an integer
    void print(int x) {
    System.out.println("int: " + x);
    }
    
    // Print a string
    void print(String s) {
    System.out.println("String: " + s);
    }
    
    // Print two numbers
    void print(int x, int y) {
    System.out.println("int, int: " + x + ", " + y);
    }
}
```

**Usage:**

```java
Printer printer = new Printer();
    printer.print(42); // calls print(int x)
    printer.print("Hello!"); // calls print(String s)
    printer.print(5, 10); // calls print(int x, int y)
```

The compiler determines which method to call based on the passed arguments.

### 2. How the compiler selects the right method

When you call an overloaded method, the compiler analyzes the argument list and finds the most suitable version.

#### Selection criteria:

- Match by the number of arguments.
- Match by the type of each argument (or the ability to convert the type, for example, **int → double**).
- If multiple methods match, the most specific one is selected.

**Example:**

```java
public class OverloadDemo {
    void show(int x) {
    System.out.println("show(int): " + x);
    }
    
    void show(double x) {
    System.out.println("show(double): " + x);
    }
    
    public static void main(String[] args) {
    OverloadDemo demo = new OverloadDemo();
    demo.show(5); // show(int): 5
    demo.show(5.5); // show(double): 5.5
    }
}
```

If you call **demo**.**show**(**5**), the compiler will choose **show**(**int**). If you call it with **5.5**, it will choose **show**(**double**).

#### Type Conversions

If there's no suitable method, the compiler will try to convert the argument types (e.g., **int →** **double**), but only if this is possible and unambiguous.

```java
void print(double x) { /* ... */ }

    print(5); // int 5 converts to double 5.0
```

#### Overloading by return type only doesn't work!

Many beginners try this:

```java
// Error! This overload is not allowed
int sum(int x, int y) { return x + y; }
double sum(int x, int y) { return (double) (x + y); }
```

The compiler won't understand which method you want to call if you simply write **sum(2, 3)**.

**Remember:** Method overloading is only possible by parameters, not by return type!

### 3. Constructor Overloading

You can overload not only regular methods, but also constructors!

```java
public class Person {
    String name;
    int age;
    
    // Constructor with only name
    public Person(String name) {
        this.name = name;
        this.age = 0; // default
    }
    
    // Constructor with name and age
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```

**Usage:**

```java
Person p1 = new Person("Anna");
Person p2 = new Person("Boris", 25);
```

### 4. Practical Examples

#### Calculator with Overloading

Let's write a **Calculator** class that can add numbers of different types and quantities.

```java
public class Calculator {
    // Adding two integers
    int add(int a, int b) {
    return a + b;
    }
    
    // Adding three integers
    int add(int a, int b, int c) {
    return a + b + c;
    }
    
    // Adding two doubles
    double add(double a, double b) {
    return a + b;
    }
}
```

**Usage:**

```java
Calculator calc = new Calculator();

    System.out.println(calc.add(2, 3)); // 5
    System.out.println(calc.add(1, 2, 3)); // 6
    System.out.println(calc.add(2.5, 3.1)); // 5.6
```

#### Method Overloading in the Standard Library

You've encountered overloading before, even if you didn't notice it. For example, the **println** method in **System.out** is overloaded for different types:

```java
    System.out.println("Hello"); // println(String)
    System.out.println(123); // println(int)
    System.out.println(3.14); // println(double)
    System.out.println(true); // println(boolean)
```

Open the source code for the **PrintStream** class and you'll see dozens of overloaded versions of **println**.

### 5. When to Use Overloading

Method overloading is a powerful tool, but it should be used wisely. It's useful when:

- The method logic is the same, but the parameters may differ. - Want to make the class API more user-friendly and flexible.
- Need to support both old and new method call options.

**Real-World Example:**

In our sample application (for example, the task manager), you can implement a method for adding a task with different parameters:

```java
public class TaskManager {
    void addTask(String description) { ... }
    void addTask(String description, int priority) { ... }
    void addTask(String description, int priority, String deadline) { ... }
}
```

This approach is not only convenient for the user of the code but also makes your class flexible for future changes.

### 6. Overloading and varargs (variable number of arguments)

In Java, you can declare a method with a variable number of parameters using **...** (varargs):

```java
void printAll(String... messages) {
    for (String msg : messages) {
        System.out.println(msg);
    }
}
```

Now you can call:

```java
    printAll("Hello");
    printAll("One", "Two", "Three");
```

Overloading with varargs is also possible, but be careful: if you have two methods, one with varargs and the other with a fixed number of parameters, the compiler will first try to find an exact match.

### 7. Common Method Overloading Mistakes

**Error #1: Confusion with Argument Types.**

If you have methods **void process**(**int x**) and **void process**(**double x**), calling **process(5)** will call the first version, and **process(5.0)** will call the second. But if you call **process**(**5L**), the compiler will look for the best match and may choose a non-obvious overload (or even report ambiguity).

**Error #2: Overloading with autocast.**

If you have **void foo**(**Integer** x) and **void foo**(**Long** x), calling **foo(5)** will result in a compilation error—the compiler doesn't know which method to choose because **5** can be converted to both **Integer** and **Long**.

**Error #3: Overloading by return type only.**

As mentioned above, methods that differ only in return type cannot be overloaded.

**Error #4: Overloading and inheritance.**

If a method is declared in a base class, and in a subclass you declare a method with the same name but a different signature, this is overloading, not overriding. This is often confused! More on this in the next lecture.
