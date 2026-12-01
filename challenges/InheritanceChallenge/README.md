# Minimum/Maximum Number Challenge

## Problem Summary:
Create a Worker class, Employee class, and either SalariedEmployee or HourlyEmployee class. Then create a main method that will 
create either a SalariedEmployee or HourlyEmployee that call methods getAge, collectPay, and the method shown for the specific class.

## Rules & Constraints:
1. Worker Class needs to be the parent:
   * **3** fields: **name, birthDate, and endDate** of type `String`
   * **3** methods: **getAge** returns an `int`, **collectPay** returns a `double`, **terminate()** returns the **endDate**
2. Employee Class (child of Worker)
   * **2** fields: **employeeId** of type `long`; represents the employees ID?, and **hireDate** of type `String`; represents the date the employee was hired.
3. SalariedEmployee (child of Employee(optional))
   * **2** fields: **anualSalary** of type `double`; represents the employees annual salary, **isRetired** of type `boolean` to signify if the employee is retired
   * **1** method: **retire()** which changes **isRetired** value based on if the **hireDate
4. HourlyEmployee (child of Employee(optional))
   * **1** field: **hourlyPayRate** of type `double`: Represents the employees hourly rate
   * **1** method: **getDoublePay()**; Represents 


### Pseudocode (Instructions)
````text
IMPORT java.LocalDateTime
IMPORT java.time.format.DateTimeFormatter
Worker Class
   DECLARE PRIVATE name
   DECLARE PRIVATE birthDate
   DELCARE PRIVATE endDate

   CONSTRUCTOR(name, birthDate, endDate)
      SET THIS.name to name
      SET THIS.birthDate to birthDate
      SET THIS.endDate to endDate
   END CONSTRUCTOR

   METHOD getAge()
      // Get current date year and users date year to get age
      CREATE new DateTimeFormatter object as birthYearToDate with (birthDate)
      CREATE new LocalDate object as today to LocalDate.now()
      RETURN today.getYear() - birthYearToDate.getYear()
   END METHOD
   
  // Will be overriden by children
   METHOD collectPay()
      RETURN 0.0
   END METHOD
   
   METHOD terminate()
      RETURN endDate;
   END METHOD
END Worker

Employee EXTENDS Worker
   CREATE PRIVATE employeeID
   CREATE PRIVATE hireDate
   
   CONSTRUCTOR(employeeId, hireDate)
      SUPER(...)
      SET THIS.employeeId to employeeId
      SET THIS.hireDate to hireDate
   END CONSTRUCTOR
END Employee

SalariedEmployee EXTENDS Employee
   CREATE PRIVATE annualSalary
   CREATE PRIVATE isRetired
   
   CONSTRUCTOR(annualSalary)
      SUPER(...)
      SET THIS.annualSalary to annualSalary
   END CONSTRUCTOR
   
   // Determine employee's month salary
   METHOD collectPay() *Overriden Method
      RETURN annualSalary / 12
   END METHOD

   METHOD retire()
      // Get endDate from parent method then determine if current date is after the terminate date
      SET terminationDate to CALL terminate(...)
      CREATE new DateTimeFormatter object as retireDate with (terminationDate)
      RETURN LocalDate.now() IS AFTER retireDate
   END METHOD
END Salaried Employee

HourlyEmployee EXTENDS Employee
   PRIVATE hourlyPayRate

   // Calculate employees pay after a 40 hour work week
   METHOD collectPay() *Overriden Method
      RETURN hourlyPayRate * 40
   END METHOD

   // Determine how much employee will receive if working a holiday
   METHOD getDoublePay()
      CALL collectPay() * 2
   END METHOD
END HourlyEmployee