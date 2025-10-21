import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CRUDVehiculo {

    public void create() {
        Connection conn = conexion.conectar();
        String consulta = "INSERT INTO Vehiculo(Modelo,Marca,Ano,Descripcion) " +
                "VALUES " +
                "('Mustang','Ford',2021,'Deportivos americanos icónicos')," +
                "('Model S','Tesla',2023,'Sedán eléctrico de luxo con gran autonomía')," +
                "('Chevrolet','Corvette',2022,'Deportivo americano con motor V8')," +
                "('Prius','Toyoa',2022,'Híbrido de baixo consumo e ecolóxico');";

        try {
            PreparedStatement PreSet = conn.prepareStatement(consulta);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }


}
