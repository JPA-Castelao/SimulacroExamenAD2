import javax.xml.bind.annotation.*;
import java.io.Serializable;

@XmlRootElement(name = "Vehiculo")
public class vehiculo implements Serializable {

    int Id;
    String modelo;
    String Marca;
    int ano;
    String descripción;

    public vehiculo() {

    }

    @XmlAttribute(name = "id")
    public int getId() {
        return Id;
    }

    public String getModelo() {
        return modelo;
    }

    public String getMarca() {
        return Marca;
    }

    public int getAno() {
        return ano;
    }

    public String getDescripción() {
        return descripción;
    }


    public vehiculo(int id, String modelo, String marca, int ano, String descripción) {
        Id = id;
        this.modelo = modelo;
        Marca = marca;
        this.ano = ano;
        this.descripción = descripción;
    }


}
