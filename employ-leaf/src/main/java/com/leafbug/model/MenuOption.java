package com.leafbug.model;

public enum MenuOption {
    SORT("Sort"),
    SEARCH("Search"),
    ADD_RECORDS("Add Records"),
    CREATE_BINARY_TREE("Create a binary tree"),
    SHOW_EMPLOYEES("Show Employees"),
    EXIT("Exit");

    private final String label;

    MenuOption(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static MenuOption fromNumber(int choice) {
        MenuOption[] options = values();
        if (choice < 1 || choice > options.length) {
            return null;
        }
        return options[choice - 1];
    }
}
