package database;
import java.sql.Connection;

public class TestConnection {
    public static void main(String[] ags){
        Connection connection = DatabaseConnection.getConnection();

        if (connection != null){
            System.out.println("Connection Succesful");
            DatabaseConnection.closeConnection(connection);
        } else {
            System.out.println("Connection failed");
        }
    }
}
