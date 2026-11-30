package com.leafbug;

import com.leafbug.controller.EmployeeController;
import com.leafbug.model.FileHandler;
import com.leafbug.view.Terminal;

public class Main {
    public static void main(String[] args) {
        FileHandler fileHandler = new FileHandler();
        Terminal view = new Terminal();
        EmployeeController controller = new EmployeeController(fileHandler, view);
        controller.start();
    }
}
