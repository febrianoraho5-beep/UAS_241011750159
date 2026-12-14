
package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {

    private static final String URL =
        "jdbc:mysql://localhost:3306/UAS_241011750159?useSSL=false&serverTimezone=Asia/Jakarta";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getKoneksi() {
        try {
            Connection conn = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println("KONEKSI DATABASE BERHASIL!");

            return conn;

        } catch (SQLException e) {
            System.out.println("KONEKSI DATABASE GAGAL!");
            System.out.println(e.getMessage());

            return null;
        }
    }

    public static void main(String[] args) {
        Connection conn = getKoneksi();

        if (conn != null) {
            try {
                conn.close();
                System.out.println("Koneksi ditutup.");
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
