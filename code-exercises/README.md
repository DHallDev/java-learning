# Coding Exercises

This repository contains my implementations of foundational Java exercises. Each exercise includes a concise problem summary, my approach, key observations,
and the final solution file. The goal is to demonstrate clear reasoning, clean code, and consistent problem‑solving practices as I build my 
Java fundamentals.


---

# Coding Exercise 1: Positive, Negative, Or Zero Assessment

## Goal

Implement a method that prints whether a given integer is positive, negative or zero.

## Requirements:

### 1. Method checkNumber(int number)

- Return Type: `void`
- if number > 0 &rarr; Print `positive`
- if number < 0 &rarr; Print `negative`
- if number = 0 &rarr; Print `zero`

## Approach:

- Avoided nested ternaries for readability.
- No else used due to `if-statements` printing and exiting early.

## Key Observations:

- Early returns prevent fall-through to code below
- While concise, nested ternaries reduce readability

## Solution.File

`CodingExercise1.java`

---

# Coding Exercise 2: Implementing A Speed Converter

## Goal

Implement two methods: `toMilesPerHour` to calculates kilometers per hour to miles per hour rounded, and `printConversion` that prints out that 
conversion.

## Requirements

### 1. printConversion()

  - Return Type: `void`
  - Validation check:
    - if kilometersPerHour < 0 &rarr; Print "Invalid Value".
  - Use toMilesPerHour as a helper.
  - Prints the message **XX km/h = YY mi/h**:
    - **XX** is the `kilometersPerHour`.
    - **YY** is the `milesPerHour`.

### 2. toMilesPerHour(double kilometersPerHour)

  - Return Type: `long`
  - Validation Check: 
    - if kilometersPerHour < 0 &rarr; return -1
  - Use `Math.round()`
  - return the conversion of kilometers to miles:
    - 1 mile is 1.609 kilometers.

## Approach

- Validate inputs in `if` statements and early `return`.
- Avoided ternary for readability.
- Return the result directly from `Math.round()` calculation.

## Key Observations

- Returning calculation and validation as a ternary mixes logic impacting readability.
- Using helper methods help reduce duplication and improves readability.
- Better to not put calculation/method invocation directly into `println()` to keep it clean

## Solution File

`CodingExercise2.java`

---

# Coding Exercise 3: Accurate Megabytes Converter

## Goal:

Write a method that takes in kilobytes and calculates the total megabytes and remaining kilobytes, and then prints it out in a message.

## Requirements:

### 1. printMegaBytesAndKiloBytes(`int` kiloBytes)

- Return Type: `void`
- Validation check: 
  - if kiloBytes < 0 &rarr; print "Invalid Value"
- Calculate total megabytes and remaining kilobytes
- Prints message: "**XX** KB = **YY** MB and **ZZ** KB"
  - XX = the original value of kilobytes
  - YY = the calculated megabytes
  - ZZ = the remaining kilobytes
  - 1 MB = 1024KB

## Approach:

- Had validation check at the start of the method.
- Created two variables to hold the results from converting kilobytes to megaBytes and remaining kilobytes.
- Printed message, using the variable names

## Observations

- I could have passed the calculations straight into the `println()`. I chose to pass variables to make the println cleaner by just printing a String.

## Solution

`CodingExercise3.java`

--- 

# Coding Exercise 4: Developing A 'Barking Dog' Program

## Goal

Write a method that determines if I should wake up. I need to wake up if the dog is barking before 8:00 or after 22:00.

## Requirements

### 1. shouldWakeUp(`boolean` barking, `int` hourOfDay)

- Return Type: `boolean`
- Validation check: 
  - if `hourOfDay < 0` OR `hourOfDay > 23` &rarr; return false
- Return true/false if dog is barking before 8:00 or after 22:00

## Approach

- Chose to have validation check only check `hourOfDay < 0`
- Chose to have a single line return statement

## Key Observations

- Since according to a 24-hour clock (0-23), I just need to check if `hourOfDay == 23`.
- The `hourOfDay > 23` validation requirement will be met since I am checking `hourOfDay == 23`.
- Could include validation check directly to the `return` statement, causing it to be one line.
  - Decided against it due mixing logic.

## Solution

`CodingExercise4.java`

--- 

# Coding Exercise 5: Implementing A Precise Leap Year Calculator

## Goal:

Write a method that determines whether a year is a leap year

## Requirements:

### 1. isLeapYear(`int` year)

- Return Type: `boolean`
- Validation check: 
  - `year < 1` or `year > 9999` &rarr; return false;
- Return if the year is a leap year. (See NOTES)

### Notes:

To determine if a year is a leap year:
1. If the year is evenly divisible by 4, go to step 2. Otherwise, go to step 5.
2. If the year is evenly divisible by 100, go to step 3. Otherwise, go to step 4.
3. If the year is evenly divisible by 400, go to step 4. Otherwise, go to step 5.
4. The year is a leap year (it has 366 days). The method isLeapYear needs to return true.
5. The year is not a leap year (it has 365 days). The method isLeapYear needs to return false.

## Approach:
- Put validation check at the top of the method.

## Key Observations:

- The basic solution requires multiple nested `if-statements`.
- I can simplify the `if-statements` into a single return by only return everything that makes a year a leap year:
  - year % 4 **equals** 0
  - year % 100 **does not equal** 0
  - year % 400 **equals** 0
- The second bullet has conditions that are based on one another (i.e. year % 4 and year % 100)

## Solution

`CodingExercise5.java`

---

# Coding Exercise 6: Building A Decimal Comparator

## Goal:

Write a method that returns true or false if two decimal numbers are the same up to three decimal places.

## Requirements

### 1. areEqualByThreeDecimalPlaces(`double` firstValue, `double` secondValue)

- Return Type: `boolean`
- Return true/false if the two numbers are the same up to the third decimal place.

## Approach:

- Used single return statement to return the result of comparing both parameters after multiplying them by 1,000 and `casting` to an int.

## Key Observations:

- I can't just check firstValue == secondValue since that will compare the entire value.
- To compare up to three decimal places, I can multiply each number by 1,000, and `cast` the result
  to an `int`, which will truncate the remaining decimal.
- The comparison can be done cleanly in a single `return` statement.

## Solution

`CodingExercise6.java`

---

# Coding Exercise 7: Creating An Equal Sum Checker

## Goal:

Write a method that returns true or false if the sum of the first two number equal the third.

## Requirements:

### 1. hasEqualSum(`int` firstValue, `int` secondValue, `int goal)

- Return Type: `boolean`
- Return true if the sum of firstValue & secondValue is the same

## Approach:

- Used a single return statement to return the comparison

## Key Observations:

- No observations

## Solution:

`CodingExercise7.java`

---

# Coding Exercise 8: Devising A Teen Number Checker

## Goal

Create a method that checks if there is a teen (between 13-19 inclusively) out of three numbers. Create another method that checks if a single number is between 13-19 inclusively.

## Requirements

### 1. hasTeen(`int` firstAge, `int` secondAge, `int` thirdAge)

- Return Type: `boolean`
- Use isTeen() to determine if any of the ages are teens

### 2.  isTeen(`int` age)

- Return Type: `boolean`
- Return if the age is between 13-19 inclusively

## Approach:

- For `isTeen()`, passed the check in one `return` statement.
- For `hasTeen()` passed the check in one `return` statement, using `isTeen()` as a helper

## Key Observations:

- Noticed when I am solving exercises containing 2 methods, a lot of the time a method takes information from the other, allowing me to cut out a lot of duplicate code.
  - After looking up, a method that helps break down a complex task, handle repetitive logic, or manage a specific piece of a larger calculation is called a `helper method`.

## Solution

`CodingExercise8.java`

---

# Coding Exercise 9: A Comprehensive Area Calculator

## Goal

Write 2 method both named area. One calculates the area of a circle, the other calculates the area of a rectangle.

