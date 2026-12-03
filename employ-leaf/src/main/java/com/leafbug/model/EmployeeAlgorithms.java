package com.leafbug.model;

import java.util.ArrayList;
import java.util.List;

public class EmployeeAlgorithms {

    //  Merge Sort alphabetical by employee name
    public static List<Employee> mergeSort(List<Employee> list) {
        if (list.size() <= 1) {
            return new ArrayList<>(list);
        }

        int mid = list.size() / 2;
        List<Employee> left = mergeSort(list.subList(0, mid));
        List<Employee> right = mergeSort(list.subList(mid, list.size()));

        return merge(left, right);
    }

    private static List<Employee> merge(List<Employee> left, List<Employee> right) {
        List<Employee> result = new ArrayList<>(left.size() + right.size());
        int i = 0;
        int j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).name().compareToIgnoreCase(right.get(j).name()) <= 0) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }

        while (i < left.size()) {
            result.add(left.get(i++));
        }
        while (j < right.size()) {
            result.add(right.get(j++));
        }
        return result;
    }

    // Recursive Binary Search on a sorted list
    public static Employee binarySearch(List<Employee> sortedList, String targetName) {
        return binarySearchHelper(sortedList, targetName.trim(), 0, sortedList.size() - 1);
    }

    public static List<Employee> searchByName(List<Employee> sortedList, String query) {
        String target = query.trim();
        if (target.isEmpty()) {
            return new ArrayList<>();
        }

        if (target.contains(" ")) {
            Employee exactMatch = binarySearch(sortedList, target);
            return exactMatch == null ? new ArrayList<>() : List.of(exactMatch);
        }

        List<Employee> matches = new ArrayList<>();
        for (Employee employee : sortedList) {
            for (String namePart : employee.name().trim().split("\\s+")) {
                if (namePart.equalsIgnoreCase(target)) {
                    matches.add(employee);
                    break;
                }
            }
        }
        return matches;
    }

    private static Employee binarySearchHelper(List<Employee> list, String target, int low, int high) {
        if (low > high) {
            return null;
        }

        int mid = low + (high - low) / 2;
        int cmp = list.get(mid).name().compareToIgnoreCase(target);

        if (cmp == 0) {
            return list.get(mid);
        } else if (cmp < 0) {
            return binarySearchHelper(list, target, mid + 1, high);
        } else {
            return binarySearchHelper(list, target, low, mid - 1);
        }
    }
}
