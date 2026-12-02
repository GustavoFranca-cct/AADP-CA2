package com.leafbug.view;

import com.leafbug.model.Employee;
import com.leafbug.model.MenuOption;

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
    //display the binary tree in a level-order
    public void showBinaryTree(List<List<Employee>> levels, int height, int nodeCount) {
        System.out.println("\nDepartment Store Employee Hierarchy (Level-Order Traversal):");
        for (int i = 0; i < levels.size(); i++) {
            System.out.println("Level " + i + ":");
            for (Employee emp : levels.get(i)) {
                System.out.println("  - " + emp);
            }
        }
        System.out.println("\nTree Height: " + height);
        System.out.println("Total Node Count: " + nodeCount);
    }
}
