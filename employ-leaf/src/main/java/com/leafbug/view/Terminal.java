package com.leafbug.view;

import com.leafbug.model.*;

import java.util.List;
import java.util.Scanner;

public class Terminal {
    private final Scanner scanner = new Scanner(System.in);

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void showEmployees(List<Employee> employees, int limit) {
        int count = Math.min(limit, employees.size());
        System.out.println("\nFirst " + count + " sorted employees:");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + employees.get(i).name());
        }
    }

    public String promptFilename() {
        System.out.print("Please enter the filename to read: ");
        return scanner.nextLine().trim();
    }

    public MenuOption promptMenuOption() {
        System.out.println("\nDo You wish to SORT or SEARCH:");

        MenuOption[] options = MenuOption.values();
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i].getLabel());
        }
        System.out.print("\nSelect an option (1-" + options.length + "): ");

        int choice = readInt();
        return MenuOption.fromNumber(choice);
    }

    // readInt to read user input
    private int readInt() {
        String input = scanner.nextLine().trim();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    private String formatEmployee(Employee employee) {
        return employee.name()
                + " | Manager Type: " + employee.managerType()
                + " | Department: " + employee.department();
    }

    //display the binary tree in a level-order
    public void showBinaryTree(List<List<Employee>> levels, int height, int nodeCount) {
        System.out.println("\nDepartment Store Employee Hierarchy (Level-Order Traversal):");
        for (int i = 0; i < levels.size(); i++) {
            System.out.println("Level " + i + ":");
            for (Employee emp : levels.get(i)) {
                System.out.println("  - " + formatEmployee(emp));
            }
        }
        System.out.println("\nTree Height: " + height);
        System.out.println("Total Node Count: " + nodeCount);
    }


    public String promptSearchName() {
        System.out.print("Enter first name, last name, or full name to search: ");
        return scanner.nextLine().trim();
    }

    public void showSearchResults(List<Employee> employees, String query) {
        if (employees.isEmpty()) {
            System.out.println("Employee not found: " + query);
        } else {
            System.out.println("Found " + employees.size() + " matching employee(s):");
            for (Employee employee : employees) {
                System.out.println(formatEmployee(employee));
            }
        }
    }

    public String promptEmployeeName() {
        while (true) {
            System.out.print("Enter employee full name: ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                return name;
            }
            System.out.println("Name cannot be empty. Please try again.");
        }
    }

    public ManagerType promptManagerType() {
        ManagerType[] types = ManagerType.values();
        while (true) {
            System.out.println("\nSelect Manager Type:");
            for (int i = 0; i < types.length; i++) {
                System.out.println((i + 1) + ". " + types[i].getDisplayName());
            }
            System.out.print("Choice (1-" + types.length + "): ");
            ManagerType selected = ManagerType.fromNumber(readInt());
            if (selected != null) {
                return selected;
            }
            System.out.println("Invalid manager type. Please try again.");
        }
    }

    public Department promptDepartment() {
        Department[] departments = Department.values();
        while (true) {
            System.out.println("\nSelect Department:");
            for (int i = 0; i < departments.length; i++) {
                System.out.println((i + 1) + ". " + departments[i].getDisplayName());
            }
            System.out.print("Choice (1-" + departments.length + "): ");
            Department selected = Department.fromNumber(readInt());
            if (selected != null) {
                return selected;
            }
            System.out.println("Invalid department. Please try again.");
        }
    }

    public String promptEmployeeGender() {
        while (true) {
            System.out.print("Enter employee gender (M/F): ");
            String gender = scanner.nextLine().trim().toUpperCase();
            if (gender.equals("M") || gender.equals("F")) {
                return gender;
            }
            System.out.println("Invalid gender. Please enter 'M' or 'F'.");
        }
    }

    public String promptEmployeeEmail() {
        while (true) {
            System.out.print("Enter employee email: ");
            String email = scanner.nextLine().trim();
            if (!email.isEmpty() && email.contains("@")) {
                return email;
            }
            System.out.println("Invalid email. Please try again.");
        }
    }

    public Float promptEmployeeSalary() {
        while (true) {
            System.out.print("Enter employee salary: ");
            try {
                float salary = Float.parseFloat(scanner.nextLine().trim());
                if (salary >= 0) {
                    return salary;
                }
            } catch (NumberFormatException e) {
                // Ignore and continue
            }
            System.out.println("Invalid salary. Please enter a valid number.");
        }
    }

    public String promptCompany() {
        while (true) {
            System.out.print("Enter employee company: ");
            String company = scanner.nextLine().trim();
            if (!company.isEmpty()) {
                return company;
            }
            System.out.println("Company cannot be empty. Please try again.");
        }
    }

    public String promptPosition() {
        while (true) {
            System.out.print("Enter employee position: ");
            String position = scanner.nextLine().trim();
            if (!position.isEmpty()) {
                return position;
            }
            System.out.println("Position cannot be empty. Please try again.");
        }
    }
    public void showAddedEmployees(List<Employee> addedEmployees) {
        System.out.println("\nNewly added records (" + addedEmployees.size() + "):");
        for (int i = 0; i < addedEmployees.size(); i++) {
            System.out.println((i + 1) + ". " + formatEmployee(addedEmployees.get(i)));
        }
    }
}