## Requirements

### 1. area(`double` radius)

- Return Type: `double`
- Validation Check: 
  - radius < 0 &rarr; return -1
- Return the area of a circle


### 2. area(`double` x, `double` y)

- Return Type: `double`
- Validation Check: 
  - x < 0 OR y < 0 &rarr; return -1
- Return the area of a rectangle


## Approach: 

- First `area()`
  - I combined the check with the calculation, It mixes the validation with the actual work but since it read as a simple `if-else statement` I thought it read better this way.
  - I used the built-in Java method `Math.pow()` to get the exponent of a value.
  - I used the built-in Java method `Math.PI` to get the value of pi.
- Second `area()`
  - Same as first `area()`, combined the validation with actual work
  - Returned the value of multiplying x and y directly.

## Key Observations

I was very adamant that I was not going to mix validation with the return value. But after contemplating it, I believe it would read better to do it for simple guard clauses that read basically as a simple `if-else 
statement`.

## Solution File

`CodingExercise9.java`

---

# Coding Exercise 10: A Minutes-To-Years-And-Days Calculator

## Goal

Given a set number of minutes calculate the years and days then print them out.

## Requirements:

### 1. printYearsAndDays(`long` minutes)

- Return Type: `void`
- Validation Check: 
  - Minutes < 0 &rarr; print `Invalid Value`
- Print "`XX` min = `YY` y and `ZZ` d"
  - `XX` = original value of minutes
  - `YY` = calculated years
  - `ZZ` = calculated days

## Approach:

- Had validation check at the top of the method.
- Calculated the total hours, days, years, and remaining days from the parameter.
- Printed format using the calculated values.

## Key Observations:

- Whenever I'm tasked with the result being printed out. the method always seems the return type of`void`
- Kept calculations as `long` to keep it simple
- Could have placed the validation check inside the `println()` with the format as a ternary, but with all the `()` and other symbols for the ternary it appeared cluttered.

## Solution File

`CodingExercise10.java`

---

# Coding Exercise 11: An Equality Printer

## Goal

When given 3 numbers, determine if all numbers all the same, they are all different, or Neither are equal or different.

## Requirements

### printEqual(`int` num1, `int` num2, `int` num3)

- Return Type: `void`
- Validation Check: 
  - num1 < 0 OR num2 < 0 OR num3 < 0 &rarr; Print "Invalid Value"
- Print All numbers are equal 
  - example: 1, 1, 1
- Print All number are different 
  - example: 1, 2, 3
- Print Neither all are equal or different 
  - example: 1, 1, 2

## Approach:

- Added validation check at top of method.
- Used `if-else if statements` to print the message

## Key Observations

- Original had the `return` keyword to cut out the `else` block, but it didn't seem to cut down on code
- Originally had the variable names as "firstValue" etc. but it was long to type, and I felt that "num1" conveyed the same meaning as "firstValue".

## Solution File

`CodingExercise11.java`

---

# Coding Exercise 12: Designing A 'Playing Cat' Logic Program

## Goal:

Create a method that needs to determine if the cat is playing based on if it's summer and the temperature 

## Requirements:

### 1. isCatPlaying(`boolean` summer, `int` temperature)

- Return Type: `boolean`
- Cat is playing if temperature is 25-35
  - If it's summer Cat is playing if temperature is 25-45

## Approach:

- Created a variable for the upper limit of temperature
- Returned directly the comparison if temperature is within the range of the lower/upper limits

## Key Observations:

- Since the upper limit is variable, I attached the possible value to a variable using a ternary operator
- I thought about using a variable for the lower limit, but I assumed that it was implied with the variable temperature being used and `maxTemp` to signify a max temperature. I assume that the using a variable for 
this single value will make the code look cluttered.

## Solution File

`CodingExercise12.java`

---

# Coding Exercise 13: Determining Word Representation Of Numbers Accurately

## Goal:

Write a method called printNumberInWord. The method has one parameter **number** which is the whole number. The method needs to print
**"ZERO", "ONE", "TWO",... "NINE", "OTHER"** if the int parameter number is **0, 1, 2, ... 9** or **other** for any other number including negative numbers. 

## Requirements:

### 1. printNumberInWord(`int` number)
  - Return Type: `void`
  - Prints the number in word format or other for any number below 0 or above 9

## Approach:
- Use `switch` statement as an expression to assessing a value to variable
- Print out that word directly in a `println()`

## Key Observations:

- Problem can be solved with either an `if-else` statement or a `switch` statement.
- If you use an `enhanced switch` you can place it inside an `System.out.println` statement.
- Can assign the word directly to a variable
  - Makes it more readable
  - Doesn't have the problem of changing a `String` since variable is discarded once method is done running.

## Solution File

`CodingExercise13.java`

---

# Coding Exercise 14: Computing Month Length with Leap Year Consideration

## Goal:

Write a method isLeapYear with a parameter of type int named **year**. The parameter needs to be **greater than or equal to 1** and
**less than or equal to 9999**. If the parameter is not in that range return **false**. Otherwise, if it is in the valid range,
calculate if the year is a leap year and return **true** if it is.

Write another method named **getDaysInMonth** with two parameters **month** and **year**. Both of type **int**. If month is **< 1** or **> 12** return -1. If year is
**< 1** or **> 9999** return **-1**. This method needs to return the number of days in the month.

## Requirements

### 1. isLeapYear(`int` year)

  - Return Type: `boolean`
  - Validation Check: 
    - **year** needs to be >= 1 and <= 9999
  - Output: `true` &rarr; month is a leap year; `false` &rarr; if month is not a leap year

### 2. getDaysInMonth(`int` month, `int` year)

  - Return Type: `int`
  - Validation Check: 
    - **month** needs to be >= 1 and <= 12; **year** needs to be >= 1 and <= 9999
  - Output: days in the month based on if the year is a leap year
    - The only month that changes is February

## Approach:

- Used the code done in Coding Exercise 5 to complete the `isLeapYear()`
- Used a `switch expression` to return directly from `getDaysInMonth()`
- Use a ternary to return 28 or 29 based on if it's a leap year
- I put the default as 31 since so many months, and any month not listed would automatically have 31 days

## Key Observations:

- I can run the validation check for `month` inside of the `enhanced switch`
  - This mixes the responsibilities between the validation `if` statement and the `switch` statement.

## Solution File

`CodingExercise14.java`

---

# Coding Exercise 15 — Summing Odd Numbers in a Range

## Problem Summary

Implement two methods: `isOdd()` to determine if a number is positive and odd, and `sumOdd()` to return the sum of all odd numbers within a given 
inclusive range.

## Requirements

### 1. isOdd(`int` number)
- Return Type: `boolean`
- Validation Check:
  - numbers ≤ 0 &rarr; return false
- Return if the number is odd

### 2. sumOdd(`int` start, `int` end)

- Validation Check:
  - end < start &rarr; return -1
  - start < 0 AND end < 0 &rarr; return -1
- Use `isOdd` as a helper method.
- Return the sum of the odd values from start to end

## Approach

- Validated input using guard clauses.
  - Combined validation check with the return statement in `isOdd()`
  - Only checked if `end < start || start < 0`
- `isOdd()` checked if number is not evenly divisible by 2.
- Created a variable to ensure that the first number we start with is odd called `oddStart`
- Created a variable to hold the sum called `sumOfOddNumbers`
- Looped from oddStart until end incrementing the variable by 2

## Key Observations

- Guard clauses reduce nesting.
- Helper method prevents duplicated odd-checking logic.
- the "initialization" part of a for loop is optional, still need a `;` for that portion.
- When trying to understand how to optimize my loop, I should look for 3 things:
  - Can I skip the Line
  - Am I looking at things I don't need to look at?
  - Am I doing the same chore twice?

## Solution File

`CodingExercise15.java`

---

