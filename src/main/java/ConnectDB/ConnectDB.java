package ConnectDB;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectDB {

    private final String serverName = "localhost";
    private final String dbName = "QuanLySinhVien"; // Phải khớp với file database.sql
    private final String portNumber = "1433";
    private final String userID = "sa";
    private final String password = "1234";

    public Connection getConnection() throws Exception {
        String url = "jdbc:sqlserver://" + serverName + ":" + portNumber +
                ";databaseName=" + dbName +
                ";encrypt=false;trustServerCertificate=true";
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        return DriverManager.getConnection(url, userID, password);
    }

    public static void main(String[] args) {
        try {
            System.out.println("Đang test kết nối...");
            Connection conn = new ConnectDB().getConnection();
            if (conn != null) {
                System.out.println("KẾT NỐI THÀNH CÔNG!");
            }
        } catch (Exception e) {
            System.out.println("KẾT NỐI THẤT BẠI: " + e.getMessage());
        }
    }
}