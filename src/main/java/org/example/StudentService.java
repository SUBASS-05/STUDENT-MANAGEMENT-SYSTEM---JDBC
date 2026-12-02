
package org.example;

public class StudentService {

    StudentDAO dao = new StudentDAO();

    public void addStudent(int id, String name, String dep) {

        if (id <= 0) {
            System.out.println("Invalid student ID");
            return;
        }

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Student name cannot be empty");
            return;
        }

        if (dep == null || dep.trim().isEmpty()) {
            System.out.println("Department cannot be empty");
            return;
        }

        dao.addStudent(id, name, dep);
    }


    public void getAllStudent() {

        dao.getAllStudent();
    }


    public void getById(int id) {

        if (id <= 0) {
            System.out.println("Invalid student ID");
            return;
        }

        dao.getById(id);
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

        dao.updateDepById(dep, id);
    }


    public void deleteStudentById(int id) {

        if (id <= 0) {
            System.out.println("Invalid student ID");
            return;
        }

        dao.deleteStudentById(id);
    }
}
