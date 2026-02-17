package com.example;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Employee CRUD Menu =====");
            System.out.println("1. Insert Employee");
            System.out.println("2. Update Employee Department");
            System.out.println("3. Delete Employee");
            System.out.println("4. Fetch All Employees");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // 🔥 consume leftover newline

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    dao.insertEmployee(name, dept, email);
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Department: ");
                    String newDept = sc.nextLine();

                    dao.updateEmployee(id, newDept);
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();

                    dao.deleteEmployee(deleteId);
                    break;

                case 4:
                    dao.fetchAllEmployees();
                    break;

                case 5:
                    System.out.println("Exiting application...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
