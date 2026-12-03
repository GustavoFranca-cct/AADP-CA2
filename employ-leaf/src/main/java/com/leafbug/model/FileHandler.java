package com.leafbug.model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    public List<Employee> readEmployees(String filename) throws IOException {
        File file = new File(filename);
        if (!file.exists()) {
            file = new File("..", filename);
        }

        List<Employee> employees = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line = reader.readLine();
            //skip header row
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length >= 9) {
                    String name = (parts[0].trim() + " " + parts[1].trim()).trim();
                    String gender = parts[2].trim();
                    String email = parts[3].trim();
                    Float salary = Float.parseFloat(parts[4].trim());
                    String department = parts[5].trim();
                    String position = parts[6].trim();
                    String managerType = parts[7].trim();
                    String company = parts[8].trim();
                    employees.add(new Employee(name, gender, email, salary, department, position, managerType, company));
                }
            }
        }
        return employees;
    }
}
