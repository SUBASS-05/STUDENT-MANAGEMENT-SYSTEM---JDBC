package org.example;
import java.util.*;
import java.sql.*;
public class Main{
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();
        NotificationService notificationService = new EmailService();
        StudentService service = new StudentService(dao,notificationService);

        while(true) {
            System.out.println("----------- student management system----------");
            System.out.println("1. Add students");
            System.out.println("2. View Students");
            System.out.println("3. Search student by id");
            System.out.println("4. Update student department");
            System.out.println("5. delete student by id");

            System.out.println("enter the choice:");
            int choice = sc.nextInt();

            switch (choice){

                case 1:

                    System.out.println("Adding students details:");
                    System.out.println();

                    System.out.println("enter the student name:");
                    String name = sc.next();

                    System.out.println("enter the student id:");
                    int id = sc.nextInt();

                    System.out.println("enter the dep:");
                    String dep = sc.next();

                    StudentModel student = new StudentModel(id,name,dep);
                    service.addStudent(student);

                    break;

                case 2:

                    System.out.println("----listing all the students----");
                    service.getAllStudent();
                    break;

                case 3:

                    System.out.println("---- search student by id:");
                    System.out.println();

                    System.out.println("enter the id of the student to search:");
                    id = sc.nextInt();
                    
                    service.getById(id);
                    break;

                case 4:

                    System.out.println("----Updating the departments----");
                    System.out.println();
                    System.out.println("enter the id to change the department:");
                    id = sc.nextInt();
                    System.out.println("enter the new department:");
                    dep = sc.next();
                    service.updateDepById(dep,id);
                    break;

                case 5:

                    System.out.println("---- deleting the student");
                    System.out.println();
                    System.out.println("enter the student id to delete:");
                    id = sc.nextInt();
                    service.deleteStudentById(id);
                    break;

                case 6:

                    System.out.println("thank you");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid choice");
            }

        }


    }
}