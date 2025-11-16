package co.uniquindio.poo.model;

public class EmpleadoGimnasio {

    //Atributos de la clase EmpleadoGimnasio
    private String nombre;
    private String apellido;
    private String id;
    private String telefono;

    /**
     * Constructor de la clase EmpleadoGimnasio
     * @param nombre del empleado
     * @param apellido del empleado
     * @param id del empleado
     * @param telefono del empleado
     */
    public EmpleadoGimnasio(String nombre, String apellido, String id, String telefono) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = id;
        this.telefono = telefono;
    }

    //Retorna el nombre del empleado
    public String getNombre() {
        return nombre;
    }

     //Establece el nombre del empleado
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //Retorna el apellido del empleado
    public String getApellido() {
        return apellido;
    }

    //Establece el apellido del empleado
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    //Retorna el id del empleado
    public String getId() {
        return id;
    }

    //Establece el id del empleado
    public void setId(String id) {
        this.id = id;
    }

    //Retorna el teléfono del empleado
    public String getTelefono() {
        return telefono;
    }

    //Establece el teléfono del empleado
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    //Devuelve una representación en cadena del empleado
    @Override
    public String toString() {
        return "EmpleadoGimnasio{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", id='" + id + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}
