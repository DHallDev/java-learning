# Plan Old Java Object
A **plain old Java Object** (also known **POJO**) is a **class** that only has instance fields. It's mainly used to hold data and pass them 
between functional classes. It usually has no or very few methods other than the getters and setters for the instance fields.

In JDK 16 a **record** was officially added to replace code of the **POJO** but be more restrictive. They are also known as "plain data 
carriers". The **record** is a special **class** that contains data not meant to be altered. Contains only the fundamental methods, such as 
constructors and accessors. And as the developer, I don't have to write this code myself.

---

## Rules & Mechanics
* **POJOs** act as containers to pass grouped data between different parts of a program.
* Inside a **Records** header Java generates:
  * A field with the same name and declared type
  * The field is declared private and final
  * A `toString()` that prints out each attribute in a formatted `String`.
  * A public accessor method for each component
* Unlike with a **POJO** you don't have to use a getter method to get information from the fields
  * instead of `System.out.println(pojoStudent.getName() + " is taking " + pojoStudent.getClassList());` you would 
  type `System.out.println(recordStudent.name() + " is taking " + recordStudent.classList());`
---

## Why is this important


---

## Structure Of Creating An POJO
````Java
public class Student {
    private String id;
    private String name;
    private String dateOfBirth;
    private String classList;

    public Student(String id, String name, String dateOfBirth, String classList) {
        this.id = id;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.classList = classList;
    }

    // This is an Annotation, will go into further detail in another md file
    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", dateOfBirth='" + dateOfBirth + '\'' +
                ", classList='" + classList + '\'' +
                '}';
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getClassList() {
        return classList;
    }

    public void setClassList(String classList) {
        this.classList = classList;
    }
}

public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            Student s = new Student("S92300" + i,
                    switch (i) {
                        case 1 -> "Mary";
                        case 2 -> "Carol";
                        case 3 -> "Tim";
                        case 4 -> "Harry";
                        case 5 -> "Lisa";
                        default -> "Anonymous";
                    },
                    "05/11/1985",
                    "Java Masterclass");
            // Because of the Override method this will print out  
            System.out.println(s);
        }
}
````

Output:
````text
Student{id='S923001', name='Mary', dateOfBirth='05/11/1985', classList='Java Masterclass'}
Student{id='S923002', name='Carol', dateOfBirth='05/11/1985', classList='Java Masterclass'}
Student{id='S923003', name='Tim', dateOfBirth='05/11/1985', classList='Java Masterclass'}
Student{id='S923004', name='Harry', dateOfBirth='05/11/1985', classList='Java Masterclass'}
Student{id='S923005', name='Lisa', dateOfBirth='05/11/1985', classList='Java Masterclass'}
````

## Structure Of Creating An Record
````Java
public record LPAStudent(String id, String name, String dateOfBirth, String classList) {
}

public static void main(String[] args) {
    for (int i = 1; i <= 5; i++) {
        LPAStudent s = new LPAStudent("S92300" + i, 
                switch (i) {
            case 1 -> "Mary";
            case 2 -> "Carol";
            case 3 -> "Tim";
            case 4 -> "Harry";
            case 5 -> "Lisa";
            default -> "Anonymous";
            }, 
            "05/11/1985",
            "Java Masterclass");
        System.out.println(s);
    }
}
````

Output:
````text
LPAStudent[id=S923001, name=Mary, dateOfBirth=05/11/1985, classList=Java Masterclass]
LPAStudent[id=S923002, name=Carol, dateOfBirth=05/11/1985, classList=Java Masterclass]
LPAStudent[id=S923003, name=Tim, dateOfBirth=05/11/1985, classList=Java Masterclass]
LPAStudent[id=S923004, name=Harry, dateOfBirth=05/11/1985, classList=Java Masterclass]
LPAStudent[id=S923005, name=Lisa, dateOfBirth=05/11/1985, classList=Java Masterclass]
````
---

## Common Mistakes:


---

## Summary:
* A **POJO** is a Java class designed purely to hold and pass data.
* It relies on **private fields**, **constructors**, **getters/setters**, and **`toString()`**—all of which can be auto-generated by your IDE.
* If you only need **read-only (immutable)** data, modern Java offers the **`record`** type as a one-line alternative to a traditional POJO.

---

## Side Notes:

