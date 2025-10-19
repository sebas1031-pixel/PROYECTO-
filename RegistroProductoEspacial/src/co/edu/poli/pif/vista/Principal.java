package co.edu.poli.pif.vista;

import java.util.Scanner;

import co.edu.poli.pif.model.*;        // ProductoEspacial Consumible Repuesto EquipodeHerramienta
import co.edu.poli.pif.servicios.*;    // ImplementacionOperacionCRUD OperacionArchivo Alimento RepuestoMecanico EquipodeSoldadura

/**
 * Clase principal con menu de consola para inventario espacial.
 * Opciones Create ReadId ReadAll Update Delete Serializar Deserializar y Salir.
 * Create permite crear objetos de subclases y subsubclases.
 * ReadId consulta un producto por ID.
 * ReadAll lista el inventario.
 * Update modifica nombre y cantidad por ID.
 * Delete elimina un producto por ID.
 * Serializar guarda el inventario en archivo binario.
 * Deserializar lee un archivo y fusiona con el inventario actual.
 */
public class Principal {

    /** Servicio CRUD principal. */
    private static final ImplementacionOperacionCRUD svc = new ImplementacionOperacionCRUD();
    /** Lector de entrada por consola. */
    private static final Scanner sc = new Scanner(System.in);

    /**
     * Punto de entrada de la aplicacion.
     * Muestra el menu.
     * Atiende opciones hasta elegir 0.
     * @param args argumentos de linea de comandos. No usado.
     */
    public static void main(String[] args) {
        String op;
        do {
            mostrarMenu();
            op = sc.nextLine().trim();
            switch (op) {
                case "1": crear(); break;          // Create
                case "2": readIdUI(); break;       // ReadId
                case "3": readAllUI(); break;      // ReadAll
                case "4": actualizar(); break;     // Update
                case "5": eliminar(); break;       // Delete
                case "6": serializar(); break;     // Serializar
                case "7": deserializar(); break;   // Deserializar
                case "0": System.out.println("Saliendo..."); break; // Salir
                default: System.out.println("Opcion invalida.");
            }
            System.out.println();
        } while (!"0".equals(op));
    }

    /** Imprime el menu principal. */
    private static void mostrarMenu() {
    	  System.out.println("===== MENU INVENTARIO =====");
    	    System.out.println("1) Create        (crear un producto del inventario segun el tipo)");
    	    System.out.println("2) ReadId        (ver los datos de un producto por su ID)");
    	    System.out.println("3) ReadAll       (listar todos los productos del inventario)");
    	    System.out.println("4) Update        (actualizar nombre y cantidad de un producto por ID)");
    	    System.out.println("5) Delete        (eliminar un producto del inventario por ID)");
    	    System.out.println("6) Serializar    (guardar el inventario actual en un archivo)");
    	    System.out.println("7) Deserializar  (cargar desde archivo y fusionar con el inventario actual)");
    	    System.out.println("0) Salir         (terminar el programa)");
    	    System.out.print("Elige: ");
    }

    // ===== Opciones CRUD e IO =====

    /**
     * Opcion Create.
     * Muestra sub menu.
     * Crea un objeto del tipo elegido.
     */
    private static void crear() {
        System.out.println("Crear producto. Elige tipo:");
        System.out.println("  1) Consumible");
        System.out.println("  2) Repuesto");
        System.out.println("  3) EquipodeHerramienta");
        System.out.println("  4) Alimento");
        System.out.println("  5) RepuestoMecanico");
        System.out.println("  6) EquipodeSoldadura");
        System.out.print("Tipo: ");
        String t = sc.nextLine().trim();

        try {
            switch (t) {
                case "1": crearConsumible(); break;
                case "2": crearRepuesto(); break;
                case "3": crearEquipoHerramienta(); break;
                case "4": crearAlimento(); break;
                case "5": crearRepuestoMecanico(); break;
                case "6": crearEquipoSoldadura(); break;
                default: System.out.println("Tipo invalido.");
            }
        } catch (Exception e) {
            System.out.println("Error al crear: " + e.getMessage());
        }
    }

