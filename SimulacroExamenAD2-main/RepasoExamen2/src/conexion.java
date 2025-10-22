import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexion {

    public static Connection conectar() {
        String url = "jdbc:postgresql://localhost:5432/probas";
        String user = "postgres";
        String password = "admin";
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Conexion exitosa");
            if (conn != null) {
                return conn;
            } else {
                throw new SQLException("Error al conectar a la base de datos");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            throw new RuntimeException(e);
        }



    }

}
