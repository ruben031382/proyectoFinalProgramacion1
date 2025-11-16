package co.uniquindio.poo.model;

import java.util.List;

public class Usuario {

    //Atributos de la clase Usuario
    private String nombre;
    private String apellido;
    private String id;
    private String telefono;
    private int edad;
    private String email;
    //Relaciones de asociación de la clase usuario
    private Membresia membresia;
    private CategoriaMembresia categoriaMembresia;
    private TipoMembresia tipoMembresia;


    /**
     * Constructor de la clase Usuario
     * @param nombre del usuario
     * @param apellido del usuario
     * @param id del usuario
     * @param telefono del usuario
     * @param edad del usuario
     * @param email del usuario
     */
    public Usuario(String nombre, String apellido, String id, String telefono, int edad, String email){
        assert edad > 0;
        assert email.contains("@");
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = id;
        this.telefono = telefono;
        this.edad = edad;
        this.email = email;
        this.categoriaMembresia = categoriaMembresia;
        this.tipoMembresia = tipoMembresia;

    }
    //Retorna el nombre del usuario
    public String getNombre() {
        return nombre;
    }
    //Establece el nombre del usuario
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    //Retorna el apellido del usuario
    public String getApellido() {
        return apellido;
    }
    //Establece el apellido del usuario
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    //Retorna el id del usuario
    public String getId() {
        return id;
    }
    //Establece el id del usuario
    public void setId(String id) {
        this.id = id;
    }
    //Retorna el teléfono del usuario
    public String getTelefono() {
        return telefono;
    }
    //Establece el teléfono del usuario
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    //Retorna la edad del usuario
    public int getEdad() {
        return edad;
    }
    //Establece la edad del usuario
    public void setEdad(int edad) {
        this.edad = edad;
    }
    //Retorna el correo del usuario
    public String getEmail() {
        return email;
    }
    //Establece el correo del usuario
    public void setEmail(String email) {
        this.email = email;
    }
    //Retorna la membresía del usuario
    public Membresia getMembresia() {
        return membresia;
    }
    //Establece la membresia del usuario
    public void setMembresia(Membresia membresia) {
        this.membresia = membresia;
    }
    //Retorna la categoria de membresia del usuario
    public CategoriaMembresia getCategoriaMembresia() {
        return categoriaMembresia;
    }
    //Establece la categoria de la membresia del usuario
    public void setCategoriaMembresia(CategoriaMembresia categoriaMembresia) {
            this.categoriaMembresia = categoriaMembresia;
    }
    //Retorna el tipo de membresia del usuario
    public TipoMembresia getTipoMembresia() {
        return tipoMembresia;
    }
    //Establece el tipo de membresia del usuario
    public void setTipoMembresia(TipoMembresia tipoMembresia) {
        this.tipoMembresia = tipoMembresia;
    }

    //Devuelve una representación en cadena del usuario
    @Override
    public String toString() {
        return "Usuario{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", id='" + id + '\'' +
                ", telefono='" + telefono + '\'' +
                ", edad=" + edad +
                ", email='" + email + '\'' +
                ", membresia=" + membresia +
                ", categoriaMembresia=" + categoriaMembresia +
                ", tipoMembresia=" + tipoMembresia +
                '}';
    }
}

