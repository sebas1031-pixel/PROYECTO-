package co.edu.poli.pif.model;
import java.io.Serializable;

/**
 * Entidad Almacen con ubicacion y capacidad.
 * Permite calcular capacidad restante.
 */
public class Almacen implements Serializable {
    private int id;
    private String ubicacion;
    private int capacidad;

    /** Constructor por defecto. */
    public Almacen() {}

    /**
     * Constructor completo.
     * @param id identificador
     * @param ubicacion texto de ubicacion
     * @param capacidad capacidad en unidades
     */
    public Almacen(int id, String ubicacion, int capacidad){
        this.id=id; this.ubicacion=ubicacion; this.capacidad=capacidad;
    }

    /** @return id */
    public int getId(){ return id; }
    /** @param id nuevo id */
    public void setId(int id){ this.id=id; }
    /** @return ubicacion */
    public String getUbicacion(){ return ubicacion; }
    /** @param ubicacion nueva ubicacion */
    public void setUbicacion(String ubicacion){ this.ubicacion=ubicacion; }
    /** @return capacidad */
    public int getCapacidad(){ return capacidad; }
    /** @param capacidad nueva capacidad */
    public void setCapacidad(int capacidad){ this.capacidad=capacidad; }

    /**
     * Calcula capacidad restante.
     * @param ocupado unidades ocupadas
     * @return unidades restantes no negativas
     */
    public int capacidadRestante(int ocupado){
        return Math.max(0, capacidad - Math.max(0, ocupado));
    }

    /** @return cadena de depuracion */
    public String toString(){
        return "Almacen{id=" + id + ", ubicacion='" + ubicacion + "', capacidad=" + capacidad + "}";
    }
}