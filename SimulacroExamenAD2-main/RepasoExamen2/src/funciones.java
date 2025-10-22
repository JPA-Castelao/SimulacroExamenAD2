import java.io.*;
import java.sql.ResultSet;
import java.util.ArrayList;

public class funciones {

    File serialVehiculos = new File("E:\\DAM\\ad\\SimulacroExamenAD2-main\\serialVehiculos.ser");

    public void serializar() {

        try (FileOutputStream FOS = new FileOutputStream(this.serialVehiculos);
             ObjectOutputStream OOS = new ObjectOutputStream(FOS)) {


            OOS.writeObject(CRUDVehiculo.listaCoches);


        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }

    public void deserializar() {


        try (FileInputStream FIS = new FileInputStream(this.serialVehiculos);
             ObjectInputStream OIS = new ObjectInputStream(FIS)) {


            ArrayList<vehiculo> listaDeserialziada = (ArrayList<vehiculo>) OIS.readObject();

        } catch (Exception e) {
            System.err.println("ERROR TIPO: " + e.getMessage());
            throw new RuntimeException(e);
        }


    }

    public void crearXML(){

    }




    static void main(String[] args) {
        CRUDVehiculo cr = new CRUDVehiculo();
        cr.read();
        funciones f = new funciones();
        f.serializar();
        f.deserializar();
    }

}