# Coding Exercise 16: Identifying Palindromic Numbers For Enhanced Numeric Validation

## Problem Summary:

Implement a method that returns `true` or `false` if the parameter is a Palindrome. Please note that a negative number can be a palindrome.

A palindrome is a number that when reversed is the same as the original number (e.g. 1111 or 1221)

## Requirements:

### 1. isPalindrome(`int` number)

- Return if the parameter is a palindrome or not.


## Approach:

- Created variable of type `int` named originalNumber that holds the original value of number which mutated
- Created variable of type `int` named numberInReverse that holds the value 0, but will hold the number in reverse order
- Created a while loop that will continue as long as `originalNumber` doesn't equal 0.
  - Covers negative numbers since negative numbers can be considered palindromes.
- Multiplied numberInReverse by 10.
- Added the last digit from `originalNumber` to `numberInReverse`
- Got rid of the last digit in `originalNumber`
- Compared `number` to `numberInReverse` and return the result

## Key Observations:

- When removing the last digit `/ 10` removes it regardless of if its negative or positive.
- In order to compare the numbers, a temp variable was needed to hold the value temporarily.
- In order to add the next digit you need to `* 10` to add a 0, therefore being able to add the next digit from `originalNumber`
- Depending on where you put this expression, you could end up adding another 0 at the end of reverse, resulting in the return statement always return `false`.

## Solution File

`CodingExercise16.java`

---

# Coding Exercise 17: Summing The First And Last Digits Of An Integer

## Problem Summary

Implement a method that takes the first and last number of a given number and return their sum. If the number is negative, return 
-1 to indicate an invalid value.

## Requirements:

### 1. SumFirstAndLastDigit(`int` number)

- Validation Check:
  - If number is negative &rarr; return -1
- Get the last digit of `number`
- Get the first digit of `number`
- Add them together
- Return the result

## Approach:

- Validation check at the top
- Created a variable of type `int` named lastDigit that holds the last digit in `number`
- Created a variable of type `int` named firstDigit that holds the value of `number` but will be changed to hold the first digit in `number`
- Created a variable that will continue until there is only one digit in `firstDigit`
  - This means if `number` is only one digit, both `firstDigit` and `lastDigit` will be the same number
- Returned the sum of `firstDigit` and `lastDigit`

## Key Observations

- Had to change the condition in while loop due to if I continue until `firstDigit > 0 ` is false I'll end up with `firstDigit` as 0.
- Code is possible with a `for` statement as long as I put the condition as the same in the header. But it was easier to of it with an `while` statement.

## Solution File

`CodingExercise17.java`

---

# Coding Exercise 18: Calculating The Sum Of All Even Digits

## Problem Summary:

Implement a method that returns that sum of the even digits in the number. If the number was negative, return -1 to indicate an invalid value.

## Requirements:

### 1. getEvenDigitSum(`int` number)

- Validation Check:
  - If number is negative &rarr; return -1
- Get the last digit of `number`
- Check if that digit is negative
  - Add to sum if it is
- return the sum

## Approach:

- Validation check at the top
- Create a `int` variable named sum to hold the value of even digits
- Created a for loop that loops until i (which holds the value of `number`) isn't 0
- Check if the last digit in **i** is even
  - Add the digit to sum if true
- Return the value of sum

## Key Observations

- Could have used a while loop, but used a for loop since the `for` statement header creates a temporary variable that can be 
mutated 
- Initialized a variable of type `int` called lastDigit that will hold the last digit in `i`
  - In JShell you learn about initializing variables on th same line using `,` it works wonders here.
  - By creating `i` and `lastDigit` in the `for` statement header you created the variables you needed in the narrowest scope 
  possible.

## Solution File

`CodingExercise18.java`

---

# Coding Exercise 19: Checking For A Shared Digit Between Two Numbers

## Problem Summary:

Implement a method that checks two numbers between 10 - 99 inclusively. The method needs to return whether a digit appears in both numbers.

## Requirements:

### 1. hasSharedDigit(`int` num1, `int` num2)

- Validation Check:
  - If `num1` or `num2` is less than 10 OR greater than 99 &rarr; return false
- Get the last digit of `num1`
- Check if that digit is either digit in `num2`
- If not, get the final digit in `num1` and repeat above

## Approach:

- Validation check at the top
- Created four variables of type `int` that holds each digit in `num1` and `num2` respectively
- Return the result of comparing all four variables

## Solution File

`CodingExercise19.java`

---

# Coding Exercise 20: Evaluating The Last Digit For Multiple Integer Comparisons

## Problem Summary:

Implement a method that takes three numbers between 10 - 1000 inclusively and determine if at least two of them share the rightmost digit.

## Requirements:

### 1. hasSameLastDigit(`int` num1, `int` num2, `int` num3)

- Validation Check:
  - If `num1`, `num2`, or `num3` is below 10 OR above 1,000 &rarr; return false;
- Get the last digit of `num1`, `num2`, and `num3`
- Return true if any of the last digits are the same

### 2, isValid(`int` number) 

- return if `number` is between 10 AND 1,000

## Approach:

1. hasSameLastDigit():
   - Validation check at the top
     - used `isValid()` to conduct validation check
   - Created three variables of type `int` named num1LastDigit, num2LastDigit, and num3LastDigit that will hold the values of the 
   rightmost digit of the three variables.
   - Return the result of comparing the above variables against each other

2. isValid():
   - Return directly if `number` is greater than or equal to 10 AND less than or equal to 1,000

## Solution File

`CodingExercise20.java`

---

# Coding Exercise 21: Listing All Factors Of A Given Number

## Problem Summary:

Implement a method that prints all the factors of a given number. If the number is less than 1, print "Invalid Value".

## Requirements:

### 1. printFactors(`int` number)

- Validation Check:
  - If `number` less than 1 &rarr; Print "Invalid Value"
- Print all factors of the number

### Notes:

A factor of a number is an integer which divides that number wholly (i.e. without leaving a remainder).

## Approach:

- Implemented Validation Check
- Looped from starting 1 until the half of the number
- If `number` can be evenly divisible by the loop number &rarr; print the number
- Finally print the number

## Solution File

`CodingExercise21.java`

---

# Coding Exercise 22: Deriving The Greatest Common Divisor (GCD) Efficiently

## Problem Summary:

Implement a method that returns the greatest common divisor between them. If either number is below 10 return 01.

## Requirements:

### 1. getGreatestCommonDivisor(`int` first, `int` second)

- Validation Check:
  - If `first` or `second` below 10 &rarr; return -1
- Determine which number is smaller
- Find a divisor that divides evenly for that number
- Check if that number also divides the other number
- Return the greatest common divisor

### Notes:

The greatest common divisor is the largest positive integer that can fully divide each of the integers (i.e. without leaving a remainder).

## Approach:

- Implemented Validation Check
- Initialized two variables of type `int` named smallestNum & largestNum respectively. These numbers will hold the smallest & largest number between the two
- Created an early return `if` statement that checks if `largestNum` can be easily divided by `smallestNum`
  - If that's the case then `smallestNum` is the GCD and we can return early we other checks
- Initialized a variable of type `int` named gcd that will hold the GCD
- Looped until the loop variable is greater than half of `smallestNum`
- Checked if first and second can be evenly divided by the loop variable
- Returned the gcd

## Solution File

`CodingExercise21.java`

---

# Coding Exercise 23: Confirming Perfect Numbers Through Sum Of Proper Divisors

## Problem Summary:

Implement a method that calculates if the number is **perfect**. Then return true if the number is **perfect**.

## Notes:

A perfect number is a **positive integer** which is equal to the sum of its proper positive divisors. Proper positive divisors are positive 
integers that fully divide the perfect number without leaving a remainder and exclude the perfect number itself.

## Requirements:

### 1. isPerfectNumber(`int` number)

- Validation Check:
  - If `number` less than 1 &rarr; return false
