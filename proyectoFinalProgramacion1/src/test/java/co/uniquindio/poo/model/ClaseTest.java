package co.uniquindio.poo.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
/**
 * Pruebas unitarias para la clase Clase:
 * - cantidadUsuariosClase()
 * - reservar(Usuario)
 *
 * Estas pruebas asumen que las clases Usuario y Entrenador tienen los constructores:
 *  - new Usuario(nombre, apellido, id, telefono, edad, email)
 *  - new Entrenador(nombre, apellido, id, telefono, especialidad)
 *
 * Y que la clase Clase tiene el constructor ya mostrado por el usuario:
 *  - new Clase(nombre, horario, cupoMaximo, entrenador)
 */


class ClaseTest {

    private Entrenador entrenador;
    private Clase claseCupoMax5;
    private Clase claseCupoMax2;

    @BeforeEach
    public void crearEntrenadorYClases() {
        entrenador = new Entrenador("Daniela", "Arango", "109456", "3208906512", "Ejercicio funcional");
        claseCupoMax5 = new Clase("bandas elesticas", "Mañana", 5, entrenador);
        claseCupoMax2 = new Clase("calistenia", "Nocturna", 2, entrenador);
    }

    //Prueba unitaria para el método que determina la cantidad de usuarios en una clase
    @Test
    public void cantidadUsuariosClase() {

        Usuario usuario1 = new Usuario("Ana", "Perez", "1102376", "3149075411", 25, "ana@gmail.com");
        claseCupoMax5.agregarUsuarioClase(usuario1);
        assertEquals(1, claseCupoMax5.cantidadUsuariosClase());

        Usuario usuario2 = new Usuario("Luis", "Garcia", "9734509", "3007865119", 30, "luis@hotmail.com");
        claseCupoMax5.agregarUsuarioClase(usuario2);
        assertEquals(2, claseCupoMax5.cantidadUsuariosClase());
    }

    //Prueba unitaria para el método que permite hacer una reserva de una clase según el cupo máximo
    @Test
    public void reservar() {
        Usuario usuario3 = new Usuario("Miguel", "Cruz", "9835678", "3129074563", 28, "migue@gmail.com");
        Usuario usuario4 = new Usuario("Lucía", "Martínez", "10067543", "3130782280", 24, "lucia@hotmail.com");
        Usuario usuario5 = new Usuario("Carlos", "Lopez", "94465897", "3207341193", 35, "carlos@hotmail.com");

        assertTrue(claseCupoMax2.reservar(usuario3));
        assertEquals(1, claseCupoMax2.cantidadUsuariosClase());

        assertTrue(claseCupoMax2.reservar(usuario4));
        assertEquals(2, claseCupoMax2.cantidadUsuariosClase());

        assertFalse(claseCupoMax2.reservar(usuario5), "La reserva 3 debe fallar porque la clase está llena");
        assertEquals(2, claseCupoMax2.cantidadUsuariosClase(), "Cantidad debe permanecer en 2 después de intento fallido");
    }

}