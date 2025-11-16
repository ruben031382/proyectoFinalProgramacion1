package co.uniquindio.poo.model;

public interface IGestionAcceso {

    //Métodos de la gestión de acceso al spa y costos de clases grupales.
    boolean puedeAccederSpaYEntrenador(Usuario usuario, CategoriaMembresia categoriaMembresia);

    double calcularCostoClaseGrupal();

}
