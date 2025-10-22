import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Vector;

public class CRUDVehiculo {

    public static ArrayList<vehiculo> listaCoches = new ArrayList<>();

    public void create() {
        Connection conn = conexion.conectar();
        String consulta = "INSERT INTO Vehiculo(Modelo,Marca,Ano,Descripcion) " +
                "VALUES " +
                "('Mustang','Ford',2021,'Deportivos americanos icónicos')," +
                "('Model S','Tesla',2023,'Sedán eléctrico de luxo con gran autonomía')," +
                "('Chevrolet','Corvette',2022,'Deportivo americano con motor V8')," +
                "('Civic','Honda',2020,'Compacto de gran fiabilidade')," +
                "('Prius','Toyota',2022,'Híbrido de baixo consumo e ecolóxico');";

        try {
            PreparedStatement PreSet = conn.prepareStatement(consulta);
            PreSet.execute();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }


    public void read() {
        Connection conn = conexion.conectar();
        String consulta = "SELECT * FROM Vehiculo;";

        try {
            PreparedStatement PreSet = conn.prepareStatement(consulta);
            ResultSet resultado = PreSet.executeQuery();

            while (resultado.next()) {

                vehiculo Coche = new vehiculo(
                        resultado.getInt(1),
                        resultado.getString(2),
                        resultado.getString(3),
                        resultado.getInt(4),
                        resultado.getString(5)


                );
                this.listaCoches.add(Coche);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }


    public void destroy() {
        Connection conn = conexion.conectar();
        String consulta = "DROP TABLE Vehiculo CASCADE;";
        try {
            PreparedStatement PreSet = conn.prepareStatement(consulta);
            PreSet.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


}
