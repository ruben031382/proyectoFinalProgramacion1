package co.uniquindio.poo.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExternoTest {

    //Prueba unitaria del método calcularCostoClaseGrupal de la clase Externo
    @Test
    public void calcularCostoClaseGrupal() {
        Externo externo = new Externo("Sofía", "Restrepo", "1010345", "3206785453", 20, "sofi@gmail.com", "contadora", "Calle 10 # 25-46");

        assertEquals(20000.0, externo.calcularCostoClaseGrupal());
    }
}