- Find all the divisor of `number`
- Add them all together
- Compare the sum to the original value of `sum`

## Approach:

- Implemented Validation Check
- Initialized a variable of type `int` named **sum** to hold the sum of add all the divisors together
- Looped until the iteration variable reaches half of **number**
- If **number** is evenly divisible by the iteration variable, add it to **sum**
- Compare **number** to **sum** and return the result

## Key Observations:

- Assigned the value 1 to **sum**. This is because regardless of the number, 1 is always a factor.
- The Loop iterator starts at 2, because I already accounted for 1 by assigning the value 1 to **sum**.

## Solution File

`CodingExercise22.java`

---

# Coding Exercise 24: Converting Digits Into Words And Handling Edge Cases

## Problem Summary:

Implement a method that print out number in word format. If the number is negative, print "Invalid Value".

Example:
123
One
Two
Three

## Requirements:

### 1. numberToWords(`int` number)

- Validation Check:
  - If **number** less than 0 &rarr; Print "Invalid Value"
- Check the number to see if it's zero
  - Print "Zero"
- Reverse the number
- Take each digit from the reverse number
- Convert that digit into a word (e.g. "Zero", "One", "Two", etc.) and print it out
- Remove the last digit from **number**
- Check the amount of digits in the number
  - Print "Zero" for each missing digit

### 2. reverse(`int` number)

- Take each digit from **number** and returned it in reverse order
- Needs to also do negative numbers.

### 3. getDigitCount(`int` number)

- Count each digit found in **number**
- Return the number of digits in **number**

---

# Coding Exercise 25: Managing Flour Pack Requirements With Limited Bucket Sizes

## Problem Summary
Write a method named `canPack` that determines if it is possible to make a package with an exact target weight using a given number of big and small flour bags.

### Parameters
* `bigCount`: The number of large flour bags available (**5 kilos** each).
* `smallCount`: The number of small flour bags available (**1 kilo** each).
* `goal`: The exact target weight, in kilos, required to assemble the package.

### Rules & Constraints
* **Total Weight**: The combined weight of the available bags must be at least equal to `goal`.
* **No Partial Bags**: Only full, undivided bags can be used. If a big bag exceeds the remaining goal amount, it cannot be used.
* **Leftovers Allowed**: It is acceptable to have unused bags left over, as long as a combination of full bags matches the exact `goal`.
* **Validation**: If any of the parameters are negative, the method must automatically return `false`.

### Examples
* `canPack(2, 0, 9)` &rarr; returns `false` (2 big bags = 10 kilos; cannot divide a big bag to reach 9)
* `canPack(1, 5, 9)` &rarr; returns `true` (1 big bag + 4 small bags = 9 kilos)
* `canPack(-3, 2, 12)` &rarr; returns `false` (negative parameter)

### Pseudocode (Instructions)
1. Check if the parameters are valid.
2. Check how many full big bags (`bigCount`) can fit inside `goal`.
3. Determine if you have enough big bags to fit inside `goal`.
3. Determine how much of `goal` is left after taking away the `bigCount` that can fit.
4. Check if `smallCount` can cover the remaining `goal`
5. Return the result

### Solution File
`CodingExercise25.java`

---

# Coding Exercise 26: Identifying The Largest Prime Factor Of A Number

## Problem Summary
Write a method named `getLargestPrime` that calculates a given numbers largest prime factor and returns it.

### Parameters
* `number`: The number from which we derive the largest prime factor from

### Rules & Constraints
* **Validation**: If the parameter is negative, the method needs to return **-1**
* **No Primes**: If the number doesn't have a prime factor, the method needs to return **-1**
* **Invalid Primes**: The numbers **0** and **1** aren't primes

### Examples
* `getLargestPrime(21)` &rarr; returns **7**
* `getLargestPrime(217)` &rarr; returns **31**
* `getLargestPrime(0)` &rarr; returns **-1**
* `getLargestPrime(45)` &rarr; returns **5**
* `getLargestPrime(-1)` &rarr; returns **-1**

### Pseudocode (Instructions)
1. Check if the parameter is valid.
2. Check if a range of numbers is can evenly divide `number`.
3. Repeatedly divide `number` by the divisor until it can't do so evenly.
4. Check if `number` is 1
5. IF `number` is 1 return the last factor that was able to evenly divide it
6. ELSE return `number` since that means `number` itself is a prime number

### Solution File
`CodingExercise26.java`

---

# Coding Exercise 27: Constructing A Diagonal Star Pattern With Loops

## Problem Summary
Write a method named `printSquareStar` that generates a rectangular pattern of stars (`*`).

### Parameters
* `number`: Determines how many `*` are printed, as well as how many rows/columns

### Rules & Constraints
* **Validation**: If `number` is less than 5, the method needs to print `Invalid Value`.
* **Star Placement**: The placement of stars need to follow a particular order
  * In the first and last **row**
  * In the first and last **column**
  * When the **row** number and the **column** number are the same
  * When the column number equals `number - currentRow + 1`
* **Spaces**: When not printing stars, print `" "` (an empty space) instead

### Examples
* `printSquareStar(5)`:

    *****
    ** **
    * * *
    ** **
    *****

* `printSquareStar(8)`:

    ********
    **    **
    * *  * *
    *  **  *
    *  **  *
    * *  * *
    **    **
    ********

### Pseudocode (Instructions)
1. Check if parameter is valid.
2. Check if we are in the first or last `row`.
   * IF YES &rarr; print a `*`
3. Check if we are in the first or last `column`.
   * IF YES &rarr; print a `*`
4. Check if `row` or `column` are the same.
   * IF YES &rarr; print a `*`
   * IF NO &rarr; print a `" "`
5. Check if you're the column you are in is `number - currentRow + 1`
6. After the last column move to the next line

### Solution File
`CodingExercise26.java`

---

# Coding Exercise 28: Interactive Summation And Average Calculator From User Input

## Problem Summary
Write a method named `inputThenPrintSumAndAverage` that reads `int` number's from the keyboard. When the input is not an 
`int`, print the message **SUM = XX AVG = YY**
* **XX** = sum
* **YY** = average

### Parameters
* none

### Rules & Constraints
* **Validation**: If the parameter is not a `int` or a number at all, quit out of the method.
* **Average Data Type**: The data type for `average` must be of type `long`.
* **Sum Data Type**: The data type for `sum` must be of type `int`.
* **Early Invalid Input**: Users might exit early. Average and sum must both equal 0 in this instance.

### Examples
1. First Example:
   * Input: 1, 2, 3, 4, 5, a
   * Output: SUM = 15 AVG = 3

2. Second Example
   * Input: hello
   * Output: SUM = 0 AVG = 0

### Pseudocode (Instructions)
BEGIN `inputThenPrintSumAndAverage`:
1. SET `sum` to 0
2. SET `avg` to 0
3. SET `loopCount` to 0
4.
   * DO
      * PROMPT user for a whole number and STORE in input
      * IF input **IS** a whole number:
        * ADD `input` to `sum`
        * INCREMENT `loopCount` by 1
   * WHILE input **IS** a whole number
5. IF `loopCount` equals 0:
   * PRINT `SUM = 0 AVG = 0`
   * ELSE:
     * SET `avg` to rounded up version of `sum / loopCount`
     * PRINT `"SUM = " + sum + "AVG = " + avg`

### Solution File
`CodingExercise28.java`

---

# Coding Exercise 29: Efficient Paint Job Planning With Bucket Calculations

## Problem Summary
Bob needs to calculate how many buckets is need to paint an area. Create **3** methods named `getBucketCount` that each take in different parameters:
1. `getBucketCount()`:
   * When given a height, width, area per bucket, and the amount of extra buckets calculate how many buckets Bob will need to 
   buy to do his job.
2. `getBucketCount()`:
   * Bob doesn't like putting 0 for extra buckets, so I must create a method that calculates how many buckets Bob needs to buy as 
   though he had 0 buckets.
