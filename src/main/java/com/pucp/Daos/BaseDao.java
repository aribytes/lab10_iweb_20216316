package com.pucp.Daos;

import java.sql.Connection;
import java.sql.SQLException;

public class BaseDao {

    protected final String "jdbc:mysql://localhost:3306/lab10_telecom";
    protected final String USERNAME = "root";
    protected final String CLAVE = "12345678";

    protected Connection getConnection() throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (ClassNotFoundException ex) {
            throw new SQLException("No se encontró el controlador JDBC de MySQL.", ex);
        }
        return DriverManager.getConnection(url, user, pass);



}

