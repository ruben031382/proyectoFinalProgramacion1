package co.uniquindio.poo.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Membresia {

    //Atributos de la clase Membresia

    private TipoMembresia tipoMembresia;
    private CategoriaMembresia categoriaMembresia;
    private double costoBase;
    private LocalDate fechaInicio;
    private LocalDate fechaVencimiento;
    private boolean activa;
    //Relaciones de agregación
    private List<Usuario> listaUsuariosMembresia;


    /**
     * Constructor de la clase Membresía
     * @param categoriaMembresia
     * @param fechaInicio de la membresia
     */
    public Membresia(CategoriaMembresia categoriaMembresia, TipoMembresia tipoMembresia, LocalDate fechaInicio,LocalDate fechaVencimiento) {
        assert fechaInicio != null;
        this.categoriaMembresia = categoriaMembresia;
        this.tipoMembresia = tipoMembresia;
        this.costoBase = costoBase;
        this.fechaInicio = fechaInicio;
        this.fechaVencimiento = fechaVencimiento;
        this.activa = true;
        this.listaUsuariosMembresia = new ArrayList<>();
        this.costoBase = costoBase;
    }

    //Método para determinar si una membresia es activa
    public boolean esActiva() {
        return activa;
    }

    //Retorna el tipo de la membresia
    public TipoMembresia getTipoMembresia() {
        return tipoMembresia;
    }
    //Establece el tipo de la membresia
    public void setTipoMembresia(TipoMembresia tipoMembresia) {
        this.tipoMembresia = tipoMembresia;
    }
    //Retorna la categoría de la membresia
    public CategoriaMembresia getCategoriaMembresia() {
        return categoriaMembresia;
    }
    //Establece la categoría de la membresia
    public void setCategoriaMembresia(CategoriaMembresia categoriaMembresia) {
        this.categoriaMembresia = categoriaMembresia;
    }
    //Retorna el costo base de la membresia
    public double getCostoBase() {
        return costoBase;
    }
    //Establece el costo base de la membresia
    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }
    //Retorna la fecha de inicio de la membresia
    public LocalDate getFechaInicio() {
        return fechaInicio;
    }
    //Establece la fecha de inicio de la membresia
    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }//Retorna la fecha de vencimiento de la membresia
    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }
    //Establece la fecha de vencimiento de la membresia
    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
    //Establece si la membresia es activa
    public void setActiva(boolean activa) {
        this.activa = activa;
    }
    //Retorna la lista de usuarios de la membresia
    public List<Usuario> getListaUsuariosMembresia() {
        return listaUsuariosMembresia;
    }
    //Establece la lista de usuarios de la membresia
    public void setListaUsuariosMembresia(List<Usuario> listaUsuariosMembresia) {
        this.listaUsuariosMembresia = listaUsuariosMembresia;
    }
    public double getCostoBaseMembresia() {
        return costoBase;
    }
    public void setCostoBaseMembresia(double costoBaseMembresia) {
        this.costoBase = costoBaseMembresia;
    }

    //Devuelve una representación en cadena de la membresía
    @Override
    public String toString() {
        return "Membresia{" +
                "tipoMembresia=" + tipoMembresia +
                ", categoriaMembresia=" + categoriaMembresia +
                ", costoBase=" + costoBase +
                ", fechaInicio=" + fechaInicio +
                ", fechaVencimiento=" + fechaVencimiento +
                ", activa=" + activa +
                ", listaUsuariosMembresia=" + listaUsuariosMembresia +
                '}';
    }
}
