# Composition in Java

## What is Composition?
* **Definition.** A design technique in object-oriented programming where a class contains an instance (reference) of another class as a field.
* **"Has-A" Relationship.** While inheritance models an **"Is-A"** relationship (e.g., a `Dog` *is an* `Animal`), composition models a **"Has-A"** relationship (e.g., a `Car` *has an* `Engine`, or a `Computer` *has a* `Motherboard` and `Monitor`).


## Rules & Mechanics
* **Fields as Objects.** Instead of only using primitive types or `String`s as fields, a class declares fields whose data types are other custom classes.
* **Encapsulation (`private`).** Component fields are typically marked `private` (and often `final`) so external classes cannot directly alter the internal parts without going through the main class.
* **Delegation.** The main class exposes public methods that internally call methods on its composed objects to get work done.
* **Access via Getters or Wrapper Methods.** You can either provide a getter to access the inner object (`computer.getMonitor().drawPixel()`) or hide the inner object completely by creating a wrapper method in the parent class (`computer.powerUp()`).

## Why is it Important?
* **Flexibility & Maintainability.** You can change or swap out how a part works without breaking the main class or its subclasses.
* **Overcomes Single Inheritance.** Java only allows a class to `extend` one superclass. Composition lets you combine behaviors from multiple different classes into one.
* **Avoids Fragile Class Hierarchies.** Inheritance tightly couples child classes to parent classes—changes in a parent class can accidentally break children. Composition keeps classes modular and independent.
* **Rule of Thumb.** *"Favor composition over inheritance"* unless there is a true, permanent "Is-A" relationship.

## Example

```java
// Part 1: Engine class
public class Engine {
    private String type;

    public Engine(String type) {
        this.type = type;
    }

    public void start() {
        System.out.println(type + " engine is starting...");
    }
}

// Part 2: Car class (Composed of an Engine)
public class Car {
    private String model;
    // Because cars have an engine but an engine is not a car, we create a "Has-A" relationship between Car and Engine
    private Engine engine; 

    public Car(String model, String engineType) {
        this.model = model;
        // The Car creates and owns its Engine instance
        this.engine = new Engine(engineType);
    }

    public void drive() {
        /*
        Here we can call on the method (behavior) inside the Engine class which is need for my Car class to function
        Allowing the function to be all found in one "masterclass" instead of going to each class to do a behavior 
         */
        engine.start();
        System.out.println(model + " is now driving.");
    }
}

// Test
public class Main {
    
    public static void main(String[] args) {
        Car myCar = new Car("Corvette", "V8");
        myCar.drive();
    }
}
```

**Output:**
```text
V8 engine is starting...
Corvette is now driving.
```

## Side Note: 
Notice in this example we didn't use **inheritance** since Engine is **PART OF** a car but **ISN'T** a car. maybe if we had made a different Class for "MuscleCars" and "SUVS" which would have their own fields but **ARE** cars. By using **composition** we cut out on giving access to fields to classes don't need them, protecting their integrity. This can be seen in `examples/composition/Product.java` where all the parts of a computer are subclasses of Product. 

## Common Mistakes
* **Forgetting to Initialize the Object.** Declaring `private Engine engine;` without initializing it in the constructor leaves it as `null`, causing a `NullPointerException` when calling methods on it.
* **Overusing Inheritance.** Using `extends` just to reuse a few methods when the classes don't share an "Is-A" relationship (e.g., making `Car` extend `Engine`).
* **Exposing Internal Parts Unnecessarily.** Giving public getters for every single inner component breaks encapsulation; prefer letting the outer class manage its own parts via wrapper methods.

## 7. Summary
* **Composition** builds complex objects by combining simpler objects as fields ("Has-A").
* It improves **code reuse, flexibility, and modularity** compared to deep inheritance trees.
* Always ensure composed fields are properly initialized (usually inside the constructor) before calling their methods.
