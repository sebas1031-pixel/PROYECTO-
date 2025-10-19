package co.edu.poli.pif.vista;
import java.util.Arrays;
import java.util.Scanner;

import co.edu.poli.pif.model.*;        // ProductoEspacial Consumible Repuesto EquipodeHerramienta
import co.edu.poli.pif.servicios.*;    // ImplementacionOperacionCRUD OperacionArchivo Alimento RepuestoMecanico EquipodeSoldadura
/**
 * Vista de consola con menú CRUD + serializar/deserializar
 * para gestionar {@link co.edu.poli.pif.model.ProductoEspacial}.
 * <p>
 * Opciones:
 * 1) Crear, 2) Listar, 3) Buscar por ID, 4) Actualizar,
 * 5) Eliminar, 6) Serializar, 7) Deserializar, 8) Salir.
 */
public class Principal {

    /** Lector de consola. */
    private static final Scanner SC = new Scanner(System.in);
    /** Servicio que implementa el CRUD + archivo binario. */
    private static final ImplementacionOperacionCRUD SVC = new ImplementacionOperacionCRUD();

    /** Crea la vista de consola (sin parámetros). */
    public Principal() {}

    /**
     * Punto de entrada de la aplicación.
     * @param args sin uso
     */
    public static void main(String[] args) {
        int op;
        do {
            menu();
            op = leerInt("Opción: ");
            switch (op) {
                case 1 -> crear();
                case 2 -> listar();
                case 3 -> buscarPorId();
                case 4 -> actualizar();
                case 5 -> eliminar();
                case 6 -> serializar();
                case 7 -> deserializar();
                case 8 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }
        } while (op != 8);
    }

    /** Imprime el menú principal. */
    private static void menu() {
        System.out.println("\n=== REGISTRO DE PRODUCTO ESPACIAL ===");
        System.out.println("1. Crear");
        System.out.println("2. Listar todos");
        System.out.println("3. Buscar por ID");
        System.out.println("4. Actualizar");
        System.out.println("5. Eliminar");
        System.out.println("6. Serializar (.dat)");
        System.out.println("7. Deserializar (.dat)");
        System.out.println("8. Salir");
    }

    /** Opción 1: crear un nuevo producto. */
    private static void crear() {
        System.out.println("\n--- Crear ---");
        System.out.println("Tipo: 1) Consumible  2) EquipodeSoldadura  3) Repuesto");
        int t = leerInt("Elija: ");
        String nombre = leerStr("Nombre: ");
        double masa = leerDouble("Masa (kg): ");
        int cant = leerInt("Cantidad: ");

        ProductoEspacial p;

        if (t == 1) {
            String fecha = leerStr("Fecha caducidad (dd/MM/yyyy o vacío): ");
            System.out.println("¿Es Alimento? 1=Sí / 0=No");
            int esAli = leerInt("> ");
            if (esAli == 1) {
                Alimento a = new Alimento();
                a.setTipo(TipoProducto.CONSUMIBLE);
                a.setNombre(nombre);
                a.setMasaKg(masa);
                a.setCantidad(cant);
                a.setFechaCaducidad(fecha);
                a.setTipoConsumible("Alimento");
                a.setKcalPorUnidad(leerInt("kcal por unidad: "));
                p = a;
            } else {
                p = new Consumible(nombre, masa, cant, fecha);
                ((Consumible) p).setTipoConsumible("General");
            }
        } else if (t == 2) {
            String tipoSold = leerStr("Tipo de soldadura (MIG/TIG/Arco): ");
            int potencia = leerInt("Potencia (W): ");
            boolean reqEnergia = leerInt("¿Requiere energía? 1=Sí / 0=No: ") == 1;
            p = new EquipodeSoldadura(nombre, masa, cant, tipoSold, potencia, reqEnergia);
        } else {
            System.out.println("¿Es Repuesto Mecánico? 1=Sí / 0=No");
            int esMec = leerInt("> ");
            if (esMec == 1) {
                RepuestoMecanico r = new RepuestoMecanico();
                r.setTipo(TipoProducto.REPUESTO);
                r.setNombre(nombre);
                r.setMasaKg(masa);
                r.setCantidad(cant);
                r.setMaterialBase(leerStr("Material base: "));
                p = r;
            } else {
                p = new Repuesto(nombre, masa, cant);
            }
        }

        System.out.println(SVC.create(p));
    }

    /** Opción 2: listar todos los productos. */
    private static void listar() {
        System.out.println("\n--- Listar ---");
        var arr = SVC.readAll();
        if (arr.length == 0) {
            System.out.println("(sin registros)");
            return;
        }
        Arrays.stream(arr).forEach(pe ->
            System.out.println(
                pe.getId() + " | " + pe.mostrarInstrucciones() + " | " + pe.listar()
            )
        );
    }

    /** Opción 3: buscar un producto por id. */
    private static void buscarPorId() {
        System.out.println("\n--- Buscar por ID ---");
        int id = leerInt("ID: ");
        var p = SVC.readId(id);
        System.out.println(p == null ? "No existe" : p);
    }

