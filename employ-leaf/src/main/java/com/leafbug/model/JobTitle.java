package com.leafbug.model;

public enum JobTitle {

    STORE_DIRECTOR("Store Director"),
    GENERAL_MANAGER("General Manager"),
    ASSISTANT_STORE_MANAGER("Assistant Store Manager"),
    DEPARTMENT_MANAGER("Department Manager"),
    FLOOR_SUPERVISOR("Floor Supervisor"),
    CASHIER("Cashier"),
    HEAD_CASHIER("Head Cashier"),
    CUSTOMER_SERVICE_REPRESENTATIVE("Customer Service Representative"),
    VISUAL_MERCHANDISER("Visual Merchandiser"),
    LOSS_PREVENTION_OFFICER("Loss Prevention Officer"),
    LOSS_PREVENTION_MANAGER("Loss Prevention Manager"),
    HR_COORDINATOR("HR Coordinator"),
    PAYROLL_SPECIALIST("Payroll Specialist"),
    STORE_ACCOUNTANT("Store Accountant"),
    MARKETING_COORDINATOR("Marketing Coordinator");
    private final String displayName;

    JobTitle(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static JobTitle fromNumber(int choice) {
        JobTitle[] titles = values();
        if (choice < 1 || choice > titles.length) {
            return null;
        }
        return titles[choice - 1];
    }
}