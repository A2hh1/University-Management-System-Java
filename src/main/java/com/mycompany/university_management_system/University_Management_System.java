package com.mycompany.university_management_system;


import java.util.ArrayList;
import java.util.Scanner;

/*
  Abstract parent class representing a Person in the university.
  Demonstrates encapsulation (private fields + getters), and abstraction (abstract method).
*/
abstract class Person {
    private String name;
    private int id;

    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    // Abstract method: implemented differently by each subclass (polymorphism).
    public abstract void displayDetails();
}

/*
  Student class extends Person.
  Adds course and grade attributes plus pass/fail logic.
*/
class Student extends Person {
    private String course;
    private double grade;

    public Student(String name, int id, String course, double grade) {
        super(name, id);
        this.course = course;
        this.grade = grade;
    }

    
    // Returns true if the student passes (grade >= 60).
    public boolean isPass() {
        return grade >= 60.0;
    }

    @Override
    public void displayDetails() {
        System.out.println("Type: Student");
        System.out.println("Name: " + getName());
        System.out.println("ID: " + getId());
        System.out.println("Course: " + course);
        System.out.println("Grade: " + grade);
        System.out.println("Status: " + (isPass() ? "Pass" : "Fail"));
    }
}

/*
  Abstract Employee class extends Person.
  Adds abstraction for salary calculation.
*/
abstract class Employee extends Person {

    public Employee(String name, int id) {
        super(name, id);
    }

    // Abstract method: implemented differently by full-time and part-time employees.
    public abstract double calculateSalary();
}


// Full-time employee with monthly salary.
class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }

    @Override
    public void displayDetails() {
        System.out.println("Type: Full-time Employee");
        System.out.println("Name: " + getName());
        System.out.println("ID: " + getId());
        System.out.println("Monthly Salary: " + calculateSalary());
    }
}


// Part-time employee with hourly rate and number of hours worked.
class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(String name, int id, double hourlyRate, int hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public void displayDetails() {
        System.out.println("Type: Part-time Employee");
        System.out.println("Name: " + getName());
        System.out.println("ID: " + getId());
        System.out.println("Hourly Rate: " + hourlyRate);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Calculated Salary: " + calculateSalary());
    }
}

/*
  Main class: University_Management_System.
  Demonstrates:
  - Inheritance hierarchy
  - Polymorphism via displayDetails()
  - Encapsulation and abstraction
  - Input validation and error handling
*/
public class University_Management_System {

    private static Scanner scanner = new Scanner(System.in);

    // Single list storing Students and Employees together -> polymorphism with Person.
    private static ArrayList<Person> records = new ArrayList<>();

    // Sample courses (requirement: at least four courses).
    private static ArrayList<String> courses = new ArrayList<>();

