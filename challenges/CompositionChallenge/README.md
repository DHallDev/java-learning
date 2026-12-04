# Composition Challenge

## Problem Summary:
Create an application for controlling a smart kitchen, and your smart kitchen will have several appliances. Write code to enable my Smart Kitchen application to execute certain jobs. My **SmartKitchen** class with have **5** methods with varying tasks:
   - **addWater()**
   - **pourMilk()**
   - **loadDishwaser()**
   - **setKitchenState()**
   - **doKitchenWork()**
Each application in my smart kitchen application will have a variable of type `double` that checks if there is work to be done. Then based on that variable implement methods such as:
   - **orderFood()**
   - **doDishes()**
   - **brewCoffee()**
Based off the appliance.

## Rules & Constraints:
1. Need to use Composition.
     - Meaning that there is no **IS-A** relationships here. Only **HAS-A** relationships
2. Needs to have a class named **SmartKitchen** that holds all the appliance objects inside of them
   - **Refrigerator**
     - **hasWorkToDo:** `boolean`
     - **orderFood()**
   - **Dishwasher**
     - **hasWorkToDo:** `boolean`
     - **doDishes()**
   - **CoffeeMaker**
     - **hasWorkToDo:** `boolean`
     - **brewCoffee()**
3. Some of **SmartKitchen's** methods needs to initialize certain fields to `true`:
   - **addWatter()** sets **CoffeeMaker** field to `true`
   - **pourMilk()** sets **Refrigerator** field to `true`
   - **loadDishWasher()** sets **DishWasher** field to `true`
4. **setKitchenWork** will initialize the fields in the appliances based on the parameter (`boolean`) passed.
5. My application will access each appliance using a getter and executing the method associated with it
6. My application can't access the appliances directly, but instead call the **doKitchenWork()** to delegate the work to the appliances

## Step-by-Step Instructions
1. Create a **SmartKitchen** Class
   - initialize a field of type **CoffeeMaker** named **brewMaster**
   - initialize a field of type **DishWasher** named **dishWasher**
   - initialize a field of type **Refrigerator** named **iceBox**
   - Create an **addWater()** method
     - Create an instance of **CoffeeMaker** setting the field to true
   - Create an **pourMilk()** method
     - Create an instance of **Refrigerator** setting the field to true
   - Create an **loadDishwasher()** method
     - Create an instance of **DishWasher** setting the field to true
   - Create an **setKitchenState(`booelan`, `booelan`, `boolean`)** method
     - Create an instance of the three appliances and set their fields based on the above parameters
   - Create an **doKitchenWork()** method
     - Call **brewCoffee()** method in **CoffeeMaker**
     - Call **doDishes()** method in **DishWasher**
     - Call **orderFood()** in **Refrigerator**
2. Create a **CoffeeMaker** Class
   - initialize a field type `boolean` named **hasWorkToDo**
   - Create a constructor
   - Create an **brewCoffee()** method
     - Check if **hasWorkToDo** is set to `true`
       - If yes print out "Making some coffee"
3. Create an **DishWasher** Class
   - initialize a field type `boolean` named **hasWorkToDo**
   - Create a constructor
   - Create an **doDishes()** method
     - Check if **hasWorkToDo** is set to `true`
       - If yes print out "Washing the dishes"
4. Create a **Refrigerator** Class
   - initialize a field type `boolean` named **hasWorkToDo**
   - Create a constructor
   - Create an **oderFood()** method
     - Check if **hasWorkToDo** is set to `true`
       - If yes print out "Ordering some food."

### Pseudocode (Instructions)
````text
SmartKitchen Class
   DECLARE PRIVATE brewMaster
   DECLARE PRIVATE dishWasher
   DELCARE PRIVATE iceBox

    CONSTRUCTOR addWater()
      SET THIS.brewMaster to new CoffeeMaker(true)
    END addWater()

    CONSTRUCTOR pourMilk()
        SET THIS.iceBox to new Refrigerator(true)
    END pourMilk()

    CONSTRUCTOR loadDishWasher()
        SET THIS.dishWasher to new DishWasher(true)
    END loadDishWasher

    CONTRUCTOR setKitchenState(boolean coffee, boolean refridgerator, boolean dishwasher)
        SET THIS.brewMaster to new CoffeeMaker(coffee)
        SET THIS.iceBox to new Refrigerator(refridgerator)
        SET THIS.dishWasher to new DishWasher(dishwasher)
    END CONSTRUCTOR

    METHOD do kitchenWork()
        brewMaster.brewCoffee()
        dishWasher.doDishes()
        iceBox.orderFood()
    END METHOD

CoffeeMaker Class
    DECLARE PRIVATE hasWorkToDo

    METHOD brewCoffee()
        IF hasWorkToDo is TRUE
            PRINT "Making some coffee."
            SET hasWorkToDo is FALSE
    END METHOD
END CoffeeMaker

DishWasher Class
    DECLARE PRIVATE hasWorkToDo

    METHOD loadDishes()
        IF hasWorkToDo is TRUE
            PRINT "Washing the dishes"
            SET hasWorkToDo is FALSE
    END METHOD
END DishWasher

Refridgerator Class
    DECLARE PRIVATE hasWorkToDo

    METHOD orderFood()
        IF hasWorkToDo is TRUE
            PRINT "Ordering some food."
            SET hasWorkToDo is FALSE
    END METHOD
END Refridgerator