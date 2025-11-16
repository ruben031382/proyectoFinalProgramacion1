package co.uniquindio.poo.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class GimnasioTest {


    //Prueba unitaria para el método que permite buscar un usuario por id
    @Test
    public void buscarUsuarioPorId() {

        Usuario usuario1 = new Usuario("Ana", "Perez", "1092455", "3205678987", 25, "ana@gmail.com");
        Gimnasio.listaUsuarios.add(usuario1);
        Usuario encontrado = Gimnasio.buscarUsuarioPorId("1092455");
        assertEquals("1092455", encontrado.getId());

    }

    //Prueba unitaria para el método que permite buscar un entrenador por nombre y por id
    @Test
    public void buscarEntrenadorPorNombreYPorId() {
        Entrenador entrenador1 = new Entrenador("Carlos", "Salazar", "981349", "3157879098", "Calistenia");
        Gimnasio.listaEntrenadores.add(entrenador1);
        Entrenador encontradoPorNombre = Gimnasio.buscarEntrenadorPorNombre("Carlos");
        assertEquals("Carlos", encontradoPorNombre.getNombre());


        Entrenador encontradoPorId = Gimnasio.buscarEntrenadorPorId("981349");
        assertEquals("981349", encontradoPorId.getId());
        assertEquals("Calistenia", encontradoPorId.getEspecialidad());

    }

    //Prueba unitaria para el método que permite buscar una clase por su nombre y valida el cupo máximo
    @Test
    public void buscarClase() {
        Entrenador entrenador2 = new Entrenador("Andrea", "Rodriguez", "119876", "3105690087", "cardio");
        Gimnasio.listaEntrenadores.add(entrenador2);
        Clase clase1 = new Clase("cardio hiit", "noche", 10, entrenador2);
        Gimnasio.listaClases.add(clase1);


        Clase encontrado = Gimnasio.buscarClase("cardio hiit");
        assertEquals("cardio hiit", encontrado.getNombre());
        assertEquals(10, encontrado.getCupoMaximo());

    }
    //Prueba unitaria para el método que permite registrar un entrenador
    @Test
    public void registrarEntrenador() {

        Entrenador entrenador3 = new Entrenador("Jorge", "Lopez", "1035678", "3136765430", "Cardio hiit");
        Gimnasio.listaEntrenadores.add(entrenador3);
        assertEquals(1, Gimnasio.listaEntrenadores.size());

    }
    //Prueba unitaria para el método que invalida una edad negativa
    @Test
    public void validarEdadNegativaUsuario(){

        assertThrows(Throwable.class, ()-> new Usuario("Juan", "Ortiz", "10187876", "3203456879", -23, "juano@gmail.com"));
    }
    //Prueba unitaria para el método que invalida un correo sin @
    @Test
    public void validarEmail(){
        assertThrows(Throwable.class, ()-> new Usuario("Alejandra", "Serna", "131874099", "3204567879", 24, "alejagmail.com"));

    }
    //Prueba unitaria para el método que invalida una fecha de inicio vacía
    @Test
    public void validarFechaInicio(){
        assertThrows(Throwable.class, ()-> new Membresia (CategoriaMembresia.BASICA, TipoMembresia.MENSUAL, null, LocalDate.now()));
    }

}