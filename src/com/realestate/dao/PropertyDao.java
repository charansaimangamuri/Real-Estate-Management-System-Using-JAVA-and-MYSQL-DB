/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.realestate.dao;

import com.realestate.models.Property;
import com.realestate.utils.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author CHARAN
 */
public class PropertyDao {
    public Property getPropertybyType(String type) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM properties WHERE type = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, type);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return new com.realestate.models.Property(
                    resultSet.getInt("id"),
                    resultSet.getString("address"),
                    resultSet.getString("price"),
                    resultSet.getString("type"),
                    resultSet.getBoolean("is_available")
                );
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }
    public void addProperty(com.realestate.models.Property property) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO properties (id,address,price,type,is_available) VALUES (?, ?, ?,?,?)";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, property.getID());
            statement.setString(2, property.getaddress());
            statement.setString(3, property.getprice());
            statement.setString(4,property.gettype());
            statement.setBoolean(5,property.getisavailable());
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