3. `getBucketCount()`:
   * Bob sometimes doesn't know the width or height of the wall, but he knows the area. So, I must create a method that calculates 
   how many buckets Bob needs to buy based on the area

### Parameters
1. `getBucketCount`:
   * `double width`: Represents the width of the wall
   * `double height`: Represents the height of the wall
   * `double areaPerBucket`: Represents the amount of area per bucket
   * `int extraBuckets`: Represents how many buckets Bob already owns
2. `getBucketCount`:
  * `double width`: Represents the width of the wall
  * `double height`: Represents the height of the wall
  * `double areaPerBucket`: Represents the amount of area per bucket
3. `getBucketCount`:
   * `area`: Represents the area that needs to be covered
   * `areaPerBucket`: Represents the amount of area per bucket

## Rules & Constraints
1. `getBucketCount`
   * **Validation**: If `width`, `height`, or `areaPerBucket` less than or equal to 0 **OR** `extraBucket` less than 0 &rarr; return **-1** to
   indicate an invalid value
   * **No Partial Buckets**: Bob can buy buckets half full so the buckets he needs to buy needs to be a whole number
2. `getBucketCount`
   * **Validation**: If `width`, `height`, or `areaPerBucket` less than or equal to 0 &rarr; return **-1** to indicate an invalid value
   * **Zero Buckets**: This method should only be used if Bob has no buckets at home
3. `getBucketCount`
   * **Validation**: If `area` or `areaPerBucket` less than or equal to 0 &rarr; return **-1** to indicate an invalid value
   * **Only Area Is Known**: This method should only be used if Bob only knows the area

## Examples
1. getBucketCount(width, height, areaPerBucket, extraBuckets):
   * getBucketCount(-3.4, 2.1, 1.5, 2); &rarr; **return -1**
   * getBucketCount(3.4, 2.1, 1.5, 2); &rarr; **return 3**
   * getBucketCount(2.75, 3.25, 2.5, 1); &rarr; **return 3**
2. getBucketCount(width, height, areaPerBucket):
   * getBucketCount(-3.4, 2.1, 1.5); &rarr; **return -1**
   * getBucketCount(3.4, 2.1, 1.5); &rarr; **return 5**
   * getBucketCount(7.25, 4.3, 2.35); &rarr; **return 14**
3. getBucketCount(area, areaPerBucket):
   * getBucketCount(3.4, 1.5); &rarr; **return 3**
   * getBucketCount(6.26, 2.2); &rarr; **return 3**
   * getBucketCount(3.26,0.75); &rarr; **return 5**

### Pseudocode (Instructions)
BEGIN `getBucketCount`:
1. IF `width <= 0` **OR** `height <= 0` **OR** `areaPerBucket <= 0` **OR** `extraBuckets < 0`:
   * RETURN **-1**
2. RETURN CALL `getBucketCount((width * height), areaPerBucket) - extraBuckets`

BEGIN `getBucketCount`:
1. RETURN CALL `getBucketCount(width, height, areaPerBucket, 0)`

BEGIN `getBucketCount`:
1. IF `area <= 0` **OR** `areaPerBucket <= 0`:
   * RETURN **-1**
2. RETURN ROUND_UP(`area / areaPerBucket`)

### Solution File
`CodingExercise29.java`

---

# Coding Exercise 30: Sum Calculator Implementation

## Problem Summary
Create a class named `SimpleCalculator` that has two fields: **firstNumber** and **secondNumber** of type `double`. You need to be able 
to set and get the value from these fields. as well as create methods to perform addition, multiplication, subtraction, and division on 
them.

### Parameters
* **firstNumber**: the first number in which the program can perform multiple math operations on.
* **secondNumber**: the second number in which the program can perform multiple math operations on.

### Rules & Constraints
* **Encapsulation**: Access to the fields should not be `public`. Must create Getters and Setters for fields.
* **Field Data Type**: The operations must be performed on `double`s.
* **Division Method Validation**: If **secondNumber** is 0 then the method must return 0 


### Example
```Java
SimpleCalculator calculator = new SimpleCalculator();
calculator.setFirstNumber(5.0);
calculator.setSecondNumber(4);
System.out.println("add = " + calculator.getAdditionResult());
System.out.println("subtract = " + calculator.getSubtractionResult());
calculator.setFirstNumber(5.25);
calculator.setSecondNumber(0);
System.out.println("multiply = " + calculator.getMultiplicationResult());
System.out.println("divide = " + calculator.getDivisionResult());
```
Expected output:
````text
add= 9.0
subtract= 1.0
multiply= 0.0
divide= 0.0
````


### Pseudocode (Instructions)
````text
CLASS SimpleCalculator:
  DECLARE PRIVATE firstNumber
  DECLARE PRIVATE secondNumber

  METHOD getAdditionResult()
    RETURN THIS.firstNumber + THIS.secondNumber
  END METHOD

  METHOD getSubtractionResult()
    RETURN THIS.firstNumber - THIS.secondNumber
  END METHOD

  METHOD getMultiplicationResult()
    RETURN THIS.firstNumber * THIS.secondNumber
  END METHOD

  METHOD getDivisionResult()
    IF THIS.secondNumber is 0
      RETURN 0
    END IF
    RETURN THIS.firstNumber / THIS.secondNumber
  END METHOD

  METHOD getFirstNumber()
    RETURN firstNumber
  END METHOD

  METHOD setFirstNumber(firstNumber)
    SET THIS.firstNumber to firstNumber
  END METHOD

  METHOD getSecondNumber()
    RETURN secondNumber
  END METHOD

  METHOD setSecondNumber(secondNumber)
    SET THIS.secondNumber to secondNumber
  END METHOD
END SimpleCalculator

BEGIN MAIN
  CREATE new SimpleCalculator object as calculator

  CALL calculator.setFirstNumber(5.0)
  CALL calculator.setSecondNumber(4)
  PRINT "add = " + CALL calculator.getAdditionResult()
  PRINT "subtract = " + CALL calculator.getSubtractionResult()

  CALL calculator.setFirstNumber(5.25)
  CALL calculator.setSecondNumber(0)
  PRINT "multiply = " + CALL getMultiplicationResult()
  PRINT "divide = " + CALL getDivisionResult()
END MAIN
````

### Solution File
`CodingExercise30.java`

---

# Coding Exercise 31: Sum Calculator Implementation

## Problem Summary
Create a class named `Person` that has 3 fields named **firstName**, **lastName**, and **age**. Then create a `isTeen()` that returns `true` or `false` if 
age is within 12 and 20. This class needs to be able to print the full name using **firstName** and **lastName**.

## Parameters
* **firstName**: the first name of a person.
* **lastName**: the last name of a person.
* **age**: the age of a person

## Rules & Constraints
* **Encapsulation**: Access to the fields should not be `public`. Must create Getters and Setters for fields.
* **Age Validation**: If **age** is less than 0 or greater than 100 &rarr; set age to 0.
* **Print Full Name**: There are requirements on how the name should look based on what's passed.
  * If both **firstName** and **lastName** are empty print an empty `String`
  * If **lastName** is empty, print only **firstName**
  * If **firstName** is empty, print only **lastName**
  * Other print both **firstName** and **lastName**

## Example
````Java
Person person = new Person();
person.setFirstName("");   // firstName is set to empty string
person.setLastName("");    // lastName is set to empty string
person.setAge(10);
System.out.println("fullName = " + person.getFullName());
System.out.println("teen = " + person.isTeen());
person.setFirstName("John");    // firstName is set to John
person.setAge(18);
System.out.println("fullName = " + person.getFullName());
System.out.println("teen = " + person.isTeen());
person.setLastName("Smith");    // lastName is set to Smith
System.out.println("fullName = " + person.getFullName());
````
Expected Output:
```` text
fullName=
teen= false
fullName= John
teen= true
fullName= John Smith
````

