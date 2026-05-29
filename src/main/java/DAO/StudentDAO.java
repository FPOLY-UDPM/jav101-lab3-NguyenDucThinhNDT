package DAO;

import ConnectDB.ConnectDB;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT id, maSV, hoTen FROM Student";

        // Sử dụng try-with-resources để tự động đóng kết nối
        try (Connection conn = new ConnectDB().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setMaSV(rs.getString("maSV"));
                s.setHoTen(rs.getString("hoTen"));
                list.add(s);
            }
        } catch (Exception e) {
            System.err.println("Lỗi tại StudentDAO: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }
}