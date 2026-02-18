package com.crud.crud.main;

import java.util.Scanner;
import com.crud.crud.dao.StudentDAO;
import com.crud.crud.model.Student;

public class MainApp {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {

            System.out.println("\n1.Insert");
            System.out.println("2.Update");
            System.out.println("3.Delete");
            System.out.println("4.Show");
            System.out.println("5.Exit");
            System.out.println("======");            
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    dao.insert(new Student(name));
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();
                    dao.update(new Student(id, newName));
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int delId = sc.nextInt();
                    dao.delete(delId);
                    break;

                case 4:
                    dao.getAll();
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}