    /** Opción 4: actualizar un producto existente. */
    private static void actualizar() {
        System.out.println("\n--- Actualizar ---");
        int id = leerInt("ID a actualizar: ");
        var actual = SVC.readId(id);
        if (actual == null) {
            System.out.println("No existe ese ID");
            return;
        }

        String nombre = leerStr("Nombre (" + actual.getNombre() + "): ");
        double masa = leerDouble("Masa kg (" + actual.getMasaKg() + "): ");
        int cant = leerInt("Cantidad (" + actual.getCantidad() + "): ");

        ProductoEspacial p;

        if (actual instanceof Alimento a0) {
            Alimento a = new Alimento();
            a.setNombre(nombre.isBlank() ? a0.getNombre() : nombre);
            a.setMasaKg(masa <= 0 ? a0.getMasaKg() : masa);
            a.setCantidad(cant < 0 ? a0.getCantidad() : cant);
            a.setFechaCaducidad(leerStr("Fecha caducidad (" + a0.getFechaCaducidad() + ") nueva (vacío para dejar): ")
                    .trim());
            if (a.getFechaCaducidad() == null || a.getFechaCaducidad().isBlank()) {
                a.setFechaCaducidad(a0.getFechaCaducidad());
            }
            a.setTipoConsumible("Alimento");
            a.setKcalPorUnidad(leerInt("kcal por unidad (nuevo): "));
            p = a;

        } else if (actual instanceof Consumible c0) {
            String fecha = leerStr("Fecha caducidad (" + c0.getFechaCaducidad() + "): ");
            p = new Consumible(
                nombre.isBlank() ? c0.getNombre() : nombre,
                masa <= 0 ? c0.getMasaKg() : masa,
                cant < 0 ? c0.getCantidad() : cant,
                fecha.isBlank() ? c0.getFechaCaducidad() : fecha
            );
            ((Consumible) p).setTipoConsumible(c0.getTipoConsumible());

        } else if (actual instanceof EquipodeSoldadura e0) {
            EquipodeSoldadura e = new EquipodeSoldadura();
            e.setNombre(nombre.isBlank() ? e0.getNombre() : nombre);
            e.setMasaKg(masa <= 0 ? e0.getMasaKg() : masa);
            e.setCantidad(cant < 0 ? e0.getCantidad() : cant);
            String ts = leerStr("Tipo soldadura (" + e0.getTipoSoldadura() + ") nuevo (vacío para dejar): ");
            e.setTipoSoldadura(ts.isBlank() ? e0.getTipoSoldadura() : ts);
            int pw = leerInt("Potencia W (" + e0.getPotenciaW() + ") nueva: ");
            e.setPotenciaW(pw <= 0 ? e0.getPotenciaW() : pw);
            e.setRequiereEnergia(leerInt("¿Requiere energía? 1=Sí / 0=No: ") == 1);
            p = e;

        } else if (actual instanceof RepuestoMecanico r0) {
            RepuestoMecanico r = new RepuestoMecanico();
            r.setNombre(nombre.isBlank() ? r0.getNombre() : nombre);
            r.setMasaKg(masa <= 0 ? r0.getMasaKg() : masa);
            r.setCantidad(cant < 0 ? r0.getCantidad() : cant);
            String mat = leerStr("Material base (" + r0.getMaterialBase() + ") nuevo (vacío para dejar): ");
            r.setMaterialBase(mat.isBlank() ? r0.getMaterialBase() : mat);
            p = r;

        } else {
            Repuesto r0 = (Repuesto) actual;
            p = new Repuesto(
                nombre.isBlank() ? r0.getNombre() : nombre,
                masa <= 0 ? r0.getMasaKg() : masa,
                cant < 0 ? r0.getCantidad() : cant
            );
        }

        System.out.println(SVC.update(id, p));
    }

    /** Opción 5: eliminar producto por id. */
    private static void eliminar() {
        System.out.println("\n--- Eliminar ---");
        int id = leerInt("ID: ");
        var rem = SVC.delete(id);
        System.out.println(rem == null ? "No existe" : "Eliminado: " + rem.mostrarInstrucciones());
    }

    /** Opción 6: serializar a archivo binario. */
    private static void serializar() {
        System.out.println("\n--- Serializar ---");
        String ruta = leerStr("Ruta destino (.dat): ");
        System.out.println(SVC.serializar(ruta));
    }

    /** Opción 7: deserializar desde archivo binario. */
    private static void deserializar() {
        System.out.println("\n--- Deserializar ---");
        String ruta = leerStr("Ruta origen (.dat): ");
        System.out.println(SVC.deserializar(ruta));
    }

    // ================= Helpers de entrada =================

    /** Lee un entero desde consola. */
    private static int leerInt(String msg){
        System.out.print(msg);
        while(!SC.hasNextInt()){ System.out.print("Ingrese un entero: "); SC.next(); }
        int v = SC.nextInt(); SC.nextLine(); return v;
    }

    /** Lee un double desde consola. */
    private static double leerDouble(String msg){
        System.out.print(msg);
        while(!SC.hasNextDouble()){ System.out.print("Ingrese un número: "); SC.next(); }
        double v = SC.nextDouble(); SC.nextLine(); return v;
    }

    /** Lee una línea de texto. */
    private static String leerStr(String msg){
        System.out.print(msg);
        return SC.nextLine().trim();
    }
}