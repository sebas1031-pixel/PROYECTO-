package co.edu.poli.pif.servicios;
/**
 * Interfaz para persistencia en archivos.
 * Define metodos de serializar y deserializar.
 */
public interface OperacionArchivo {
    /**
     * Escribe el inventario en un archivo binario.
     * @param ruta ruta del archivo
     * @return texto de estado
     */
    String serializar(String ruta);

    /**
     * Carga inventario desde un archivo binario.
     * @param ruta ruta del archivo
     * @return texto de estado
     */
    String deserializar(String ruta);
}
