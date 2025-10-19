package co.edu.poli.pif.model;
import java.io.Serializable;
/**
 * Categoria para clasificar productos y calcular prioridad simple.
 */
public class Categoria implements Serializable {
    private int id;
    private String nombre;

    /** Constructor por defecto. */
    public Categoria() {}

    /**
     * Constructor completo.
     * @param id identificador de categoria
     * @param nombre nombre de categoria
     */
    public Categoria(int id, String nombre){ this.id=id; this.nombre=nombre; }

    /** @return id */
    public int getId(){ return id; }

    /** @param id nuevo id */
    public void setId(int id){ this.id=id; }

    /** @return nombre */
    public String getNombre(){ return nombre; }

    /** @param nombre nuevo nombre */
    public void setNombre(String nombre){ this.nombre=nombre; }

    /**
     * Devuelve prioridad simple segun el rango del id.
     * @return 1 2 o 3
     */
    public int nivelPrioridad(){ if(id<=10) return 1; if(id<=100) return 2; return 3; }

    /** @return representacion de depuracion */
    public String toString(){ return "Categoria{id=" + id + ", nombre='" + nombre + "'}"; }
}