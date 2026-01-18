package com.ayman.tp1.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
    private static Connection connection;

    private DBConnection() {
    }

    public static Connection getConnection() {
        if (connection == null) {
            try {
                Properties props = new Properties();
                InputStream is = DBConnection.class.getClassLoader().getResourceAsStream("db.properties");
                if (is != null) {
                    props.load(is);
                    Class.forName(props.getProperty("db.driver"));
                    connection = DriverManager.getConnection(
                            props.getProperty("db.url"),
                            props.getProperty("db.user"),
                            props.getProperty("db.password"));
                } else {
                    throw new RuntimeException("db.properties not found");
                }
            } catch (IOException | ClassNotFoundException | SQLException e) {
                e.printStackTrace();
                throw new RuntimeException("Error connecting to the database", e);
            }
        }
        return connection;
    }
}
