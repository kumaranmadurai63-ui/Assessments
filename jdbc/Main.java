package jdbc;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentInsert studentinsert = new StudentInsert();
        Employee_Insert employeeinsert = new Employee_Insert(sc);
        Product_Insert productinsert = new Product_Insert(sc);

        int choice = 0;

        do {

            System.out.println("\n--- Task 7 Portal ---");
            System.out.println("1. Create college_db");
            System.out.println("2. Create student table");
            System.out.println("3. Insert 3 students");
            System.out.println("4. Create company_db");
            System.out.println("5. Create employee table");
            System.out.println("6. Insert 3 employees");
            System.out.println("7. Create shopping_db");
            System.out.println("8. Create product table");
            System.out.println("9. Insert product");
            System.out.println("0. Exit");

            System.out.print("Enter your option: ");

            choice = sc.nextInt();

            switch (choice) {

            case 1:
                studentinsert.createdatabase();
                break;

            case 2:
                studentinsert.createtable();
                break;

            case 3:
                studentinsert.insertstudent();
                break;

            case 4:
                employeeinsert.createdatabase();
                break;

            case 5:
                employeeinsert.createtable();
                break;

            case 6:
                employeeinsert.insertemployee();
                break;

            case 7:
                productinsert.createdatabase();
                break;

            case 8:
                productinsert.createtable();
                break;

            case 9:
                productinsert.insertproduct();
                break;

            case 0:
                System.out.println("Exit...");
                break;

            default:
                System.out.println("Incorrect option");
            }

        } while (choice != 0);

        studentinsert.closeConnection();
        employeeinsert.closeConnection();
        productinsert.closeConnection();

        sc.close();
    }
}
