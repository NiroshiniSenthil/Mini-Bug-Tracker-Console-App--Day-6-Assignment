package com.day6assignment.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.day6assignment.models.Bug;
import com.day6assignment.util.DBUtil;

public class BugDAO {

    public void insertBug(Bug bug) {

       String query ="INSERT INTO bugs(id,title,severity,assigned_to,status) VALUES(?,?,?,?,?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement pst =
                     con.prepareStatement(query)) {

            pst.setInt(1, bug.getId());
            pst.setString(2, bug.getTitle());
            pst.setString(3, bug.getSeverity());
            pst.setString(4, bug.getAssignedTo());
            pst.setString(5, bug.getStatus());

            pst.executeUpdate();

            //System.out.println("Bug inserted into database.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getAllBugs() {

        String query = "SELECT * FROM bugs";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Title: " + rs.getString("title"));
                System.out.println("Severity: " + rs.getString("severity"));
                System.out.println("Assigned To: " + rs.getString("assigned_to"));
                System.out.println("Status: " + rs.getString("status"));

                System.out.println("-------------------");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateStatus(int id, String newStatus) {

        String query =
                "UPDATE bugs SET status=? WHERE id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement pst =
                     con.prepareStatement(query)) {

            pst.setString(1, newStatus);
            pst.setInt(2, id);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                System.out.println("Bug status updated.");
            } else {
                System.out.println("Bug not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteBug(int id) {

        String query = "DELETE FROM bugs WHERE id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement pst =
                     con.prepareStatement(query)) {

            pst.setInt(1, id);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                System.out.println("Bug deleted.");
            } else {
                System.out.println("Bug not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}