package co.uniquindio.poo.model;
import java.util.ArrayList;
import java.util.List;

public class Recepcionista extends EmpleadoGimnasio{

    //Atributos de la clase Recepcionista
    private String numeroEmpleado;

    /**
     * Constructor de la clase Recepcionista
     * @param nombre del recepcionista
     * @param apellido del recepcionista
     * @param id del recepcionista
     * @param numeroEmpleado del recepcionista
     */
    public  Recepcionista(String nombre, String apellido, String id, String telefono, String numeroEmpleado) {
        super(nombre, apellido, id, telefono);
        this.numeroEmpleado = numeroEmpleado;
    }

    //Retorna el número del recepcionista
    public String getNumeroEmpleado() {
        return numeroEmpleado;
    }

    //Establece el número del recepcionista
    public void setNumeroEmpleado(String numeroEmpleado) {
        this.numeroEmpleado = numeroEmpleado;
    }

    //Devuelve una representación en cadena del recepcionista
    @Override
    public String toString() {
        return "Recepcionista{" +
                "numeroEmpleado='" + numeroEmpleado + '\'' +
                '}';
    }
}

