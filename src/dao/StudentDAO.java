package dao;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import db.DBConnection;
import model.Student;

public class StudentDAO {

    public void insertStudent(Student s) {

        String sql = "INSERT INTO students(name, course, phone, email) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getCourse());
            ps.setString(3, s.getPhone());
            ps.setString(4, s.getEmail());

            ps.executeUpdate();
            System.out.println("Student Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public List<Student> getAllStudents() {

    List<Student> list = new ArrayList<>();

    try {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT * FROM students";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while(rs.next()) {
            Student s = new Student();
            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setCourse(rs.getString("course"));
            s.setPhone(rs.getString("phone"));
            s.setEmail(rs.getString("email"));
           

            list.add(s);
        }

    } catch(Exception e) {
        e.printStackTrace();
    }

    return list;
}
public void updateStudent(Student s) {

    String sql = "UPDATE students SET name=?, course=?, phone=?, email=? WHERE id=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, s.getName());
        ps.setString(2, s.getCourse());
        ps.setString(3, s.getPhone());
        ps.setString(4, s.getEmail());
        ps.setInt(5, s.getId());

        ps.executeUpdate();
        System.out.println("Student Updated Successfully");

    } catch(Exception e) {
        e.printStackTrace();
    }
}
public void deleteStudent(int id) {

    String sql = "DELETE FROM students WHERE id=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        ps.executeUpdate();
        System.out.println("Student Deleted Successfully");

    } catch(Exception e) {
        e.printStackTrace();
    }
}
public java.util.List<Student> searchStudent(String keyword) {
    java.util.List<Student> list = new java.util.ArrayList<>();

    try {
        java.sql.Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM students WHERE name LIKE ? OR course LIKE ?";
        java.sql.PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");

        java.sql.ResultSet rs = ps.executeQuery();

        while (rs.next()) {
           Student s = new Student();

s.setId(rs.getInt("id"));
s.setName(rs.getString("name"));
s.setCourse(rs.getString("course"));
s.setPhone(rs.getString("phone"));
s.setEmail(rs.getString("email"));
s.setMarks(rs.getInt("marks"));

list.add(s);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
     return list;
}
    public void updateMarks(int id, int marks) {

    String sql = "UPDATE students SET marks=? WHERE id=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setInt(1, marks);
        pst.setInt(2, id);

        pst.executeUpdate();

        System.out.println("Marks Updated Successfully");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