    public static void main(String[] args) {
        initializeSampleCourses();
        System.out.println("=== University Management System ===");

        int choice;
        do {
            printMenu();
            choice = readIntInRange("Enter your choice: ", 1, 5);

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addFullTimeEmployee();
                    break;
                case 3:
                    addPartTimeEmployee();
                    break;
                case 4:
                    displayAllRecords();
                    break;
                case 5:
                    System.out.println("Exiting the system. Goodbye!");
                    break;
                default:
                    // This will not normally happen because of readIntInRange, but kept for completeness.
                    System.out.println("Invalid option. Please try again.");
            }

            System.out.println();
        } while (choice != 5);
    }

    
    // Initializes at least four sample courses into the system.
    private static void initializeSampleCourses() {
        courses.add("CS101 - Introduction to Programming");
        courses.add("CS201 - Data Structures");
        courses.add("CS301 - Operating Systems");
        courses.add("CS411 - Artificial Intelligence");
    }

    
    // Prints the main menu options.
    private static void printMenu() {
        System.out.println("--------------- MENU ---------------");
        System.out.println("1. Add Student");
        System.out.println("2. Add Full-time Employee");
        System.out.println("3. Add Part-time Employee");
        System.out.println("4. Display All Records");
        System.out.println("5. Exit");
        System.out.println("------------------------------------");
    }

    
    // Adds a new student after taking and validating user input.
    private static void addStudent() {
        System.out.println("--- Add Student ---");
        String name = readNonEmptyString("Enter student name: ");
        int id = readUniqueId("Enter student ID (integer): ");

        // Choose course from sample list.
        System.out.println("Available Courses:");
        for (int i = 0; i < courses.size(); i++) {
            System.out.println((i + 1) + ". " + courses.get(i));
        }
        int courseChoice = readIntInRange("Choose a course by number: ", 1, courses.size());
        String selectedCourse = courses.get(courseChoice - 1);

        double grade = readDoubleInRange("Enter grade (0 - 100): ", 0.0, 100.0);

        Student student = new Student(name, id, selectedCourse, grade);
        records.add(student);
        System.out.println("Student added successfully.");
    }

    
    // Adds a new full-time employee after taking and validating user input.
    private static void addFullTimeEmployee() {
        System.out.println("--- Add Full-time Employee ---");
        String name = readNonEmptyString("Enter employee name: ");
        int id = readUniqueId("Enter employee ID (integer): ");

        double salary = readNonNegativeDouble("Enter monthly salary (>= 0): ");

        FullTimeEmployee employee = new FullTimeEmployee(name, id, salary);
        records.add(employee);
        System.out.println("Full-time employee added successfully.");
    }

    
    // Adds a new part-time employee after taking and validating user input.
    private static void addPartTimeEmployee() {
        System.out.println("--- Add Part-time Employee ---");
        String name = readNonEmptyString("Enter employee name: ");
        int id = readUniqueId("Enter employee ID (integer): ");

        double hourlyRate = readNonNegativeDouble("Enter hourly rate (>= 0): ");
        int hoursWorked = readNonNegativeInt("Enter hours worked (>= 0): ");

        PartTimeEmployee employee = new PartTimeEmployee(name, id, hourlyRate, hoursWorked);
        records.add(employee);
        System.out.println("Part-time employee added successfully.");
    }

    /*
      Displays all records (students and employees) in a unified format.
      Uses polymorphism: each object calls its own version of displayDetails().
    */
    private static void displayAllRecords() {
        System.out.println("--- All Records ---");
        if (records.isEmpty()) {
            System.out.println("No records to display.");
            return;
        }

        for (Person p : records) {
            System.out.println("--------------------------------");
            p.displayDetails(); // Polymorphism in action.
        }
        System.out.println("--------------------------------");
        System.out.println("Total records: " + records.size());
    }

    
    // ===================== Input Helper Methods & Validation =====================
    // Reads an integer from the user, enforcing a specific range.
    private static int readIntInRange(String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                value = Integer.parseInt(line);
                if (value < min || value > max) {
                    System.out.println("Input must be between " + min + " and " + max + ".");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer. Please try again.");
            }
        }
    }

    
    // Reads a non-empty string from the user.
    private static String readNonEmptyString(String prompt) {
        String value;
        while (true) {
            System.out.print(prompt);
            value = scanner.nextLine().trim();
            if (value.isEmpty()) {
                System.out.println("Input cannot be empty. Please try again.");
            } else {
                return value;
            }
        }
    }

    /*
      Reads a double within a specific range.
      Used for validating grades (0 - 100).
    */
    private static double readDoubleInRange(String prompt, double min, double max) {
        double value;
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                value = Double.parseDouble(line);
                if (value < min || value > max) {
                    System.out.println("Input must be between " + min + " and " + max + ".");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    /*
      Reads a non-negative double (>= 0).
      Used for salaries and hourly rates.
    */
    private static double readNonNegativeDouble(String prompt) {
        double value;
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                value = Double.parseDouble(line);
                if (value < 0) {
                    System.out.println("Value cannot be negative. Please try again.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    /*
      Reads a non-negative integer (>= 0).
      Used for hours worked and similar values.
    */
    private static int readNonNegativeInt(String prompt) {
        int value;
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                value = Integer.parseInt(line);
                if (value < 0) {
                    System.out.println("Value cannot be negative. Please try again.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer. Please try again.");
            }
        }
    }

    
    // Reads an ID that must be unique (no duplicates in the records list). 
    private static int readUniqueId(String prompt) {
        int id;
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                id = Integer.parseInt(line);
                if (id < 0) {
                    System.out.println("ID cannot be negative. Please try again.");
                    continue;
                }
                if (isIdTaken(id)) {
                    System.out.println("This ID is already used. Please enter a different ID.");
                } else {
                    return id;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer. Please try again.");
            }
        }
    }

    
    // Checks if the given ID is already used by any Person in the records list. 
    private static boolean isIdTaken(int id) {
        for (Person p : records) {
            if (p.getId() == id) {
                return true;
            }
        }
        return false;
    }
}
