package co.uniquindio.poo.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TrabajadorUQTest {

    //Prueba unitaria del método calcularCostoClaseGrupal de la clase Trabajador UQ
    @Test
    public void calcularCostoClaseGrupal() {
        TrabajadorUQ trabajadorUQ1 = new TrabajadorUQ("Diego", "Luna", "1010345", "3206785453", 28, "diego@gmail.com", "correspondencia", "Colsanitas");

        assertEquals(16000.0, trabajadorUQ1.calcularCostoClaseGrupal());
    }
}