/* 4. Serialization - Save and Retrieve an Object
📌 Problem Statement:
Design a Java program that allows a user to store a list of employees in a file using Object Serialization and later retrieve the data from the file.
Requirements:
Create an Employee class with fields: id, name, department, salary.
Serialize the list of employees into a file (ObjectOutputStream).
Deserialize and display the employees from the file (ObjectInputStream).
Handle ClassNotFoundException and IOException. */

import java.io.*;
import java.util.*;
class Employee implements Serializable {
    int id;
    String name;
    String department;
    double salary;
    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
    public String toString() {
        return id + " | " + name + " | " + department + " | " + salary;
    }
}
public class EmployeeSerialization {
    public static void main(String[] args) {
        String fileName = "employees.dat";
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee(101, "Aman", "HR", 25000));
        employeeList.add(new Employee(102, "Kamal", "IT", 35000));
        employeeList.add(new Employee(103, "Riya", "Finance", 30000));

        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName));
            oos.writeObject(employeeList);
            oos.close();
            System.out.println("Employees serialized successfully!\n");
        } 
        catch (IOException e) {
            System.out.println("Serialization Error: " + e.getMessage());
        }
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName));
            List<Employee> list = (List<Employee>) ois.readObject();
            ois.close();

            System.out.println("Deserialized Employees:");
            for (Employee emp : list) {
                System.out.println(emp);
            }
        } 
        catch (IOException | ClassNotFoundException e) {
            System.out.println("Deserialization Error: " + e.getMessage());
        }
    }
}
