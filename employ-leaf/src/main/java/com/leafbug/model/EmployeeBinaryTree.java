package com.leafbug.model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class EmployeeBinaryTree {
    private EmployeeNode root;
    private int nodeCount;

    // Level-order insertion: fills left child first, then right  (breadth-first)
    public void insertLevelOrder(Employee employee) {
        EmployeeNode newNode = new EmployeeNode(employee);
        if (root == null) {
            root = newNode;
            nodeCount++;
            return;
        }

        Queue<EmployeeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            EmployeeNode current = queue.poll();
            if (current.left == null) {
                current.left = newNode;
                nodeCount++;
                return;
            } else {
                queue.add(current.left);
            }

            if (current.right == null) {
                current.right = newNode;
                nodeCount++;
                return;
            } else {
                queue.add(current.right);
            }
        }
    }

    public List<List<Employee>> getLevelOrderByLevels() {
        List<List<Employee>> levels = new ArrayList<>();
        if (root == null) {
            return levels;
        }

        Queue<EmployeeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Employee> level = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                EmployeeNode current = queue.poll();
                level.add(current.employee);
                if (current.left != null) {
                    queue.add(current.left);
                }
                if (current.right != null) {
                    queue.add(current.right);
                }
            }
            levels.add(level);
        }
        return levels;
    }

    public int getHeight() {
        return calculateHeight(root);
    }

    private int calculateHeight(EmployeeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(calculateHeight(node.left), calculateHeight(node.right));
    }

    public int getNodeCount() {
        return nodeCount;
    }
}
