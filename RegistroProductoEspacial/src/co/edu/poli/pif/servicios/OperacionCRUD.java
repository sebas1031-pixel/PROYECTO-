package co.edu.poli.pif.servicios;
import co.edu.poli.pif.model.ProductoEspacial;
/**
 * Interfaz CRUD basica para gestionar productos del inventario.
 * Define create readAll readId update y delete.
 */
public interface OperacionCRUD {
    /**
     * Crea un nuevo producto en el inventario.
     * @param p producto no nulo
     * @return texto de estado
     */
    String create(ProductoEspacial p);

    /**
     * Retorna todos los productos en memoria.
     * @return arreglo no nulo
     */
    ProductoEspacial[] readAll();

    /**
     * Busca un producto por id.
     * @param id identificador
     * @return producto o null
     */
    ProductoEspacial readId(int id);

    /**
     * Reemplaza el producto con el id dado.
     * @param id id objetivo
     * @param p nuevo producto
     * @return texto de estado
     */
    String update(int id, ProductoEspacial p);

    /**
     * Elimina un producto por id.
     * @param id identificador
     * @return producto eliminado o null
     */
    ProductoEspacial delete(int id);
}