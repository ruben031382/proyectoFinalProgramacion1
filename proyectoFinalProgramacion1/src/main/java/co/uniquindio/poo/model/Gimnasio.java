package co.uniquindio.poo.model;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.util.Objects;
import java.util.Scanner;

public class Gimnasio {

    //Relaciones de asociación del gimnasio
    public static Scanner scanner = new Scanner(System.in);
    public static List<Usuario> listaUsuarios = new ArrayList<>();
    public static List<Entrenador> listaEntrenadores = new ArrayList<>();
    public static List<Clase> listaClases = new ArrayList<>();
    public static List<Usuario> listaClaseYoga = new ArrayList<>();
    public static List<Usuario> listaClasePilates = new ArrayList<>();
    public static List<Usuario> listaClaseSpinning = new ArrayList<>();
    public static List<EmpleadoGimnasio>listaEmpleados = new ArrayList<>();
    public static List<Usuario> listaMembresiaBasica = new ArrayList<>();
    public static List<Usuario> listaMembresiaPremium = new ArrayList<>();
    public static List<Usuario> listaMembresiaVIP = new ArrayList<>();



    //Opciones del menú principal
    public static void main(String[] args) {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n=====Bienvenido al Gimnasio UQ fit =====");
            System.out.println("1. Acceder al menú del administrador");
            System.out.println("2. Acceder al menú de recepción");
            System.out.println("0. Salir");
            System.out.print("Ingrese la opción que desea realizar: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 1) {
                menuAdministracion();
            } else if (opcion == 2) {
                menuRecepcion();
            } else if (opcion == 0) {
                System.out.println("Saliendo del menú");
            } else {
                System.out.println("Opción inválida");
            }

        }
    }
    //Opciones del menú de administración
    public static void menuAdministracion(){
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n===== Menú de administración =====");
            System.out.println("1. Registrar entrenador");
            System.out.println("2. Validar ingreso entrenador");
            System.out.println("3. Eliminar entrendor");
            System.out.println("4. Generar reporte avanzado");
            System.out.println("0. Salir");
            System.out.print("Ingrese la opción que desea realizar: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 1) {
                registrarEntrenador();
            } else if (opcion == 2) {
                validarIngresoEntrenador();
            } else if (opcion == 3) {
                eliminarEntrenador();
            } else if (opcion == 4) {
                generarReporteAvanzado();
            } else if (opcion == 0) {
                System.out.println("Saliendo");
            } else {
                System.out.println("Opción inválida");
            }

        }
    }
    //Opciones del menú de recepción
    public static void menuRecepcion(){
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n===== Menú de recepción =====");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Asignar membresía");
            System.out.println("3. Consultar costo membresia por mes");
            System.out.println("4. Crear clase");
            System.out.println("5. Reservar clase");
            System.out.println("6. Reservar clase grupal");
            System.out.println("7. Validar ingreso");
            System.out.println("8. Generar reporte");
            System.out.println("0. Salir");
            System.out.print("Ingrese la opción que desea realizar: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 1) {
                registrarUsuario();
            } else if (opcion == 2) {
                asignarMembresia();
            } else if (opcion == 3) {
                calcularCostoMensual();
            } else if (opcion == 4) {
                crearClaseConEntrenador();
            } else if (opcion == 5) {
                reservarClase();
            }else if (opcion == 6) {
                reservarClaseGrupal();
            } else if (opcion == 7) {
                validarIngresoUsuario();
            } else if (opcion == 8) {
                generarReporte();
            } else if (opcion == 0) {
                System.out.println("Saliendo");
            } else {
                System.out.println("Opción inválida");
            }

        }

    }
    //Método que permite registrar un entrenador
    public static void registrarEntrenador() {
        System.out.print("Nombre del entrenador: ");
        String nombre = scanner.nextLine();
        System.out.print("Apellido del entrenador: ");
        String apellido = scanner.nextLine();
        System.out.print("Identificación del entrenador: ");
        String id = scanner.nextLine();
        System.out.print("Telefono: ");
        String telefono = scanner.nextLine();
        System.out.print("Especialidad: ");
        String especialidad = scanner.nextLine();
        listaEntrenadores.add(new Entrenador(nombre, apellido, id, telefono,especialidad));
        System.out.println("Entrenador registrado correctamente.");
    }
    //Método que permite eliminar un entrenador
    public static void eliminarEntrenador() {
        System.out.print("Ingrese la identificación del entrenador a eliminar: ");
        String id = scanner.nextLine().trim();

        boolean encontrado = false;
        for (int i = 0; i < listaEntrenadores.size(); i++) {
            if (Objects.equals(listaEntrenadores.get(i).getId(), id)) {
                listaEntrenadores.remove(i);
                encontrado = true;
                break;
            }
        }
        if(encontrado == false){
            System.out.println("No existe el entrenador que desea eliminar.");
        }else {
            System.out.println("Entrenador eliminado correctamente.");
        }

    }
    //Método que permite registrar un usuario en el sistema
    public static void registrarUsuario() {
        System.out.print("Nombre del usuario: ");
        String nombre = scanner.nextLine();
        System.out.print("Apellido: ");
        String apellido = scanner.nextLine();
        System.out.print("Identificación: ");
        String id = scanner.nextLine();
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();
        System.out.print("Edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        listaUsuarios.add(new Usuario(nombre, apellido, id, telefono, edad, email));
        System.out.println("Usuario registrado con éxito.");
    }
    //Método que permite asignar una membresía a un usuario
    public static void asignarMembresia() {
        LocalDate fechaInicio = LocalDate.now();
        LocalDate fechaVencimientoMensual = fechaInicio.plusMonths(1);
        LocalDate fechaVencimientoTrimestral = fechaInicio.plusMonths(3);
        LocalDate fechaVencimientoAnual = fechaInicio.plusMonths(12);

        System.out.print("Identificación del usuario: ");
        String id = scanner.nextLine();
        Usuario usuario = buscarUsuarioPorId(id);
        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }
        System.out.print("Elija la categoría de membresía que desea obtener: " + "(1: Básica/Mensual, 2: Básica/Trimestral, 3: Básica/Anual, \n" + "4: Premium/Mensual, 5: Premium/Trimestral, 6: Premium/Anual, \n" + "7: VIP/Mensual, 8: VIP/Trimestral, 9: VIP/Anual): ");


        int tipo = scanner.nextInt();
        scanner.nextLine();
        Membresia membresia = switch (tipo) {
            case 1 -> new Membresia(CategoriaMembresia.BASICA, TipoMembresia.MENSUAL, fechaInicio, fechaVencimientoMensual);
            case 2 -> new Membresia(CategoriaMembresia.BASICA, TipoMembresia.TRIMESTRAL, fechaInicio, fechaVencimientoTrimestral);
            case 3 -> new Membresia(CategoriaMembresia.BASICA, TipoMembresia.ANUAL, fechaInicio, fechaVencimientoAnual);
            case 4 -> new Membresia(CategoriaMembresia.PREMIUM, TipoMembresia.MENSUAL, fechaInicio, fechaVencimientoMensual);
            case 5 -> new Membresia(CategoriaMembresia.PREMIUM, TipoMembresia.TRIMESTRAL, fechaInicio, fechaVencimientoTrimestral);
            case 6 -> new Membresia(CategoriaMembresia.PREMIUM, TipoMembresia.ANUAL, fechaInicio, fechaVencimientoAnual);
            case 7 -> new Membresia(CategoriaMembresia.VIP, TipoMembresia.MENSUAL, fechaInicio, fechaVencimientoMensual);
            case 8 -> new Membresia(CategoriaMembresia.VIP, TipoMembresia.TRIMESTRAL, fechaInicio, fechaVencimientoTrimestral);
            case 9 -> new Membresia(CategoriaMembresia.VIP, TipoMembresia.ANUAL, fechaInicio, fechaVencimientoAnual);
            default -> null;
        };
        if (membresia != null) {
            usuario.setMembresia(membresia);
            System.out.println("La membresía ha sido asignada correctamente.");
        }
        if(tipo==1 || tipo==2 || tipo==3){
            listaMembresiaBasica.add(usuario);
        }else if(tipo==4 || tipo==5 || tipo==6){
            listaMembresiaPremium.add(usuario);
        }else if(tipo==7 || tipo==8 || tipo==9){
            listaMembresiaVIP.add(usuario);
        }

    }
    //Método que permite calcular el costo mensual que debe pagar el usuario por mes según su categoría de membresía y el tipo de ususario
    public static void calcularCostoMensual(){
        double costoTotal = 0;
        double costoMembresiaBasica = 80000;
        double costoMembresiaPremium = 100000;
        double costoMembresiaVIP = 130000;
        double descuentoEstudiante = 0.2;
        double descuentoTrabajador = 0.1;

        System.out.print("Escriba la categoría de membresía (basica/premium/vip): ");
        String categoria = scanner.nextLine().trim().toLowerCase();
        System.out.print("Tipo de usuario (estudiante/trabajador/externo): ");
        String tipoUsuario = scanner.nextLine().trim().toLowerCase();

        if (categoria.equals("basica") && tipoUsuario.equals("estudiante")) {
            costoTotal = costoMembresiaBasica * (1 - descuentoEstudiante);
        } else if (categoria.equals("premium") && tipoUsuario.equals("estudiante")) {
            costoTotal = costoMembresiaPremium * (1 - descuentoEstudiante);
        } else if (categoria.equals("vip") && tipoUsuario.equals("estudiante")) {
            costoTotal = costoMembresiaVIP * (1 - descuentoEstudiante);
        } else if (categoria.equals("basica") && tipoUsuario.equals("trabajador")) {
            costoTotal = costoMembresiaBasica * (1 - descuentoTrabajador);
        } else if (categoria.equals("premium") && tipoUsuario.equals("trabajador")) {
            costoTotal = costoMembresiaPremium * (1 - descuentoTrabajador);
        } else if (categoria.equals("vip") && tipoUsuario.equals("trabajador")) {
            costoTotal = costoMembresiaVIP * (1 - descuentoTrabajador);
        } else if (categoria.equals("basica") && tipoUsuario.equals("externo")) {
            costoTotal = costoMembresiaBasica;
        } else if (categoria.equals("premium") && tipoUsuario.equals("externo")) {
            costoTotal = costoMembresiaPremium; // corregido: usar = en lugar de +=
        } else if (categoria.equals("vip") && tipoUsuario.equals("externo")) {
            costoTotal = costoMembresiaVIP;
        } else {
            System.out.println("Categoría o tipo de usuario inválido. No se pudo calcular el costo.");
            return;
        }

        System.out.println("El costo total mensual es: " +costoTotal+"$");
    }
    //Método que permite crear una clase y asiganrle un entrenador
    public static void crearClaseConEntrenador() {
        System.out.print("Nombre de la clase: ");
        String nombre = scanner.nextLine();
        System.out.print("Horario: ");
        String horario = scanner.nextLine();
        System.out.print("Cupo máximo: ");
        int cupo = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nombre del entrenador asignado: ");
        String nombreEntrenador = scanner.nextLine();
        Entrenador entrenador = buscarEntrenadorPorNombre(nombreEntrenador);
        if (entrenador == null) {
            System.out.println("Entrenador no encontrado.");
            return;
        }
        listaClases.add(new Clase(nombre, horario, cupo, entrenador));
        System.out.println("La clase ha sido creada correctamente.");
    }
    //Método que permite reservar una clase ordinaria teniendo en cuenta el cupo máximo
    public static void reservarClase() {
        System.out.print("Identificación del usuario: ");
        String id = scanner.nextLine();
        Usuario usuario = buscarUsuarioPorId(id);
        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }
        System.out.print("Nombre de la clase: ");
        String nombreClase = scanner.nextLine();
        Clase clase = buscarClase(nombreClase);
        if (clase == null) {
            System.out.println("Clase no encontrada.");
            return;
        }
        if (clase.reservar(usuario)) {
            System.out.println("Reserva exitosa.");
        } else {
            System.out.println("No hay cupos disponibles.");
        }
    }
    //Método que permite reservar una clase grupal
    public static void reservarClaseGrupal(){
        System.out.print("Categoría del usuario: ");
        String categoria = scanner.nextLine();
        if(categoria.equalsIgnoreCase("basica")){
            System.out.print("No puede registrarse en clases grupales aún. Debe hacer un pago adicional");
            return;
        }
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n=====Clases grupales disponibles =====");
            System.out.println("1. Yoga");
            System.out.println("2. Pilates");
            System.out.println("3. Spinning");
            System.out.println("0. Salir");
            System.out.print("Elija la clase de su preferencia: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 1) {
                agregarUsuarioClaseYoga();
            } else if (opcion == 2) {
                agregarUsuarioClasePilates();
            } else if (opcion == 3) {
                agregarUsuarioClaseSpinning();
            } else if (opcion == 0) {
                System.out.println("Saliendo");
            } else {
                System.out.println("Opción inválida");
            }
        }
    }
    //Método que permite agregar un usuario a la clase de Yoga
    public static void agregarUsuarioClaseYoga() {
        System.out.print("identificación del usuario: ");
        String id = scanner.nextLine();
        listaClaseYoga.add(buscarUsuarioPorId(id));
        System.out.println("Usuario agregado correctamente.");
    }
    //Método que permite agregar un usuario a la clase Pilates
    public static void agregarUsuarioClasePilates() {
        System.out.print("identificación del usuario: ");
        String id = scanner.nextLine();
        listaClasePilates.add(buscarUsuarioPorId(id));
        System.out.println("Usuario agregado correctamente.");

    }
    //Método que permite agregar un usuario a la clase de Spinning
    public static void agregarUsuarioClaseSpinning() {
        System.out.print("identificación del usuario: ");
        String id = scanner.nextLine();
        listaClasePilates.add(buscarUsuarioPorId(id));
        System.out.println("Usuario agregado correctamente.");

    }
    //Método que permite validar el ingreso de un usuario con su número de identificación
    public static void validarIngresoUsuario() {
        System.out.print("Ingrese el número de identificación: ");
        String id = scanner.nextLine();
        Usuario usuario = buscarUsuarioPorId(id);
        if (usuario != null && usuario.getMembresia() != null && usuario.getMembresia().esActiva()) {
            System.out.println("Acceso permitido. Bienvenido " + usuario.getNombre());
        } else {
            System.out.println("Acceso denegado. Membresía inactiva o usuario no registrado.");
        }
    }
    //Método que permite validar el ingreso de un entrenador con su número de identificación
    public static void validarIngresoEntrenador() {
        System.out.print("Ingrese identificación: ");
        String id = scanner.nextLine();
        Entrenador entrenador= buscarEntrenadorPorId(id);
        if (entrenador != null && entrenador.getId() == entrenador.getId()) {
            System.out.println("Acceso permitido. Bienvenido " + entrenador.getNombre());
        } else {
            System.out.println("Acceso denegado. Entrenador no registrado.");
        }
    }
    //Método que permite que generar un reporte con información de usuarios registrados y las clases creadas
    public static void generarReporte() {
        System.out.println("Usuarios registrados: " + listaUsuarios.size());
        System.out.println("Total clases creadas: " + listaClases.size());
        System.out.println("Usuarios registrados en la clase de Yoga: " + listaClaseYoga.size());
        System.out.println("Usuarios registrados en la clase de Pilates: " + listaClasePilates.size());
        System.out.println("Usuarios registrados en la clase de Spinning: " + listaClaseSpinning.size());


    }
    //Método que permite generar un reporte de administrador con información de entrenadores registrados y número de usuarios por categoría
    public static void generarReporteAvanzado() {
        System.out.println("Entrenadores registrados: " + listaEntrenadores.size());
        System.out.println("Número de usuarios en la categoría básica: " + listaMembresiaBasica.size());
        System.out.println("Número de usuarios en la categoría premium: " + listaMembresiaPremium.size());
        System.out.println("Número de usuarios en la categoría VIP: " + listaMembresiaVIP.size());


    }
    //Método que permite encontrar un usuario con su identificación
    public static Usuario buscarUsuarioPorId(String id) {
        if (id == null) return null;
        for (Usuario u : listaUsuarios) {
            if (id.equals(u.getId())) {
                return u;
            }
        }
        return null;
    }
    //Método que permite encontrar un entrenador con su nombre
    public static Entrenador buscarEntrenadorPorNombre(String nombre) {
        if (nombre == null) return null;
        for (Entrenador e : listaEntrenadores) {
            if (nombre.equals(e.getNombre())) {
                return e;
            }
        }
        return null;
    }
    //Método que permite encontrar un entrenador con su identificación
    public static Entrenador buscarEntrenadorPorId(String id) {
        if (id == null) return null;
        for (Entrenador e : listaEntrenadores) {
            if (id.equals(e.getId())) {
                return e;
            }
        }
        return null;
    }
    //Método que permite encontrar una clase con su nombre
    public static Clase buscarClase(String nombre) {
        if (nombre == null) return null;
        for (Clase c : listaClases) {
            if (nombre.equals(c.getNombre())) {
                return c;
            }
        }
        return null;
    }
    //Método que permite agregar un empleado del gimmnasio al sistema
    public static void agregarEmpleado(EmpleadoGimnasio empleadoGimnasio) {
        listaEmpleados.add(empleadoGimnasio);
    }


}
