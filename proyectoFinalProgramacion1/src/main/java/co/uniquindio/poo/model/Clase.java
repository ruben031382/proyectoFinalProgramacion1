package co.uniquindio.poo.model;

import java.util.ArrayList;
import java.util.List;

public class Clase {

    //Atributos de la clase Clase
    private String nombre;
    private String horario;
    private int cupoMaximo;
    //Relaciones de asociación
    private Entrenador entrenador;
    //Relaciones de agregación
    private List<Usuario> listaUsuariosClase;

    /**
     *
     * @param nombre de la clase
     * @param horario de la clase
     * @param cupoMaximo de la clase
     * @param entrenador de la clase
     */
    public Clase(String nombre, String horario, int cupoMaximo, Entrenador entrenador) {
        this.nombre = nombre;
        this.horario = horario;
        this.cupoMaximo = cupoMaximo;
        this.entrenador = entrenador;
        this.listaUsuariosClase = new ArrayList<>();
    }

    //Método que permite agregar un usuario a una clase ordinaria
    public void agregarUsuarioClase(Usuario usuario){
        listaUsuariosClase.add(usuario);
    }

    //Método que permite contar el número de usuarios en una clase
    public int cantidadUsuariosClase(){
        int cantidadUsuarios= listaUsuariosClase.size();
        return cantidadUsuarios;
    }
    //Método que permite reservar una clase teniendo en cuenta el cupo máximo
    public boolean reservar(Usuario usuario) {
        if (listaUsuariosClase.size() < cupoMaximo) {
            listaUsuariosClase.add(usuario);
            return true;
        }
        return false;
    }
    //Retorna el nombre de la clase
    public String getNombre() {
        return nombre;
    }
    //Establece el nombre de la clase
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getHorario() {
        return horario;
    }
    //Establece el horario de la clase
    public void setHorario(String horario) {
        this.horario = horario;
    }
    //Retorna el cupo máximo de la clase
    public int getCupoMaximo() {
        return cupoMaximo;
    }
    //Establece el cupo máximo de la clase
    public void setCupoMaximo(int cupoMaximo) {
        this.cupoMaximo = cupoMaximo;
    }
    //Retorna el entrenador de la clase
    public Entrenador getEntrenador() {
        return entrenador;
    }
    //Establece el entrenador de la clase
    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
    }
    //Retorna la lista de usuarios de la clase
    public List<Usuario> getListaUsuarios() {
        return listaUsuariosClase;
    }
    //Establece la lista de usuarios de la clase
    public void setListaUsuarios(List<Usuario> listaUsuarios) {
        this.listaUsuariosClase = listaUsuariosClase;
    }

    //Devuelve una representación en cadena de la clase
    @Override
    public String toString() {
        return "Clase{" +
                "nombre='" + nombre + '\'' +
                ", horario='" + horario + '\'' +
                ", cupoMaximo=" + cupoMaximo +
                ", entrenador=" + entrenador +
                ", listaUsuariosClase=" + listaUsuariosClase +
                '}';
    }
}
