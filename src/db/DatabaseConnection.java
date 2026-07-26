package db;
import java.sql.*;
public class DatabaseConnection {
	static final String URL = "jdbc:mysql://localhost:3307/library_db";
    static final String USER = "root";
    static final String PASSWORD = "root";

    public static Connection getConnection() {

        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
        catch(Exception e) {
            e.printStackTrace();
        }

        return null;
    }

	
}
