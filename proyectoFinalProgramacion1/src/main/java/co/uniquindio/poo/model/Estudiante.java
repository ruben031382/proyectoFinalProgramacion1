package co.uniquindio.poo.model;

public class Estudiante extends Usuario implements IGestionAcceso {

    //Descuento de un estudiante por clase grupal
    double descuentoEstudiante= 0.5;
    //Atributos de la subclase Estudiante
    private String programaAcademico;
    private String jornadaAcademica;


    /**
     *
     * @param nombre del estudiante
     * @param apellido del estudiante
     * @param id del estudiante
     * @param telefono del estudiante
     * @param edad del estudiante
     * @param email del estudiante
     * @param programaAcademico del estudiante
     * @param jornadaAcademica del estudiante
     */
    public Estudiante(String nombre, String apellido, String id, String telefono, int edad, String email, String programaAcademico, String jornadaAcademica) {
        super(nombre, apellido, id, telefono, edad, email);
        this.programaAcademico = programaAcademico;
        this.jornadaAcademica = jornadaAcademica;
    }



    //Método para determinar si un estudiante puede acceder al Spa o a un entrenador personal según su categoría de membresía

    @Override
    public boolean puedeAccederSpaYEntrenador(Usuario usuario, CategoriaMembresia categoriaMembresia){
        boolean puedeAccederSpa = true;
        if(usuario.getCategoriaMembresia().equals("VIP")){
            puedeAccederSpa = false;
        }
        return puedeAccederSpa;
    }
    //Método para calcular el costo total de una clase grupal para un estudiante con categoría de membresía básica
    @Override
    public double calcularCostoClaseGrupal(){
        double costoClase = 20000;
        double costoTotal= costoClase*(1-descuentoEstudiante);
        return costoTotal;
    }
    //Retorna el programa académico del estudiante
    public String getProgramaAcademico() {
        return programaAcademico;
    }
    //Establece el programa académico del estudiante
    public void setProgramaAcademico(String programaAcademico) {
        this.programaAcademico = programaAcademico;
    }
    //Retorna la jornada académica del estudiante
    public String getJornadaAcademica() {
        return jornadaAcademica;
    }
    //Establece la jornada académica del estudiante
    public void setJornadaAcademica(String jornadaAcademica) {
        this.jornadaAcademica = jornadaAcademica;
    }

    //Devuelve una representación en cadena del estudiante

    @Override
    public String toString() {
        return "Estudiante{" +
                "programaAcademico='" + programaAcademico + '\'' +
                ", jornadaAcademica='" + jornadaAcademica + '\'' +
                '}';
    }
}
