/*
*Name:Zalik Barasa Juma
*Reg No: J77-10594-2024
*Description: Program to manage university employees
*/
import java.util.Scanner;

class Employee {
    String name;
    double salary;
    
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Salary: $" + salary);
    }
}

class Lecturer extends Employee {
    String department;
    
    public Lecturer(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }
    
    @Override
    public void displayInfo() {
        System.out.println("\n--- Lecturer Details ---");
        super.displayInfo();
        System.out.println("Department: " + department);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // 1. Get user input
        System.out.print("Enter name: ");
        String name = input.nextLine();
        
        System.out.print("Enter salary: ");
        double salary = input.nextDouble();
        input.nextLine(); // Clear buffer
        
        System.out.print("Enter department: ");
        String dept = input.nextLine();
        
        // 2. Create Lecturer object
        Lecturer lecturer = new Lecturer(name, salary, dept);
        
        // 3. Display using overridden method
        lecturer.displayInfo();
        
        input.close();
    }

}
