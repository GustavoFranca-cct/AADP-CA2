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
}
