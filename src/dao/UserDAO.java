package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import db.DatabaseConnection;
import model.User;

public class UserDAO {

    // Add User
    public void addUser(User user) {

        try {

            Connection con = DatabaseConnection.getConnection();

           String sql = "INSERT INTO users(name,email,phone) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
           
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPhone());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("User Added Successfully");
            } else {
                System.out.println("User Not Added");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
       }
    }

   // View Users
    public void viewUsers() {

        try {

            Connection con = DatabaseConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM users");

            System.out.println("-----------------------------------------------");
            System.out.println("ID\tName\t\tEmail\t\t\tPhone");
            System.out.println("-----------------------------------------------");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("user_id") + "\t"
                        + rs.getString("name") + "\t"
                        + rs.getString("email") + "\t"
                        + rs.getString("phone"));
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Update User
    public void updateUser(User user) {
        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "UPDATE users SET name=?, email=?, phone=? WHERE user_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPhone());
          ps.setInt(4, user.getUserId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("User Updated Successfully");
            } else {
                System.out.println("User ID Not Found");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


//Delete User
    public void deleteUser(int userId) {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "DELETE FROM users WHERE user_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

     ps.setInt(1, userId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("User Deleted Successfully");
          } else {
	System.out.println("User ID Not Found");
            }

            ps.close();
          con.close();
	} catch (Exception e) {
            e.printStackTrace();        }
   }
}