package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public boolean addStudent(StudentModel student){

        String sql = "insert into student (id,name,dep) values(?,?,?)";

        try (Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setInt(1,student.getId());
            ps.setString(2,student.getName());
            ps.setString(3,student.getDep());

            int row = ps.executeUpdate();
            return row >0;
        }
        catch(SQLException e){
            e.printStackTrace();
        }

        return false;
    }

    public List<StudentModel> getAllStudent(){

        List<StudentModel> students = new ArrayList<>();
        String sql = "select * from student";

        try(Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){

            while(rs.next()){
                StudentModel student = new StudentModel(rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("dep"));
                students.add(student);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return students;
    }

    public StudentModel getById(int id){

        String sql = "select * from student where id = ?";

        try(Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1,id);

            try(ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    StudentModel student = new StudentModel(rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("dep"));
                    return student;
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateDepById(String dep,int id){

        String sql = "update student set dep = ? where id = ?";

        try(Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1,dep);
            ps.setInt(2,id);

            int row = ps.executeUpdate();

            return row>0;
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteStudentById(int id){

        String sql = "delete from student where id = ?";

        try(Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setInt(1,id);
            int row = ps.executeUpdate();

            return row > 0;
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
