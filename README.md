Project Overview
This project demonstrates the main Object-Oriented Programming (OOP) concepts in Java through a simple employee payroll management system.

The system includes two types of employees:
- Full-time employees, who receive a fixed monthly salary.
- Part-time employees, whose pay is calculated using hours worked and an hourly rate.
OOP Concepts Demonstrated
1. Inheritance
FullTimeEmployee and PartTimeEmployee extend the parent class Employee. They reuse common employee details and provide their own implementations of employee-specific methods.
2. Encapsulation
The Employee class stores employee information in private fields. Public getter and setter methods control access to these fields.
3. Polymorphism
The BusinessApp class stores different employee objects in an Employee array. When methods such as calculatePay() and getRole() are called, Java executes the implementation belonging to each object's actual class.
4. Interface
The Payable interface declares the calculatePay() method. The Employee class implements this interface, and its child classes provide the payment calculation.
Project Structure
src/
└── main/
    └── java/
        └── in/
            └── hardiktripathi/
                ├── BusinessApp.java
                ├── Employee.java
                ├── FullTimeEmployee.java
                ├── PartTimeEmployee.java
                └── Payable.java
Keep the package declaration at the top of each Java file as package in.hardiktripathi;. Each public class or interface name must match its filename exactly, including capital letters.
How to Run
1. Open the project in IntelliJ IDEA.
2. Make sure a JDK is configured under File → Project Structure → Project.
3. Open BusinessApp.java.
4. Click the green Run icon beside the main() method.
If your project uses Maven, reload the Maven project before running.
Sample Output
The output should be similar to:
=== Business Employee Payroll ===
ID: 101
Name: Aarav Sharma
Role: Full-Time Employee
Monthly Pay: Rs. 45000.00
------------------------------
ID: 102
Name: Riya Verma
Role: Part-Time Employee
Monthly Pay: Rs. 20000.00
------------------------------
Payment through Payable interface: Rs. 20000.00
The exact output depends on the employee details and salary values in BusinessApp.java.
Technologies Used
- Java
- Object-Oriented Programming
- IntelliJ IDEA
- Git and GitHub
Task Outcome
The project demonstrates inheritance, encapsulation, polymorphism, and interfaces in a practical employee payroll example.
