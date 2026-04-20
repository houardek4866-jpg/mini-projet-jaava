import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static DatabaseConnection instance = null;

    
    private Connection connection;

    
    private static final String URL = "jdbc:mysql://localhost:3308/gestiondepaie";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    
    private DatabaseConnection() throws SQLException {
        try {
        
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connexion BD etablie avec succes !");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL introuvable : " + e.getMessage());
        }
    }

    
    public static DatabaseConnection getInstance() throws SQLException {
        
        if (instance == null || instance.getConnection().isClosed()) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    
    public Connection getConnection() {
        return connection;
    }


    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Connexion fermee.");
            }
        } catch (SQLException e) {
            System.out.println("Erreur fermeture connexion : " + e.getMessage());
        }
    }
}
