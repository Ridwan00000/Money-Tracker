
package moneytracker.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    
    private static Connection koneksi;

    public static Connection getConnection() {
        Connection conn = null;
        try {
                String url = "jdbc:mysql://localhost:3306/money_tracker"
                           + "?useSSL=false"
                           + "&allowPublicKeyRetrieval=true"
                           + "&serverTimezone=Asia/Jakarta";

                String user = "root";
                String pass = ""; 

                conn = DriverManager.getConnection(url, user, pass);
            
            
        } catch (SQLException e) {
            System.out.println("Koneksi database gagal: " + e.getMessage());
        }
        return conn;
    }
}
