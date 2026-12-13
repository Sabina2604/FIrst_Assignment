# Assignment 1: Object-Oriented Student Management System
## A. Project Overview
The purpose of this project is to create a simple Student Management System using Java and Object-Oriented Programming (OOP).
The program stores student information, manages GPA and credits, and calculates academic statistics.
The project demonstrates Java fundamentals, classes, objects, constructors, encapsulation, arrays, loops, conditional statements, and composition.

## B. Class Descriptions
### Student Class
The Student class represents an individual student.
Private fields:
- name - student name
- id - student identification number
- major - academic program
- gpa - Grade Point Average
- credits - total earned credits
The constructor initializes the student's name, ID, and major. GPA and credits are initially set to zero.
Methods:
- Getters and setters - access and modify private fields.
- addCredits() - increases the number of credits.
- updateGPA() - updates the student's GPA.
- isHonors() - checks whether GPA is at least 3.5.
- toString() - returns student information.
Encapsulation is implemented using private fields and public methods.

### Course Class
The Course class represents an academic course.
Private fields:
- courseName - name of the course
- instructor - instructor's name
- students - array of Student objects
Methods:
- addStudent() - adds a student to the array.
- courseAverageGPA() - calculates the average GPA.
- highestCreditStudent() - finds the student with the highest number of credits.
- toString() - returns course information.
The Course class demonstrates composition by containing an array of Student objects.

### Main Class
The Main class demonstrates the functionality of the program.
Five student objects are created with different GPAs and credits. The students are stored in an array and added to the OOP course.
Additional static methods:
- getTopStudent() - finds the student with the highest GPA.
- countHonors() - counts honors students.
- totalCredits() - calculates the total earned credits.

## C. Instructions to Compile and Run
Requirements:
- Java Development Kit (JDK)
- IntelliJ IDEA

Open the project terminal and execute:
```bash
cd src
javac Student.java Course.java Main.java
java Main
```
Alternatively, open Main.java in IntelliJ IDEA and click the Run button.
## D. Screenshots and Results
![Program Output](Docs/Screenshots/Output.png)

### Program Results 
| Parameter | Result |
|---|---|
| Total students | 5 |  
| Average GPA | 3.62 |
| Highest credit student | Asem |
| Maximum credits | 25 |
| Top student | Sabina |
| Highest GPA | 3.9 |
| Honors students | 3 |
| Total credits | 75 |
The program successfully calculated all academic statistics and finished with exit code 0.
Input validation is used to prevent invalid GPA values, negative credits, and invalid array indexes.

## E. Reflection
During this project, I learned how to create classes, objects, constructors, getters, and setters in Java. I also improved my understanding of arrays, loops, conditional statements, and static methods. One of the challenges was working with arrays of objects and understanding where methods should be declared.
Encapsulation helped me protect student data and control how values are changed. Composition helped me connect the Student and Course classes. This project also helped me understand how to use Git, create commits, and organize a Java project.