    /**
     * Opcion ReadId.
     * Pide ID.
     * Muestra detalles si existe.
     */
    private static void readIdUI() {
        int id = leerInt("ID a consultar: ");
        ProductoEspacial p = svc.readId(id);
        if (p == null) {
            System.out.println("No existe un producto con ese ID");
            return;
        }
        System.out.println("Objeto: " + p);
        System.out.println("Listar(): " + p.listar());
        System.out.println("Instrucciones: " + p.mostrarInstrucciones());
        System.out.println("Verificacion: " + p.verificacionProducto(0) + " 0 OK 1 Vencido 2 Sin stock 3 Datos invalidos");
    }

    /**
     * Opcion ReadAll.
     * Lista todos los productos del inventario.
     */
    private static void readAllUI() {
        ProductoEspacial[] arr = svc.readAll();
        if (arr.length == 0) {
            System.out.println("(Inventario vacio)");
            return;
        }
        for (ProductoEspacial p : arr) {
            System.out.println(" - " + p.mostrarInstrucciones() + " | " + p.listar());
        }
    }

    /**
     * Opcion Update.
     * Modifica nombre y cantidad por ID.
     * Mantiene demas campos.
     */
    private static void actualizar() {
        int id = leerInt("ID a actualizar: ");
        ProductoEspacial actual = svc.readId(id);
        if (actual == null) {
            System.out.println("No existe un producto con ese ID");
            return;
        }
        System.out.println("Actual: " + actual.mostrarInstrucciones());
        String nombre = leerStr("Nuevo nombre. Enter para dejar igual: ");
        String cantStr = leerStr("Nueva cantidad. Enter para dejar igual: ");

        if (!nombre.isBlank()) actual.setNombre(nombre);
        if (!cantStr.isBlank()) {
            try {
                int c = Integer.parseInt(cantStr);
                actual.setCantidad(Math.max(0, c));
            } catch (NumberFormatException e) {
                System.out.println("Cantidad invalida. Se deja igual.");
            }
        }
        System.out.println(svc.update(id, actual));
    }

    /**
     * Opcion Delete.
     * Elimina un producto por ID.
     */
    private static void eliminar() {
        int id = leerInt("ID a eliminar: ");
        ProductoEspacial del = svc.delete(id);
        System.out.println(del == null ? "No existia ese ID" : "Eliminado: " + del.getNombre());
    }

    /**
     * Opcion Serializar.
     * Guarda inventario a archivo binario.
     */
    private static void serializar() {
        String ruta = leerStr("Ruta archivo. Ejemplo productos.dat: ");
        OperacionArchivo arch = svc;
        System.out.println(arch.serializar(ruta));
    }

    /**
     * Opcion Deserializar.
     * Carga archivo binario y fusiona con inventario actual.
     */
    private static void deserializar() {
        String ruta = leerStr("Ruta archivo. Ejemplo productos.dat: ");
        ImplementacionOperacionCRUD cargado = new ImplementacionOperacionCRUD();
        System.out.println(cargado.deserializar(ruta));
        for (ProductoEspacial p : cargado.readAll()) {
            System.out.println(svc.create(p));
        }
        System.out.println("Inventario fusionado.");
    }

    // ===== Constructores de objetos =====

    /** Crea un objeto de tipo Consumible. */
    private static void crearConsumible() {
        int id = leerInt("ID: ");
        String nombre = leerStr("Nombre: ");
        double masa = leerDouble("Masa kg: ");
        int cant = leerInt("Cantidad: ");
        String fecha = leerStr("Fecha venc dd MM yyyy con slash: ");
        String tipo = leerStr("Tipo consumible: ");
        ProductoEspacial obj = new Consumible(id, nombre, masa, cant, fecha, tipo);
        System.out.println(svc.create(obj));
    }

    /** Crea un objeto de tipo Repuesto. */
    private static void crearRepuesto() {
        int id = leerInt("ID: ");
        String nombre = leerStr("Nombre: ");
        double masa = leerDouble("Masa kg: ");
        int cant = leerInt("Cantidad: ");
        int parte = leerInt("Numero de parte: ");
        String vida = leerStr("Vida util: ");
        boolean crit = leerBool("Componente critico s o n: ");
        ProductoEspacial obj = new Repuesto(id, nombre, masa, cant, parte, vida, crit);
        System.out.println(svc.create(obj));
    }

