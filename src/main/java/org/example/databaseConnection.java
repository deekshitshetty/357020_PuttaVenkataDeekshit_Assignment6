package org.example;

import java.sql.*;

public class databaseConnection
{
    private static final String URL = "jdbc:mysql://localhost:3306/account1";

    final static String USER = "root";
    final static String PASSWORD = "Shetty@2002";

    public static Connection getConnection()throws
            SQLException
    {
        System.out.println("Connecting to database...");
        return DriverManager.getConnection(URL,USER,PASSWORD);
    }



}
