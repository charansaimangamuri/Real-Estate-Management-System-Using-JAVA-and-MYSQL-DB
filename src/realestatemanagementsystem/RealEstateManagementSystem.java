/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package realestatemanagementsystem;

import com.realestate.services.PropertyService;
import com.realestate.services.UserService;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

import java.util.Scanner;
/**
 *
 * @author CHARAN
 */
public class RealEstateManagementSystem {

    private static UserService userService = new UserService();
    private static PropertyService propertyservice=new PropertyService();
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (choice == 1) {
                System.out.print("Enter username: ");
                String username = scanner.nextLine();
                System.out.print("Enter password: ");
                String password = scanner.nextLine();
                System.out.print("Enter role (Seller/Agent/Buyer): ");
                String role = scanner.nextLine();
                userService.register(username, password, role);
                System.out.println("User registered successfully.");
            } else if (choice == 2) {
                System.out.print("Enter username: ");
                String username = scanner.nextLine();
                System.out.print("Enter password: ");
                String password = scanner.nextLine();
                if (userService.login(username, password) != null) {
                    System.out.println("Login successful.");
                    String jdbcURL = "jdbc:mysql://localhost:3306/realestate";
                    String username1 = "root";
                    String password1 = "98765Csm@";

                    // Connection and statement objects
                    Connection connection = null;
                    Statement statement = null;

                    try {
                            // Load MySQL JDBC driver
                            Class.forName("com.mysql.cj.jdbc.Driver");

                             // Establish the connection
                            connection = DriverManager.getConnection(jdbcURL, username1, password1);

                            // Create a statement object to perform a query
                            statement = connection.createStatement();

                            // Execute a query
                            String sql = "SELECT * FROM properties"
                                    + "";
                            ResultSet resultSet = statement.executeQuery(sql);

                            // Process the ResultSet object
                            while (resultSet.next()) {
                            // Retrieve data by column name
                            int id = resultSet.getInt("id");
                            String address = resultSet.getString("address");
                            String price = resultSet.getString("price");
                            String type=resultSet.getString("type");

                            // Display the values
                            System.out.println("ID: " + id + ",Address: " + address + ", Price: " + price+",Property Type:"+type);
                        }

                        // Close the ResultSet
                        resultSet.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        } finally {
                            try {
                            // Close the statement
                                if (statement != null) {
                                statement.close();
                            }
                        // Close the connection
                            if (connection != null) {
                            connection.close();
                            }
                        } catch (Exception e) {
                            System.out.println(e);
                        }
                    System.out.println("1.Seller");
                    System.out.println("2.Agent");
                    System.out.println("3.Buyer");
                    int propertychoice=scanner.nextInt();
                    if(propertychoice==1)
                    {
                        System.out.println("User registered for selling");
                        System.out.println("Enter address of the property");
                        String address=scanner.nextLine();
                        System.out.println("Enter price of the property for selling");
                        String price=scanner.nextLine();
                        System.out.println("Enter type of the property that is to sell");
                        String type=scanner.nextLine();
                        System.out.println("Enter the property is available or not");
                        Boolean isavailable=scanner.nextBoolean();
                        if(isavailable==true)
                        {
                            propertyservice.addproperty(address,price,type,isavailable);
                            System.out.println("the property is added successfully for selling");
                        }
                        else
                        {
                            System.out.println("the property is not available for selling");
                        }
                    }
                    else if(propertychoice==2)
                    {
                        int category=scanner.nextInt();
                        System.out.println("1.Seller");
                        System.out.println("2.Buyer");
                        if(category==1)
                        {
                            System.out.println("Enter address of the property");
                            String address=scanner.nextLine();
                            System.out.println("Enter price to be sold of the property");
                            String price=scanner.nextLine();
                            System.out.println("Enter type of the property that is to be sold");
                            String type=scanner.nextLine();
                            System.out.println("Enter the property is available or not");
                            Boolean isavailable=scanner.nextBoolean();
                            if(isavailable==true)
                            {
                                propertyservice.addproperty(address,price,type,isavailable);
                                System.out.println("the property is added successfully for selling");
                            }
                            else
                            {
                                System.out.println("the property is not available for selling");
                            }
                        }
                        else if(category==2)
                        {
                            System.out.println("Enter address of the property");
                            String address=scanner.nextLine();
                            System.out.println("Enter price for buying of the property");
                            String price=scanner.nextLine();
                            System.out.println("Enter type of the property that you want to buy");
                            String type=scanner.nextLine();
                            System.out.println("Enter the property is available or not");
                            Boolean isavailable=scanner.nextBoolean();
                            if(isavailable==true)
                            {
                                propertyservice.Properties(address,price,type);
                                System.out.println("the property is available for buying");
                            }
                            else
                            {
                                System.out.println("the property is not available for buying");
                            }
                        }
                        else
                        {
                            System.out.println("Please enter valid Category");
                        }
                    }
                    else if(propertychoice==3)
                    {
                        System.out.println("User registered for buying");
                        System.out.println("Enter address of the property");
                        String address=scanner.nextLine();
                        System.out.println("Enter price for buying of the property");
                        String price=scanner.nextLine();
                        System.out.println("Enter type of the property that you want to buy");
                        String type=scanner.nextLine();
                        System.out.println("Enter the property is available or not");
                        Boolean isavailable=scanner.nextBoolean();
                        if(isavailable==true)
                        {
                            propertyservice.Properties(address,price,type);
                            System.out.println("the property is available for buying");
                        }
                        else
                        {
                            System.out.println("the property is not available for buying");
                        }
                    }
                    else
                    {
                        System.out.println("Please Enter valid User Role");
                    }
                }
            }
                else{
                    System.out.println("Invalid Credentials");
                }
            }
                else if (choice == 3) {
                break;
            }
        }
        scanner.close();
    }
}