## Pseudocode (Instructions)
````text
CLASS Person
  DECLARE PRIVATE firstName
  DECLARE PRIVATE lastName
  DECLARE PRIVATE age

  METHOD getFullName()
    IF firstName AND lastName is EMPTY
      RETURN ""
    IF firstName is EMPTY
      RETURN lastName
    IF lastName is EMPTY
      RETURN firstName
    ELSE
      RETURN firstName + lastName
  END METHOD

  METHOD isTeen()
    IF age is less than 12 OR greater than 20
      RETURN FALSE
    ELSE 
      RETURN TRUE
  END METHOD

  METHOD getFirstName()
    RETURN firstName
  END METHOD

  METHOD setFirstName()
    SET THIS.firstName to firstName
  END METHOD

  METHOD getLastName()
    RETURN lastName
  END METHOD

  METHOD setLastName()
    SET THIS.lastName to lastName
  END METHOD

  METHOD getAge()
    RETURN age
  END METHOD

  METHOD setAge()
    IF age is less than 0 OR greater than 100
      RETURN THIS.age = 0
    END IF
    SET THIS.age to age
  END METHOD
END Person

BEGIN Main
  CREATE new Person object as person

  CALL person.setFirstName("")
  CALL person.setLastName("")
  CALL person.setAge(10)
  PRINT "fullName = " + CALL person.getFullName()
  PRINT "teen = " + CALL person.isTeen()
  CALL person.setFirstName("John")
  CALL person.setAge(18)
  PRINT "fullName = " + CALL person.getFullName()
  PRINT "teen = " + CALL person.isTeen()
  CALL person.setLastName("Smith")
  PRINT "fullName = " + CALL person.getFullName()
END Main
````

## Solution File
`CodingExercise31.java`

---

# Coding Exercise 32: Sum Calculator Implementation

## Problem Summary
Create a class named `Wall` with two instance fields **width** and **height**. Create getters and setters. Then create a method named 
`getArea()` to return the area of the wall.

## Parameters
* **width**: The width of the wall.
* **height**: The height of the wall.

## Rules & Constraints
* **Validation**: If `width` is less than **0** set `width` to **0**, same with `height`.
* **Encapsulation**: The fields shouldn't be easily accessible, the must be `private` with their own getters and setters.
* **Constructors**: Need to create **2** constructors. a no-args constructor, and a constructor with `width` and `height` as parameters


## Example
```Java
Wall wall = new Wall(5,4);
System.out.println("area= " + wall.getArea());

wall.setHeight(-1.5);
System.out.println("width = " + wall.getWidth());
System.out.println("height = " + wall.getHeight());
System.out.println("area = " + wall.getArea())
```
Expected output:
````text
area = 20.0
width = 5.0
height = 0.0
area = 0.0
````


### Pseudocode (Instructions)
````text
CLASS Wall
  DECLARE PRIVATE width
  DECLARE PRIVATE height

  CONSTRUCTOR()
    CALL THIS(0, 0)
  END CONSTRUCTOR
  
  CONSTRUCTOR(width, height)
    IF width LESS THAN 0
      SET THIS.width to 0
    ELSE
      SET THIS.width to width
    END IF
    
    IF height LESS THAN 0
      SET THIS.height to 0
    ELSE
      SET THIS.height to height
    END IF
  END CONSTRUCTOR
  
  METHOD getArea()
    RETURN width multiplied by height
  END METHOD

  METHOD getWidth()
    RETURN width
  END METHOD
  
  METHOD setWidth(width)
    IF width LESS THAN 0
      SET THIS.width to 0
    ELSE
      SET THIS.width to width
    END IF
  END METHOD
  
  METHOD getHeight()
    RETURN height
  END METHOD
  
  METHOD setHeight(height)
    IF height LESS THAN 0
      SET THIS.height to 0
    ELSE
      SET THIS.height to height
  END METHOD
END Wall

CLASS Main
  CREATE new Wall object as wall(5,4)
  PRINT "area = " + CALL wall.getArea()
  
  CALL wall.setHeight(-1.5)
  PRINT "width = " + CALL wall.getWidth()
  PRINT "height = " + CALL wall.getHeight()
  PRINT "area = " + CALL wall.getArea()
END Main
````

### Solution File
`CodingExercise32.java`

---

# Coding Exercise 33: Point Class and Distance Calculation

## Problem Summary
Create a class named `Point`. This class needs two fields `x` & `y` of type `int`. I need to create **2** constructors, getters and setters and **3** methods with the name `distance` to calculate the distance from certain points.
  * First: `distance()` needs to calculate the distance from `x` & `y` from **(0,0)**
  * Second: `distance(Point point)` needs to calculate the distance from this instance of point from another point object.
  * Third: `distance(int x, int y)` needs to calculate the distance from the  parameters and this instance of **Point**

## Parameters
* `x`: the first point that we would need to find the distance from.
* `y`: the second point that we would need to find the distance from.

## Rules & Constraints
* **Encapsulation**: The fields shouldn't be easily accessible, the must be `private` with their own getters and setters.
* **Constructors**: Need to create **2** constructors. a no-args constructor, and a constructor with `x` and `y` as parameters
* **Calculation**: The formula to calculate the distance is **d(A,B)=√ (xB − xA) * (xB - xA) + (yB − yA) * (yB - yA)**
  * **xB** and **yB** refers to that **objects** `x` and `y` values
* **Data Type**: Both parameters need to be of type `int`



## Example
```Java
Point first = new Point(6,5);
Point second = new Point(3,1);
System.out.println("distance(0,0) = " + first.distance());
System.out.println("distance(second) = " + first.distance(second));
System.out.println("distance(2,2 )= " + first.distance(2,2));

Point point = new Point();
System.out.println("distance() = " + point.distance());
```
Expected output:
````text
distance(0,0) = 7.810249675906654
distance(second) = 5.0
distance(2,2) = 5.0
distance() = 0.0
````


### Pseudocode (Instructions)
````text
CLASS Point
  DECLARE PRIVATE x
  DECLARE PRIVATE y

  CONSTRUCTOR()
    CALL THIS(0, 0)
  END CONSTRUCTOR
  
  CONSTRUCTOR(x, y)
    SET THIS.x to x
    SET THIS.y to y
  END CONSTRUCTOR
  
  METHOD distance()
    RETURN CALL distance(0, 0)
  END METHOD

  METHOD distance(point)
    RETURN √(x - CALL point.getX())^2 + (y - CALL point.getY())^2
  END METHOD
  
  METHOD distance(x, y)
    CREATE new Pont object as point(x,y)
    RETURN CALL distance(point)
  END METHOD
  
  METHOD getX()
    RETURN x
  END METHOD
  
  METHOD setX(x)
    SET THIS.x to x
  END METHOD
  
  METHOD getYt()
    RETURN y
  END METHOD
  
  METHOD setY(y)
    SET THIS.y to y
  END METHOD
END Wall

CLASS Main
  CREATE new Point object as first(6,5)
  CREATE new Point object as second(3,1)
  PRINT "distance(0,0) = " + CALL first.distance()
  PRINT "distance(second) = " + CALL first.distance(second)
  PRINT "distance(2,2) = " + CALL first.distance(2,2)
  
  CREATE new Point object as point()
  PRINT "distance() = " + CALL point.distance()
END Main
````

### Solution File
`CodingExercise33.java`

---

# Coding Exercise 33: Carpet Cost Calculator

## Problem Summary
We need to calculate the price of carpeting rectangular room. To do so create a **Floor** class with **2** fields named **width** and **length**. This 
class will have **1** constructor with **width** and **length** as parameters. Create a method in this class named **getArea()** that returns the 
area of the floor. Then, create a **Carpet** class with **1** field named **cost**. This class will only have **1** parameter. This class will have **1** 
constructor with **cost** as a parameter.This class will just have the method **getCost()** which is used to return the **cost** value. Finally 
create a **Calculator** class with **2** fields named **floor** and **carpet**. This class should only have **1** constructor, and **1** method named 
**getTotalCost()** that calculates the total cost for covering the floor area with carpet and returns it.

