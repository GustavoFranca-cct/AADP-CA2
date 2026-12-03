package com.leafbug.model;

public enum ManagerType {

    STORE_DIRECTOR("Store Director"),
    GENERAL_MANAGER("General Manager"),
    ASSISTANT_STORE_MANAGER("Assistant Store Manager"),
    DEPARTMENT_MANAGER("Department Manager"),
    FLOOR_SUPERVISOR("Floor Supervisor"),
    TEAM_LEAD("Team Lead"),
    HEAD_CASHIER("Head Cashier"),
    LOSS_PREVENTION_MANAGER("Loss Prevention Manager"),
    OPERATIONS_MANAGER("Operations Manager"),
    HR_MANAGER("HR Manager");

    private final String displayName;

    ManagerType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static ManagerType fromNumber(int choice) {
        ManagerType[] types = values();
        if (choice < 1 || choice > types.length) {
            return null;
        }
        return types[choice - 1];
    }
}
