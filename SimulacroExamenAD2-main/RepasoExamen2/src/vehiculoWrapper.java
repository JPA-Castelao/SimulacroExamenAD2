import java.util.ArrayList;

public class vehiculoWrapper {

    private ArrayList<vehiculo> vehiculos;

    public vehiculoWrapper() {
    }

    public vehiculoWrapper(ArrayList<vehiculo> vehiculos) {
        this.vehiculos = vehiculos;
    }


    public ArrayList<vehiculo> getVehiculos() {
        return vehiculos;
    }

    public void setVehiculos(ArrayList<vehiculo> vehiculos) {
        this.vehiculos = vehiculos;
    }

}

