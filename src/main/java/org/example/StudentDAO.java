package org.example;
import com.mysql.cj.xdevapi.JsonParser;

import java.sql.*;
public class StudentDAO {
    public void addStudent(int id,String name,String dep){
        try {
            Connection con = DbConnection.getConnection();
            String sql = "insert into student values(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,id);
            ps.setString(2,name);
            ps.setString(3,dep);

            int row = ps.executeUpdate();
            if(row>0){
                System.out.println("success"+row);
            }
            else{
                System.out.print("not added");
            }
            ps.close();
            con.close();
        }
        catch(SQLException e){
            e.printStackTrace();
        }


    }
    public void getAllStudent(){

        try{
            Connection con = DbConnection.getConnection();
            String sql = "select * from student";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String dep = rs.getString("dep");
                System.out.println(id+" "+name+" "+dep);
            }
            rs.close();
            ps.close();
            con.close();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void getById(int id){
        try{
            Connection con = DbConnection.getConnection();
            String sql = "select * from student where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                System.out.println(rs.getInt("id")+" "+rs.getString("name")+" "+rs.getString("dep"));
            }
            else{
                System.out.println("not found");
            }
            rs.close();
            ps.close();
            con.close();

        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void updateDepById(String dep,int id){
        try{
            Connection con = DbConnection.getConnection();
            String sql = "update student set dep = ? where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,dep);
            ps.setInt(2,id);
            int row = ps.executeUpdate();
            if(row>0){
                System.out.println("updated");
            }
            else {
                System.out.println(" not updated");
            }
            ps.close();
            con.close();
        }
        catch(SQLException e){
            e.printStackTrace();
        }


    }
    public void deleteStudentById(int id){
        try{
            Connection con = DbConnection.getConnection();
            String sql = "delete from student where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,id);
            int row = ps.executeUpdate();
            if(row>0){
                System.out.println("deleted");
            }
            else{
                System.out.println("not deleted");
            }
            ps.close();
            con.close();
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }
}
