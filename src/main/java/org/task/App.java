package org.task;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.*;
import java.util.Scanner;

public class App {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main( String[] args ) {
        Connection connection;
        try {
            Dotenv dotenv = Dotenv.load();

            connection = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/" + dotenv.get("DB_NAME"),
                    dotenv.get("DB_USER"),
                    dotenv.get("DB_PASSWORD")
            );

            System.out.print("username: ");
            String username = scanner.nextLine();

            System.out.print("\npassword: ");
            String password = scanner.nextLine();

            System.out.print("Login with Statement: ");
            loginStatement(connection, username, password); // login successful when inserting: 'OR '1'='1

            System.out.print("Login with Prepared Statement: ");
            loginPreparedStatement(connection, username, password);//wrong credentials when inserting: 'OR '1'='1

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static void loginStatement(Connection connection, String username, String password) throws SQLException{
        Statement statement = connection.createStatement();

        String query = "SELECT * FROM users WHERE " +
                        "username = '" + username + "' AND " +
                        "password = '" + password + "'";

        ResultSet resultSet = statement.executeQuery(query);

        if (resultSet.next()) {
            System.out.println("login successful");
        } else {
            System.out.println("wrong credentials");
        }
    }

    private static void loginPreparedStatement(Connection connection, String username, String password) throws SQLException{
        String query = "SELECT * FROM users WHERE username = ? AND password = ?";

        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setString(1, username);
        preparedStatement.setString(2, password);

        ResultSet resultSet = preparedStatement.executeQuery();

        if (resultSet.next()) {
            System.out.println("login successful");
        } else {
            System.out.println("wrong credentials");
        }
    }

}
