import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

public class CRUDTienda {


    public void create(ArrayList<vehiculo> listaCoches) {
        Connection conn = conexion.conectar();
        String consulta = "INSERT INTO InventarioTenda(Idvehiculo,PrezoMayorista,PrezoVenta,PorcentaxeOferta) " +
                "VALUES " +
                "('?',25000.00', '30000.00', '10')," +
                "('?','40000.00', '50000.00', '12')," +
                "('?','18000.00', '22000.00', '5')," +
                "('?','60000.00', '70000.00', '8')," +
                "('?','5000.00', '30000.00', '6');";
        int c = 1;

        try {
            PreparedStatement PreSet = conn.prepareStatement(consulta);

            for (vehiculo coche : listaCoches) {

                PreSet.setInt(c++, coche.Id);
            }

            PreSet.execute();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }


    public void read() {
        Connection conn = conexion.conectar();
        String consulta = "SELECT * FROM InventarioTenda;";

        try {
            PreparedStatement PreSet = conn.prepareStatement(consulta);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }


    public void destroy() {
        Connection conn = conexion.conectar();
        String consulta = "DROP TABLE InventarioTenda;";
        try {
            PreparedStatement PreSet = conn.prepareStatement(consulta);
            PreSet.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}


