package Dbconfig;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbutil {
    private static Connection con;
    public void getdbConnection(){
        try {
           con= DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/EmpDB",
                    "root",
                    "Satya@2005");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }


}
