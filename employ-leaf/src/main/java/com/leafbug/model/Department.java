package com.leafbug.model;

public enum Department {

    COSMETICS("Cosmetics & Fragrance"),
    ELECTRONICS("Electronics"),
    HOME_GOODS("Home Goods & Furniture"),
    TOYS_AND_GAMES("Toys & Games"),
    CUSTOMER_SERVICE("Customer Service"),
    VISUAL_MERCHANDISING("Visual Merchandising"),
    INVENTORY_AND_WAREHOUSE("Inventory & Warehouse"),
    STORE_OPERATIONS("Store Operations"),
    HUMAN_RESOURCES("Human Resources"),
    FINANCE_AND_ACCOUNTING("Finance & Accounting"),
    MARKETING("Marketing");

    private final String displayName;

    Department(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static Department fromNumber(int choice) {
        Department[] departments = values();
        if (choice < 1 || choice > departments.length) {
            return null;
        }
        return departments[choice - 1];
    }
}