/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TransactionManager;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author Salimatuz Zahwah
 */
public class DBConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/DB_M09(2)_09020624064";
    private static final String USER = "postgres";
    private static final String PASSWORD = "elma123";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