## Parameters
1. `Floor` Class
   * `width`: Represents the width of the floor.
   * `length`: Represents the length of the floor.
2. `Carpet` Class
   * `cost`: Represents the cost of the carpet.
3. `Calculator` Class
   * `floor`: Represents floor area that needs to be covered
   * `carpet`: Represents the cost for the carpet per square foot.

## Rules & Constraints
* **Encapsulation**: The fields shouldn't be easily accessible, the must be `private` with their own getters.
* **Validation**: If `width`, `length`, or `cost` are less than 0, I need to set those fields to **0**.
* **Calculation**: The formula to calculate the total cost is by multiplying the area of the floor (width times length) by the price per square meter of carpet
* **Data Type**: These are the required data types for each field
  * `width` and `length`: `double`
  * `cost`: double
  * `floor` and `carpet`: `Floor`, `Carpet` (I assume this means that I'm passing objects as instance fields)



## Example
```Java
Carpet carpet = new Carpet(3.5);
Floor floor = new Floor(2.75, 4.0);
Calculator calculator = new Calculator(floor, carpet);
System.out.println("total = " + calculator.getTotalCost());
carpet = new Carpet(1.5);
floor = new Floor(5.4, 4.5);
calculator = new Calculator(floor, carpet);
System.out.println("total= " + calculator.getTotalCost());
```
Expected output:
````text
total = 38.5
total = 36.45
````


### Pseudocode (Instructions)
````text
CLASS Floor
  DECLARE PRIVATE width
  DECLARE PRIVATE length
  
  CONSTRUCTOR(width, length)
    IF width is less than 0
      SET THIS.width to 0
    ELSE  IF length is less than 0
      SET THIS.length to 0
    ELSE
      SET THIS.width to width
      SET THIS.length to length
    END IF
  END CONSTRUCTOR
  
  METHOD getArea()
    RETURN width * length
  END METHOD
END Floor

CLASS Carpet
  DECLARE PRIVATE cost
  
  CONSTRUCTOR(cost)
    IF cost is less than 0
      SET THIS.cost to 0
    ELSE 
      SET THIS.cost to cost
    END IF
  END CONSTRUCTOR
  
  METHOD getCost()
    RETURN cost
  END METHOD
END Carpet

CLASS Calculator
  DECLARE PRIVATE floor
  DECLARE PRIVATE carpet
  
  CONSTRCUTOR(floor, carpet)
    SET THIS.floor to floor
    SET THIS.carpet to carpet
  END CONSTRUCTOR
  
  METHOD getTotalCost()
    RETURN CALL floor.getArea() * CALL carpet.getCost()
  END METHOD
END Calculator

CLASS Main
CREATE Carpet carpet(3.5)
CREATE Floor floor(2.75, 4.0)
CREATE Calculator calculator(floor, carpet)
PRINT "total = " + CALL calculator.getTotalCost()

INITIALIZE carpet(1.5)
INITIALIZE floor(5.4, 4.5)
INITIALIZE calculator(floor, carpet)
PRINT "total = " + CALL calculator.getTotalCost()
END Main
  
````

### Solution File
`CodingExercise34.java`

---

# Coding Exercise 35: Complex Number Operations

## Problem Summary
Create a class with the name **ComplexNumber** that has **2** fields named **real** and **imaginary** of type `double`. Create **1** constructor with parameters **real** and **imaginnary** of type `double` as parameters. Then create the following methods:
  * **getReal()**: Returns the value of **real**
  * **getImaginary()**: Returns the value of **imaginary**
  * **add()**: Has two parameters of **real** and **imaginary** of type `double`. It needs to add those parameters to the fields.
  * Overloaded **add()**: An overloaded **add()** with **1** parameter of type **ComplexNumber**. It needs to add the complex number to the fields.
  * **subtract()**: Has two parameters of **real** and **imaginary** of type `double`. It needs to subtract those parameters to the fields.
  * Overloaded **subtract**: An overloaded **subtract()** with **1** parameter of type **ComplexNumber**. It needs to subtract the complex number to the fields.

## Parameters
* **real**: Represents the real number.
* **imaginary**: Represents the imaginary number.
* **ComplexNumber**: Represents another object created to add/subtract to the current object.

## Rules & Constraints
* **Encapsulation**: The fields shouldn't be easily accessible, the must be `private` with their own getters.
* **Calculation**: The formula to calculate the complex number is: 
  *  **To add or subtract two complex numbers, just add or subtract the corresponding real and imaginary parts. For instance, the sum of 5 + 3i and 4 + 2i is 9 + 5i. For another, the sum of 3 + i and –1 + 2i is 2 + 3i.**

## Example
```Java
ComplexNumber one = new ComplexNumber(1.0, 1.0);
ComplexNumber number = new ComplexNumber(2.5, -1.5);
one.add(1,1);
System.out.println("one.real = " + one.getReal());
System.out.println("one.imaginary = " + one.getImaginary());
one.subtract(number);
System.out.println("one.real = " + one.getReal());
System.out.println("one.imaginary = " + one.getImaginary());
number.subtract(one);
System.out.println("number.real = " + number.getReal());
System.out.println("number.imaginary = " + number.getImaginary());
```

Expected output:
````text
one.real = 2.0
one.imaginary = 2.0
one.real = -0.5
one.imaginary = 3.5
number.real = 3.0
number.imaginary = -5.0
````


### Pseudocode
````text
CLASS ComplexNumber
  DECLARE PRIVATE real
  DECLARE PRIVATE imaginary

  CONSTRUCTOR(real, imaginary)
    SET THIS.real to real
    SET THIS.imaginary to imaginary
  END CONSTRUCTOR

  METHOD add(complexNumber) 
    RETURN CALL add(complexNumber.getReal(), complexNumber.getImaginary())
  END METHOD
  
  METHOD subtract(complexNumber)
    RETURN CALL subtract(complexNumber.getReal(), complexNumber.getImaginary())
  END METHOD
  
  METHOD add(real, imaginary)
    SET THIS.real to THIS.real + real
    SET THIS.imaginary to THIS.imaginary + imaginary
  END METHOD
  
  METHOD subtract(real, imaginary)
    SET THIS.real to THIS.real - real
    SET THIS.imaginary to THIS.imaginary - imaginary
  END METHOD
  
  METHOD getReal()
    RETURN real
  END METHOD

  METHOD getImaginary()
    RETURN imaginary
  END METHOD
END ComplexNumber

CLASS Main
  CREATE new ComplexNumber as one(1.0, 1.0)
  CREATE new ComplexNumber as number(2.5, -1.5)
  CALL one.add(1,1)
  PRINT "one.real = " + CALL one.getReal()
  PRINT "one.imaginary = " + CALL one.getImaginary()
  CALL one.subtract(number)
  PRINT "one.real = " + CALL one.getReal()
  PRINT "one.imaginary = " + CALL one.getImaginary()
  CALL number.subtract(one)
  PRINT "number.real = " + CALL number.getReal()
  PRINT "number.imaginary = " + CALL number.getImaginary()
END Main
````

### Solution File
`CodingExercise35.java`

---

# Coding Exercise 36:  Cylinder Class with Circle Inheritance

## Problem Summary:

1. Write a class named **Circle** that has **1** field named **radius** of type `double`. The class needs to have **1** constructor with 
the parameter **radius** of type `double` and it needs to initialize the field. In case **radius** is **less than 0**, set **radius** to **0**. Write the 
following methods:
   - **getRadius()**: **return** the value of **radius**
   - **getArea()**: **return** the calculated area **(radius * radius * PI)**
   

2. Write a class named **Cylinder** that is a subclass of **Circle**. The class needs **1** field named **height** of type `double`.
The class needs to have **1** constructor with **2** parameters: **radius** and **height** of type `double`. It needs to call **super constructor** and
initialize **height**. In case **height** is **less than 0** set **height** to **0**. Then write the following methods:
   - **getHeight()**: needs to **return** the value of **height**
   - **getVolume()**: needs to **return** the calculated volume.

## Rules & Constraints:
1. Set **radius** to 0 if the parameter passed is **less than 0**.
2. Both **getRadius()** and **getArea()** need to return a `double` data type.
3. **Cylinder** is a **subclass** of **Circle**.
4. Set **height** to 0 if the parameter passed is **less than 0**.
5. Need to call the **superclass** constructor.

## Example:

````java
Circle circle = new Circle(3.75);
System.out.println("circle.radius= " + circle.getRadius());
System.out.println("circle.area= " + circle.getArea());
Cylinder cylinder = new Cylinder(5.55, 7.25);
System.out.println("cylinder.radius= " + cylinder.getRadius());
System.out.println("cylinder.height= " + cylinder.getHeight());
System.out.println("cylinder.area= " + cylinder.getArea());
System.out.println("cylinder.volume= " + cylinder.getVolume());
````

### Expected Output
````text
circle.radius= 3.75
circle.area= 44.178646691106465
cylinder.radius= 5.55
cylinder.height= 7.25
cylinder.area= 96.76890771219959
cylinder.volume= 701.574580913447
````

## Step-by-Step:
1. Create **Circle** Class
    - Set up a field named **radius**
    - Create a constructor with **radius** as a parameter
      - Check if the parameter is less than 0 
        - if yes assign 0 to the field, if no then assign the parameter
    - Create `getRadius()`
      - return the value in the field
    - Create `getArea()`
      - Calculate the area by using the formula: **(radius * radius * PI)**
      - Return the result
      

2. Create a child of **Circle** named **Cylinder**
    - Set up a field named **height**
    - Create a constructor with **radius** and **height** as a parameter
      - Call the parent constructor with `super()`
        - Pass the **radius** parameter into `super()`
      - Check if **height** is less than 0
        - if yes assign 0 to the field, if no then assign the parameter
    - Create `getHeight()`
      - return the value in the **height** field
    - Create `getVolume`
      - Calculate the volume using the formula: **area * height**
      - Return the result

### Pseudocode
````text
CLASS Circle
    PROTECTED radius

    CONSTRUCTOR(DOUBLE radius)
        IF radius < 0
          SET THIS.radius to 0
        ELSE
          SET THIS.radius to radius
    END CONSTRUCTOR

    METHOD getRadius()
        RETURN radius
    END METHOD

    METHOD getArea()
        RETURN radius * radius * MATH.PI()
    END METHOD
END Circle

CLASS Cylinder EXTENDS Circle
    PRIVATE height

    CONSTRUCTOR(DOUBLE radius, DOUBLE height)
        SUPER(radius)
        IF height < 0
            SET THIS.height to 0
        ELSE
            SET THIS.height to height
    END CONSTRUCTOR

    METHOD getHeight()
        RETURN height
    END METHOD

    METHOD getVolume()
        RETURN CALL SUPER.getArea() * height
    END METHOD
END Cylinder
````

---

# Coding Exercise 37:  Cuboid Pool Area Calculation

## Problem Summary:

1. Write a class named **Rectangle** that has **2** field named **width** and **length** of type `double`. The class needs to have **1** 
constructor with the parameters **width** and **length** of type `double` and it needs to initialize the field. In case **width** is **less 
than 0**, set **width** to **0**. If **length** is **less than 0** set **length** to **0**. Write the following methods:
   - **getWidth()**: **return** the value in the **width** field.
   - **getLength()**: **return** the value in the **length** field.
   - **getArea()**: **return** the calculated area

2. Write a class named **Cuboid** that is a subclass of **Rectangle**. The class needs **1** field named **height** of type `double`. The 
class needs to have **1** constructor with **3** parameters: **width**, **length**, and **height** of type `double`. It needs to call **super 
constructor** and initialize the **height** field. In case **height** is **less than 0** set **height** to **0**. Then write the following methods:
   - **getHeight()**: needs to **return** the value of the **height** field.
   - **getVolume()**: needs to **return** the calculated volume.

## Rules & Constraints:
1. Set **width**, **length**, and **height** fields to 0 if the parameters passed is **less than 0**.
2. Both **getWidth()**, **getLength()**, **getArea()**, **getHeight()**, **getVolume()** need to return a `double` data type.
3. **Cuboid** is a **subclass** of **Rectangle**.
4. **Cuboid** needs to call the **superclass** constructor.

## Example:

````java
Rectangle rectangle = new Rectangle(5, 10);
System.out.println("rectangle.width = " + rectangle.getWidth());
System.out.println("rectangle.length = " + rectangle.getLength());
System.out.println("rectangle.area = " + rectangle.getArea());
Cuboid cuboid = new Cuboid(5,10,5);
System.out.println("cuboid.width = " + cuboid.getWidth());
System.out.println("cuboid.length = " + cuboid.getLength());
System.out.println("cuboid.area = " + cuboid.getArea());
System.out.println("cuboid.height = " + cuboid.getHeight());
System.out.println("cuboid.volume = " + cuboid.getVolume());
````

### Expected Output
````text
rectangle.width = 5.0
rectangle.length = 10.0
rectangle.area = 50.0
cuboid.width = 5.0
cuboid.length = 10.0
cuboid.area = 50.0
cuboid.height = 5.0
cuboid.volume = 250.0
````

## Step-by-Step:
1. Create **Rectangle** Class
    - Set up a field named **length**
    - Set up a field named **width**
    - Create a constructor with **length** and **width** as parameters
      - Check if **length** is less than 0 
        - if yes assign 0 to the field, if no then assign the parameter
      - Check if **width** is less than 0
        - if yes assign 0 to the field, if no then assign the parameter
    - Create `getWidth()`
      - return the value in the **width** field
    - Create `getLenth()`
      - return the value in the **length** field
    - Create `getArea()`
      - Calculate the area by using the formula: **(width * height)**
      - Return the result
      

2. Create a child of **Rectangle** named **Cuboid**
    - Set up a field named **height**
    - Create a constructor with **length**, **width**, **height** as parameters
      - Call the parent constructor with `super()`
        - Pass **length** and **width** into `super()`
      - Check if **height** is less than 0
        - if yes assign 0 to the field, if no then assign the parameter
    - Create `getHeight()`
      - return the value in the **height** field
    - Create `getVolume`
      - Calculate the volume using the formula: **area * height**
      - Return the result

### Pseudocode
````text
CLASS Rectangle
    PRIVATE width
    PRIVATE length

    CONSTRUCTOR(DOUBLE width, DOUBLE length)
        IF width < 0
          SET THIS.width to 0
        ELSE
          SET THIS.width to width
        
        IF height < 0
            SET THIS.height to 0
        ELSE
            SET THIS.height to height
    END CONSTRUCTOR

    METHOD getWidth()
        RETURN width
    END METHOD
    
    METHOD getLength()
        RETURN height
    END METHOD

    METHOD getArea()
        RETURN width * length
    END METHOD
END Rectangle

CLASS Cuboid EXTENDS Rectangle
    PRIVATE height

    CONSTRUCTOR(DOUBLE width, DOUBLE length, DOUBLE height)
        SUPER(width, length)
        IF height < 0
            SET THIS.height to 0
        ELSE
            SET THIS.height to height
    END CONSTRUCTOR

    METHOD getHeight()
        RETURN height
    END METHOD

    METHOD getVolume()
        RETURN CALL SUPER.getArea() * height
    END METHOD
END Cuboid
````