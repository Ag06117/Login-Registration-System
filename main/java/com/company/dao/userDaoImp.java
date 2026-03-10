package com.company.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.company.util.DBUtil;

public class userDaoImp implements UserDao {

    @Override
    public boolean isValidUser(String username, String password) {
        String query = "SELECT * FROM data WHERE username = ? AND password = ?";
        try (Connection connection = DBUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            // 🔎 Debug print to check what values are coming from servlet
           // System.out.println("DEBUG -> username: '" + username + "', password: '" + password + "'");

            // Trim to avoid accidental spaces
            preparedStatement.setString(1, username != null ? username.trim() : null);
            preparedStatement.setString(2, password != null ? password.trim() : null);

            ResultSet resultSet = preparedStatement.executeQuery();

            boolean valid = resultSet.next();
            //System.out.println("DEBUG -> Login success? " + valid);
           // System.out.println("query run zale");

            return valid;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

	
	public boolean addUser(User user) {
        String query = "INSERT INTO data (username,email,password) VALUES (?,?,?)";
        try (Connection connection = DBUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, user.getUsername() != null ? user.getUsername().trim() : null);
            preparedStatement.setString(2, user.getEmail() != null ? user.getEmail().trim() : null);
            preparedStatement.setString(3, user.getPassword() != null ? user.getPassword().trim() : null);

            int rows = preparedStatement.executeUpdate();
            //System.out.println("user add zala");
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    }


