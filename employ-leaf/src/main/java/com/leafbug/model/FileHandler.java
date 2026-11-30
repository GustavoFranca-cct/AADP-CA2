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
            String line ;
            //skip header row

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length >= 10) {
                    String name = (parts[0].trim() + " " + parts[1].trim()).trim();
                    String gender = parts[3].trim();
                    String email = parts[4].trim();
                    Float salary = Float.parseFloat(parts[5].trim());
                    String department = parts[6].trim();
                    String Position = parts[7].trim();
                    String managerType = parts[8].trim();
                    String company = parts[9].trim();
                    employees.add(new Employee(name, gender, email, salary, department, Position, managerType, company));
                }
            }
        }
        return employees;
    }
}
