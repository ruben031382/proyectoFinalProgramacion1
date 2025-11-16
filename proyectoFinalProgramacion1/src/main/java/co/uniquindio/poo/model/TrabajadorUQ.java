package co.uniquindio.poo.model;



public class TrabajadorUQ extends Usuario implements IGestionAcceso {

    //Descuento de los trabajadores de la UQ
    private final double descuentoTrabajador = 0.2;
    //Atributos de la subclase TrabajadorUQ
    private String dependencia;
    private String eps;

    /**
     * Constructor de la subclase TrabajadorUQ
     * @param nombre del trabajador UQ
     * @param apellido del trabajador UQ
     * @param id del trabajador UQ
     * @param telefono del trabajador UQ
     * @param edad del trabajador UQ
     * @param email del trabajador UQ
     * @param dependencia del trabajador UQ
     * @param eps del trabajador UQ
     */
    public TrabajadorUQ(String nombre, String apellido, String id, String telefono, int edad, String email, String dependencia, String eps) {
        super(nombre, apellido, id, telefono, edad, email);
        this.dependencia = dependencia;
        this.eps = eps;
    }

    //Método para determinar si un tranajdor de la UQ puede acceder al Spa y a un entrenador personal según su categoría de membresía
    @Override
    public boolean puedeAccederSpaYEntrenador(Usuario usuario, CategoriaMembresia categoriaMembresia){
        boolean puedeAccederSpa = false;
        if(usuario.getCategoriaMembresia().equals("VIP")){
            puedeAccederSpa = true;
        }
        return puedeAccederSpa;
    }
    //Método para clacular el costo total de una clase grupal para un trabajador de la UQ con categoría de membresía básica
    @Override
    public double calcularCostoClaseGrupal(){
        double costoClase = 20000;
        double costoTotal= costoClase*(1-descuentoTrabajador);
        return costoTotal;
    }

    //Retorna la dependencia del trabajador UQ
    public String getDependencia() {
        return dependencia;
    }
    //Establece la dependencia del trabajador UQ
    public void setDependencia(String dependencia) {
        this.dependencia = dependencia;
    }
    //Retorna la eps del trabajador UQ
    public String getEps() {
        return eps;
    }
    //Establece la dependencia del trabajador UQ
    public void setEps(String eps) {
        this.eps = eps;
    }

    //Devuelve una representación en cadena del trabajadorUQ
    @Override
    public String toString() {
        return "TrabajadorUQ{" +
                "descuentoTrabajador=" + descuentoTrabajador +
                ", dependencia='" + dependencia + '\'' +
                ", eps='" + eps + '\'' +
                '}';
    }
}
