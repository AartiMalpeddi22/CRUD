package com.crud.crud.dao;

import java.sql.*;
import com.crud.crud.db.DBConnection;
import com.crud.crud.model.Student;

public class StudentDAO {

    public void insert(Student s) throws Exception {

        String sql = "insert into stud(name) values(?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, s.getName());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                System.out.println("Inserted with ID: " + rs.getInt(1));
            }
        }
    }

    public void update(Student s) throws Exception {

        String sql = "update stud set name=? where id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setInt(2, s.getId());

            int rows = ps.executeUpdate();
            System.out.println(rows + " record updated");
        }
    }

    public void delete(int id) throws Exception {

        String sql = "delete from stud where id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record deleted");
        }
    }

    public void getAll() throws Exception {

        String sql = "select * from stud";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " - " +
                        rs.getString("name"));
            }
        }
    }
}