    /** Crea un objeto de tipo EquipodeHerramienta. */
    private static void crearEquipoHerramienta() {
        int id = leerInt("ID: ");
        String nombre = leerStr("Nombre: ");
        double masa = leerDouble("Masa kg: ");
        int cant = leerInt("Cantidad: ");
        double desgaste = leerDouble("Nivel desgaste 0 a 1: ");
        boolean energia = leerBool("Requiere energia s o n: ");
        ProductoEspacial obj = new EquipodeHerramienta(id, nombre, masa, cant, desgaste, energia);
        System.out.println(svc.create(obj));
    }

    /** Crea un objeto de tipo Alimento. Sub sub clase de Consumible. */
    private static void crearAlimento() {
        int id = leerInt("ID: ");
        String nombre = leerStr("Nombre: ");
        double masa = leerDouble("Masa kg: ");
        int cant = leerInt("Cantidad: ");
        String fecha = leerStr("Fecha venc dd MM yyyy con slash: ");
        String tipo = leerStr("Tipo consumible: ");
        int kcal = leerInt("Kcal por unidad: ");
        ProductoEspacial obj = new Alimento(id, nombre, masa, cant, fecha, tipo, kcal);
        System.out.println(svc.create(obj));
    }

    /** Crea un objeto de tipo RepuestoMecanico. Sub sub clase de Repuesto. */
    private static void crearRepuestoMecanico() {
        int id = leerInt("ID: ");
        String nombre = leerStr("Nombre: ");
        double masa = leerDouble("Masa kg: ");
        int cant = leerInt("Cantidad: ");
        int parte = leerInt("Numero de parte: ");
        String vida = leerStr("Vida util: ");
        boolean crit = leerBool("Componente critico s o n: ");
        String material = leerStr("Material base: ");
        ProductoEspacial obj = new RepuestoMecanico(id, nombre, masa, cant, parte, vida, crit, material);
        System.out.println(svc.create(obj));
    }

    /** Crea un objeto de tipo EquipodeSoldadura. Sub sub clase de EquipodeHerramienta. */
    private static void crearEquipoSoldadura() {
        int id = leerInt("ID: ");
        String nombre = leerStr("Nombre: ");
        double masa = leerDouble("Masa kg: ");
        int cant = leerInt("Cantidad: ");
        double desgaste = leerDouble("Nivel desgaste 0 a 1: ");
        boolean energia = leerBool("Requiere energia s o n: ");
        String tipo = leerStr("Tipo de soldadura: ");
        int potencia = leerInt("Potencia W: ");
        ProductoEspacial obj = new EquipodeSoldadura(id, nombre, masa, cant, desgaste, energia, tipo, potencia);
        System.out.println(svc.create(obj));
    }

    // ===== Entradas seguras =====

    /**
     * Lee un entero con validacion.
     * @param prompt texto a mostrar
     * @return entero valido
     */
    private static int leerInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try { return Integer.parseInt(s); }
            catch (NumberFormatException e) { System.out.println("Numero invalido."); }
        }
    }

    /**
     * Lee un double con validacion.
     * Usa punto decimal.
     * @param prompt texto a mostrar
     * @return double valido
     */
    private static double leerDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try { return Double.parseDouble(s); }
            catch (NumberFormatException e) { System.out.println("Numero invalido."); }
        }
    }

    /**
     * Lee una cadena de texto.
     * @param prompt texto a mostrar
     * @return cadena ingresada
     */
    private static String leerStr(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    /**
     * Lee un booleano con s o n.
     * @param prompt texto a mostrar
     * @return true o false segun respuesta
     */
    private static boolean leerBool(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim().toLowerCase();
            if (s.equals("s") || s.equals("si")) return true;
            if (s.equals("n") || s.equals("no")) return false;
            System.out.println("Responde s o n.");
        }
    }
}