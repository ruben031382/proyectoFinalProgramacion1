package co.uniquindio.poo.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EstudianteTest {

    //Prueba unitaria del método calcularCostoClaseGrupal de la clase Estudiante
    @Test
    public void calcularCostoClaseGrupal() {
        Estudiante estudiante1 = new Estudiante("Johana", "Marín", "1021876", "3203456779", 23, "joa@gmail.com", "Biología", "Diurna");

        assertEquals(10000.0, estudiante1.calcularCostoClaseGrupal());
    }

}