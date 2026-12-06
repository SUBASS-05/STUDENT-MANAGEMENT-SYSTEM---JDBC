
package org.example;

import java.util.List;

public class StudentService {

    StudentDAO dao = new StudentDAO();

    public void addStudent(StudentModel student) {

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

        boolean add = dao.addStudent(student);
        if(add){
            System.out.println("added successfully");
        }
        else{
            System.out.println("not added");
        }
    }

    public void getAllStudent() {

        List<StudentModel> students = dao.getAllStudent();

        if(students.isEmpty()){
            System.out.println("no students found");
            return;
        }

        for(StudentModel s : students){
            System.out.println(s.getId()+"|"+s.getName()+"|"+s.getDep());
        }
    }

    public void getById(int id) {

        if (id <= 0) {
            System.out.println("Invalid student ID");
            return;
        }

        StudentModel student = dao.getById(id);

        if(student == null){
            System.out.println("not found");
            return;
        }
        System.out.println(student.getId()+" | "+student.getName()+" | "+student.getDep());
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

        boolean update = dao.updateDepById(dep, id);
        if(update){
            System.out.println("updated succesfully");
        }
        else{
            System.out.println("not updated");
        }
    }

    public void deleteStudentById(int id) {

        if (id <= 0) {
            System.out.println("Invalid student ID");
            return;
        }

        boolean delete = dao.deleteStudentById(id);
        if(delete){
            System.out.println("delted successfully");
        }
        else{
            System.out.println("not deleted");
        }
    }
}
