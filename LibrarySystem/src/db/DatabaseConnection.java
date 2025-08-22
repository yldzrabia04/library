package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DatabaseConnection {

    //singleton design pattern

    private static DatabaseConnection instance = null;
    private Connection connection = null;
    private static final String url = "jdbc:mysql://localhost:3306/library";
    private static final String user = "root";
    private static final String password = "Rbyldz44";


    private DatabaseConnection() {


        try {
            this.connection = DriverManager.getConnection(url, user, password);

        } catch (SQLException e) {
            e.printStackTrace();

        }

    }

    private Connection getConnection() {
        return connection;
    }

    public static Connection getInstance() {
        try {
            if (instance == null || instance.getConnection().isClosed()) {
                instance = new DatabaseConnection();
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return instance.getConnection();

    }

}


