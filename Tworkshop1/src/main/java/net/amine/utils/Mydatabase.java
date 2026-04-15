package net.amine.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Mydatabase {
    private final String url="jdbc:mysql://localhost:3306/tdb3a53";
    private final String username="root";
    private final String password="";
    private Connection connection;
    private static Mydatabase mydatabase;
    private Mydatabase() {//est une dessign pattern
        try{
            connection= DriverManager.getConnection(url,username,password);
            System.out.println("Connected to database successfully");
        }catch (Exception e){
            System.out.println("Database connection failed");
            e.getMessage();        }
    }
    public Connection getConnection() {
        return connection;
    }

    public static Mydatabase getMydatabase() {
        if(mydatabase==null){
            mydatabase=new Mydatabase();
        }
        return mydatabase;
    }

}
