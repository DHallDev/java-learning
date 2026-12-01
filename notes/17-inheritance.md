# Inheritance
It's easier to think of this as a tool to reduce code duplication. It's a way to organize classes into a "parent-child" hierarchy, letting the child reuse fields and methods from the parent.
When a class inherits from another it's like saying "this child "**IS-A**" type of parent".

## Rules & Mechanics
* **The `extends` Keyword:** The child uses `extends` in its class declaration to inherit from the parent (e.g., `public class Dog extends Animal`).
* **Single Parent:** A Java class can only have **1** "parent", however that parent can have **multiple** "children:.
* **The `super` Keyword:** Used inside the child to access members or constructors from its immediate parent class:
    * `super(...)` calls the parent class constructor and **must be the very first statement** in the subclass constructor.
      * If you don't call `super()` Java calls the parent default constructor automatically. If your parent class doesn't have a 
      default constructor, then you **have** to call `super()` in all you constructors with the correct parameters.
      * This means that `this()` and `super()` can never be in the same constructor.
    * `super.methodName()` calls the parent's version of an overridden method.
* **Access Modifiers Matter:**
    * `public` and `protected` members are directly accessible inside the subclass.
    * `private` fields can't be accessed by the subclass without using the parent's getters, setters, or `super`.
* **Method Parameters**: If a methods takes the parent object as a parameter, any of it's "children" can be used as a parameter as well.
* **Method Overriding:** When you create a method in the subclass with the same **method signature** as the super class, the method in the subclass will override it.
  * You should override the method when you want the subclass to show different "behavior" then what is being done in the super class.

## Why is this important
* **Code Reusability:** Shared attributes and behaviors (like `type`, `size`, `weight`, and `move()`) are written once in a parent class allowing the child class to access and use it.
* **Easier Maintenance:** Fixing a bug or updating logic in the parent class applies to all it's children.

## Structure Of Creating Inheritance
Using inheritance involves defining a **superclass/parent** and then extending it to a specialized **subclass/child** that calls `super(...)` and overrides or adds specific methods.

```java
// 1. Superclass (Parent)
public class Animal {
    private String type;
    private String size;
    private double weight;

    public Animal() {
    }

    public Animal(String type, String size, double weight) {
        this.type = type;
        this.size = size;
        this.weight = weight;
    }

    public void move(String speed) {
        System.out.println(type + " moves " + speed);
    }

    public void makeNoise() {
        System.out.println(type + " makes some kind of noise");
    }

    @Override
    public String toString() {
        return "Animal{" +
                "type='" + type + '\'' +
                ", size='" + size + '\'' +
                ", weight=" + weight +
                '}';
    }
}
```

```java
// 2. Subclass (Child)
public class Dog extends Animal {
    // Fields specific only to Dog
    private String earShape;
    private String tailShape;

    public Dog(String type, double weight, String earShape, String tailShape) {
        // Call the parent constructor FIRST
        super(type, weight < 15 ? "small" : (weight < 35 ? "medium" : "large"), weight);
        this.earShape = earShape;
        this.tailShape = tailShape;
    }

    // Overriding a method in the parent class to tailor the behavior for this class
    @Override
    public void makeNoise() {
        bark();
    }

    // Method specific only to Dog
    private void bark() {
        System.out.println("Woof!");
    }

    @Override
    public String toString() {
        return "Dog{" +
                "earShape='" + earShape + '\'' +
                ", tailShape='" + tailShape + '\'' +
                "} " + super.toString(); // Reusing parent's toString()
    }
}
```

## Common Mistakes:
* **Placing `super(...)` After Other Code:** Putting any statement before `super(...)` inside a constructor causes a compiler error. It must always be the first line.
* **Missing Parent Default Constructor:** If the parent class defines a custom constructor with parameters. and you **don't**  explicitly call `super(args...)` in the child's constructors, or try to let Java use the default constructor, Java will fail to compile when trying to insert an implicit `super()`.
* **Using Both `this(...)` and `super(...)` Together:** Because both require being the first line, you can't use these in the same constructor of a child.

## Summary:
* **Inheritance** uses the `extends` keyword to let a subclass reuse and customize code from a single parent superclass.
* Use `super(...)` on the first line of a subclass constructor to initialize inherited parent fields, and `super.method()` to call parent methods.
* Use `@Override` when replacing a parent method's behavior in a child class.

