package com.leafbug.controller;

import com.leafbug.model.*;
import com.leafbug.view.Terminal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeController {

    private static final int DISPLAY_LIMIT = 20;
    private static final int MIN_TREE_RECORDS = 20;

    private final FileHandler fileHandler;
    private final Terminal view;
    private List<Employee> employees = new ArrayList<>();
    private boolean isSorted = false;
    private final List<Employee> addedEmployees = new ArrayList<>();



    public EmployeeController(FileHandler fileHandler, Terminal view) {
        this.fileHandler = fileHandler;
        this.view = view;
    }

    public void start() {
        loadFile();
        runMenuLoop();
    }

    private void loadFile() {
        while (true) {
            String filename = view.promptFilename();
            try {
                employees = fileHandler.readEmployees(filename);
                view.showMessage("File read success (" + employees.size() + " records loaded)");
                return;
            } catch (IOException e) {
                view.showMessage("cannot read file: " + filename + ". Try again.");
            }
        }
    }


    private void runMenuLoop() {
        while (true) {
            MenuOption option = view.promptMenuOption();
            if (option == null) {
                view.showMessage("Invalid option. Please try again.");
                continue;
            }

            view.showMessage("\n" + option.getLabel() + " selected");

            switch (option) {
                case SORT -> handleSort();
                case SEARCH -> handleSearch();
                case ADD_RECORDS -> handleAddRecord();
                case CREATE_BINARY_TREE -> handleCreateBinaryTree();
                case SHOW_EMPLOYEES -> handleShowEmployees();
                case EXIT -> {
                    view.showMessage("Goodbye.");
                    return;
                }
            }
        }
    }

    public void handleShowEmployees() {
        if (employees.isEmpty()) {
            view.showMessage("No employees to display.");
            return;
        }

        // Stringbuild to easily append data of different data types like strings, integers, characters,
        //  and booleans by making it easy for dynamic string manipulation
        StringBuilder details = new StringBuilder();
        for (Employee employee : employees) {
            details.append(employee).append("\n");
        }
        view.showEmployees(employees, employees.size());
    }
    private void handleSort() {
        // Measure the time taken to sort the employees
        long start = System.nanoTime();
        employees = EmployeeAlgorithms.mergeSort(employees);
        isSorted = true;
        view.showEmployees(employees, DISPLAY_LIMIT);

        // Calculate elapsed time in milliseconds
        double elapsedMs = (System.nanoTime() - start) / 1_000_000.0;
        view.showMessage(String.format("Sorting completed in %.2f milliseconds.", elapsedMs));
    }

    private void handleCreateBinaryTree() {
        if (employees.size() < MIN_TREE_RECORDS) {
            view.showMessage("At least " + MIN_TREE_RECORDS + " employee records are required to build the tree.");
            return;
        }
        EmployeeBinaryTree tree = new EmployeeBinaryTree();
        for (Employee employee : employees) {
            tree.insertLevelOrder(employee);
        }
        view.showBinaryTree(tree.getLevelOrderByLevels(), tree.getHeight(), tree.getNodeCount());
    }

    private void handleSearch() {
        if (!isSorted) {
            employees = EmployeeAlgorithms.mergeSort(employees);
            isSorted = true;
        }
        String query = view.promptSearchName();
        List<Employee> matches = EmployeeAlgorithms.searchByName(employees, query);
        view.showSearchResults(matches, query);
    }

    private void handleAddRecord() {
        String name = view.promptEmployeeName();
        String gender = view.promptEmployeeGender();
        String email = view.promptEmployeeEmail();
        Float salary = view.promptEmployeeSalary();
        String company = view.promptCompany();
        String position = view.promptPosition();
        ManagerType managerType = view.promptManagerType();
        Department department = view.promptDepartment();


        Employee newEmployee = new Employee(name, gender, email, salary, department.getDisplayName(), position, managerType.getDisplayName(), company);
        employees.add(newEmployee);
        addedEmployees.add(newEmployee);
        isSorted = false;

        view.showMessage("Record added successfully.");
        view.showAddedEmployees(addedEmployees);
    }

}
