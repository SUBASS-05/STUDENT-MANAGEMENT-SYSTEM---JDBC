
package org.example;

import java.sql.SQLException;
import java.util.List;

public class StudentService {
    private final StudentDAO dao;
    private final NotificationService notificationService;
    public StudentService(StudentDAO dao,NotificationService notificationService){
        this.dao = dao;
        this.notificationService = notificationService;
    }

    public void addStudent(StudentModel student) {

        if(student == null){
            System.out.println("student cannot be null");
        }

        if (student.getId() <= 0) {
            System.out.println("Invalid student ID");
            return;
        }

        if (student.getName() == null || student.getName().trim().isEmpty()) {
            System.out.println("Student name cannot be empty");
            return;
        }

        if (student.getDep() == null || student.getDep().trim().isEmpty()) {
            System.out.println("Department cannot be empty");
            return;
        }

        try {
            boolean add = dao.addStudent(student);
            if (add) {
                System.out.println("added successfully");
                notificationService.notifystudent(student);
            } else {
                System.out.println("not added");
            }
        }
        catch(SQLException e){
            System.out.println("DATABASE ERROR:"+e.getMessage());
        }
    }

    public void getAllStudent() {

        try {
            List<StudentModel> students = dao.getAllStudent();

            if (students.isEmpty()) {
                System.out.println("no students found");
                return;
            }

            for (StudentModel s : students) {
                System.out.println(s.getId() + "|" + s.getName() + "|" + s.getDep());
            }
        }
        catch(SQLException e){
            System.out.println("DATABASE ERROR:"+e.getMessage());
        }
    }

    public void getById(int id) {

        if (id <= 0) {
            System.out.println("Invalid student ID");
            return;
        }

        try {
            StudentModel student = dao.getById(id);

            if (student == null) {
                System.out.println("not found");
                return;
            }
            System.out.println(student.getId() + " | " + student.getName() + " | " + student.getDep());
        }
        catch(SQLException e){
            System.out.println("DATABASE ERROR:"+e.getMessage());
        }
    }

    public void updateDepById(String dep, int id) {

        if (id <= 0) {
            System.out.println("Invalid student ID");
            return;
        }

        if (dep == null || dep.trim().isEmpty()) {
            System.out.println("Department cannot be empty");
            return;
        }

        try {
            boolean update = dao.updateDepById(dep, id);
            if (update) {
                System.out.println("updated succesfully");
            } else {
                System.out.println("not updated");
            }
        }
        catch(SQLException e){
            System.out.println("DATABASE ERROR:"+e.getMessage());
        }
    }

    public void deleteStudentById(int id) {

        if (id <= 0) {
            System.out.println("Invalid student ID");
            return;
        }

        try {
            boolean delete = dao.deleteStudentById(id);
            if (delete) {
                System.out.println("delted successfully");
            } else {
                System.out.println("not deleted");
            }
        }
        catch(SQLException e){
            System.out.println("DATABASE ERROR:"+e.getMessage());
        }
    }
}
