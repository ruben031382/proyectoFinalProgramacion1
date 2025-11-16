package co.uniquindio.poo.model;

public class Externo extends Usuario implements IGestionAcceso {

    //Atributos de la subclase Externo
    private String ocupacion;
    private String direccion;

    /**
     * Constructor de la subclase Externo
     * @param nombre del usuario externo
     * @param apellido del usuario externo
     * @param id del usuario externo
     * @param telefono del usuario externo
     * @param edad del usuario externo
     * @param email del usuario externo
     * @param ocupacion del usuario externo
     * @param direccion del usuario externo
     */
    public Externo(String nombre, String apellido, String id, String telefono, int edad, String email, String ocupacion, String direccion) {
        super(nombre, apellido, id, telefono, edad, email);
        this.ocupacion = ocupacion;
        this.direccion = direccion;
    }

    //Método para determinar si un usuario externo puede acceder al Spa y a un entrenador personal según su categoría de membresía
    @Override
    public boolean puedeAccederSpaYEntrenador(Usuario usuario, CategoriaMembresia categoriaMembresia){
        boolean puedeAccederSpa = false;
        if(usuario.getCategoriaMembresia().equals("VIP")){
            puedeAccederSpa = true;
        }
        return puedeAccederSpa;
    }
    //Método para clacular el costo total de una clase grupal para un externo con categoría de membresía básica
    @Override
    public double calcularCostoClaseGrupal(){
        double costoClase = 20000;
        double costoTotal= costoClase;
        return costoTotal;
    }
    //Retorna la ocupación del ususario externo
    public String getOcupacion() {
        return ocupacion;
    }//Establece la ocupación del usuario externo
    public void setOcupacion(String ocupacion) {
        this.ocupacion = ocupacion;
    }
    //Retorna la dirección del ususario externo
    public String getDireccion() {
        return direccion;
    }
    //Establece la dirección del usuario externo
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    //Devuelve una representación en cadena del externo
    @Override
    public String toString() {
        return "Externo{" +
                "ocupacion='" + ocupacion + '\'' +
                ", direccion='" + direccion + '\'' +
                '}';
    }
}
