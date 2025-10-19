package co.edu.poli.pif.model;
import java.io.Serializable; 
import java.util.*;
/**
 * Ingrediente compuesto por varios componentes basicos.
 * Mantiene id nombre cantidad unidad y lista de componentes.
 */
public class Ingrediente implements Serializable {
    private int id;
    private String nombre;
    private int cantidad;
    private String unidadmedida;
    private List<ComponenteBase> componentes = new ArrayList<>();

    /** Constructor por defecto. */
    public Ingrediente() {}

    /**
     * Constructor completo.
     * @param id identificador
     * @param nombre nombre
     * @param cantidad cantidad
     * @param unidadmedida unidad de medida
     */
    public Ingrediente(int id, String nombre, int cantidad, String unidadmedida){
        this.id=id; this.nombre=nombre; this.cantidad=cantidad; this.unidadmedida=unidadmedida;
    }

    /** @return id */
    public int getId(){ return id; }
    /** @param id nuevo id */
    public void setId(int id){ this.id=id; }
    /** @return nombre */
    public String getNombre(){ return nombre; }
    /** @param nombre nuevo nombre */
    public void setNombre(String nombre){ this.nombre=nombre; }
    /** @return cantidad */
    public int getCantidad(){ return cantidad; }
    /** @param cantidad nueva cantidad */
    public void setCantidad(int cantidad){ this.cantidad=cantidad; }
    /** @return unidad de medida */
    public String getUnidadmedida(){ return unidadmedida; }
    /** @param unidadmedida nueva unidad de medida */
    public void setUnidadmedida(String unidadmedida){ this.unidadmedida=unidadmedida; }
    /** @return lista modificable de componentes */
    public List<ComponenteBase> getComponentes(){ return componentes; }

    /**
     * Agrega un componente no nulo a la lista.
     * @param c componente a agregar
     */
    public void addComponente(ComponenteBase c){ if(c!=null) componentes.add(c); }

    /**
     * Convierte cantidad a otra unidad usando factor.
     * @param unidadDestino nombre de unidad destino
     * @param factor factor multiplicativo
     * @return cantidad convertida
     */
    public double cantidadEnUnidad(String unidadDestino, double factor){
        return Math.max(0, cantidad * factor);
    }

    /** @return cadena de depuracion */
    public String toString(){
        return "Ingrediente{id=" + id + ", nombre='" + nombre + "', cantidad=" + cantidad + " " + unidadmedida + ", componentes=" + componentes + "}";
    }
}