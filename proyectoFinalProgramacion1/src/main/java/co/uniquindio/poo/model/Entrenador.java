package co.uniquindio.poo.model;

import java.util.ArrayList;
import java.util.List;

public class Entrenador{

    //Atributos de la clase Entrenador
    private String nombre;
    private String apellido;
    private String id;
    private String telefono;
    private String especialidad;
    //Relaciones de agregación
    private List<Clase> listaClasesEntrenador;


    /**
     * Constructor de la clase Entrenador
     * @param nombre del entrenador
     * @param apellido del entrenador
     * @param id del entrenador
     * @param telefono del entrenador
     * @param especialidad del entrenador
     */
    public Entrenador(String nombre, String apellido, String id, String telefono, String especialidad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = id;
        this.telefono = telefono;
        this.especialidad = especialidad;
        this.listaClasesEntrenador = new ArrayList<>();
    }

    //Método que asigna una clase a un entrenador
    public void asignarClaseEntrenador(Clase clase){
        listaClasesEntrenador.add(clase);
    }
    //Retorna el nombre del entrenador
    public String getNombre() {
        return nombre;
    }
    //Establece el nombre del entrenador
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    //Retorna el id del entrenador
    public String getId() {
        return id;
    }
    //Establece el id del entrenador
    public void setId(String id) {
        this.id = id;
    }
    //Retorna el apellido del entrenador
    public String getApellido() {
        return apellido;
    }
    //Establece el apellido del entrenador
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    //Retorna la especialidad del entrenador
    public String getEspecialidad() {
        return especialidad;
    }
    //Establece la especialidad del entrenador
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    //Retorna la lista de clases del entrenador
    public List<Clase> getListaClasesEntrenador() {
        return listaClasesEntrenador;
    }
    //Establece la lista de clases del entrenador
    public void setListaClasesEntrenador(List<Clase> listaClasesEntrenador) {
        this.listaClasesEntrenador = listaClasesEntrenador;
    }

    //Devuelve una representación en cadena del entrenador
    @Override
    public String toString() {
        return "Entrenador{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", id='" + id + '\'' +
                ", telefono='" + telefono + '\'' +
                ", especialidad='" + especialidad + '\'' +
                ", listaClasesEntrenador=" + listaClasesEntrenador +
                '}';
    }
}
