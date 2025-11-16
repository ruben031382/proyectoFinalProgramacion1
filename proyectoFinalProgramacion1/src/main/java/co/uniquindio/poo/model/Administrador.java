package co.uniquindio.poo.model;

public class Administrador extends EmpleadoGimnasio {

    //Atributos de la clase Administrador
    private String licenciaAdministrador;

    /**
     * Constructor de la clase Administrador
     * @param nombre del administrador
     * @param apellido del administrador
     * @param id del administrador
     * @param licenciaAdministraador del administrador
     */
    public Administrador(String nombre, String apellido, String id, String telefono, String licenciaAdministraador) {
        super(nombre, apellido, id, telefono);
        this.licenciaAdministrador = licenciaAdministraador;
    }
    //Retorna la licencia del administrador
    public String getLicenciaAdministraador() {
        return licenciaAdministrador;
    }
    //Establece la licencia del administrador
    public void setLicenciaAdministraador(String licenciaAdministraador) {
        this.licenciaAdministrador = licenciaAdministraador;
    }

    //Devuelve una representación en cadena del administrador
    @Override
    public String toString() {
        return "Administrador{" +
                "licenciaAdministraador='" + licenciaAdministrador + '\'' +
                '}';
    }
}
