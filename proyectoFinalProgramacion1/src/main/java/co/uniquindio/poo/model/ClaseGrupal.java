package co.uniquindio.poo.model;

public class ClaseGrupal {

    //Atributos de la clase grupal
    private String horario;
    private NombreClaseGrupal nombreClaseGrupal;

    /**
     *Constructor de la clase grupal
     * @param horario de la clase grupal
     * @param nombreClaseGrupal
     */
    public ClaseGrupal(String horario, NombreClaseGrupal nombreClaseGrupal) {
        this.horario = horario;
        this.nombreClaseGrupal = nombreClaseGrupal;

    }
    //Retorna el horario de la clase grupal
    public String getHorario() {
        return horario;
    }
    //Establece el horario de la clase grupal
    public void setHorario(String horario) {
        this.horario = horario;
    }
    //Retorna el nombre de la clase grupal
    public NombreClaseGrupal getNombreClaseGrupal() {
        return nombreClaseGrupal;
    }
    //Establece el nombre de la clase grupal
    public void setNombreClaseGrupal(NombreClaseGrupal nombreClaseGrupal) {
        this.nombreClaseGrupal = nombreClaseGrupal;
    }

    //Devuelve una representación en cadena de la clase grupal
    @Override
    public String toString() {
        return "ClaseGrupal{" +
                "horario='" + horario + '\'' +
                ", nombreClaseGrupal=" + nombreClaseGrupal +
                '}';
    }
}
