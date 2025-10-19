package co.edu.poli.pif.model;
import java.io.Serializable;
/**
 * Componente basico para ingredientes.
 * Incluye nombre cantidad y unidad de medicion.
 */
public class ComponenteBase implements Serializable {
    private String nombre;
    private int cantidad;
    private String unidadmedicion;

    /** Constructor por defecto. */
    public ComponenteBase() {}

    /**
     * Constructor completo.
     * @param nombre nombre del componente
     * @param cantidad cantidad
     * @param unidadmedicion unidad de medicion
     */
    public ComponenteBase(String nombre, int cantidad, String unidadmedicion){
        this.nombre=nombre; this.cantidad=cantidad; this.unidadmedicion=unidadmedicion;
    }

    /** @return nombre */
    public String getNombre(){ return nombre; }
    /** @param nombre nuevo nombre */
    public void setNombre(String nombre){ this.nombre=nombre; }
    /** @return cantidad */
    public int getCantidad(){ return cantidad; }
    /** @param cantidad nueva cantidad */
    public void setCantidad(int cantidad){ this.cantidad=cantidad; }
    /** @return unidad de medicion */
    public String getUnidadmedicion(){ return unidadmedicion; }
    /** @param unidadmedicion nueva unidad de medicion */
    public void setUnidadmedicion(String unidadmedicion){ this.unidadmedicion=unidadmedicion; }

    /** @return etiqueta corta legible */
    public String etiquetaComponente(){ return nombre + " (" + cantidad + " " + unidadmedicion + ")"; }

    /** @return cadena de depuracion */
    public String toString(){
        return "ComponenteBase{nombre='" + nombre + "', cantidad=" + cantidad + ", unidad='" + unidadmedicion + "'}";
    }
}