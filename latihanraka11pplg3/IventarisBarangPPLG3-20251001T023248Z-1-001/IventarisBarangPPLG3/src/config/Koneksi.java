package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Lab RPL3
 */
public class Koneksi {
    private static Connection conn;
    private static final String URL = "jdbc:mysql://localhost:3306/inventorilabpplg";
    private static final String user_name = "root";
    private static final String password = "";
    
    public static Connection getConnection() throws SQLException { 
        if (conn == null ||conn.isClosed()) {
            try {
                Class.forName("com.mysql.jdbc.Driver"); // driver Mysql
                conn = DriverManager.getConnection(URL, user_name, password);
                System.out.println("Koneksi database berhasil!");
           } catch (ClassNotFoundException | SQLException e) {
                System.err.println("koneksi database gagal : " + e.getMessage());
           throw new SQLException("Tidak bisa konek  ke database", e);
           }
        }
        return conn;
    }
    
}
