package co.edu.poli.pif.model;
import java.io.Serializable;

/**
 * Entidad emisora de certificaciones.
 * Guarda identificador nombre pais y anio de fundacion.
 */
public class EntidadEmisora implements Serializable {
    private int id;
    private String nombre;
    private Pais pais;
    private int aniofundacion;

    /** Constructor por defecto. */
    public EntidadEmisora() {}

    /**
     * Constructor completo.
     * @param id identificador
     * @param nombre nombre de la entidad
     * @param pais pais de la entidad
     * @param aniofundacion anio de fundacion
     */
    public EntidadEmisora(int id, String nombre, Pais pais, int aniofundacion){
        this.id=id; this.nombre=nombre; this.pais=pais; this.aniofundacion=aniofundacion;
    }

    /** @return id */
    public int getId(){ return id; }
    /** @param id nuevo id */
    public void setId(int id){ this.id=id; }
    /** @return nombre */
    public String getNombre(){ return nombre; }
    /** @param nombre nuevo nombre */
    public void setNombre(String nombre){ this.nombre=nombre; }
    /** @return pais */
    public Pais getPais(){ return pais; }
    /** @param pais nuevo pais */
    public void setPais(Pais pais){ this.pais=pais; }
    /** @return anio de fundacion */
    public int getAniofundacion(){ return aniofundacion; }
    /** @param aniofundacion nuevo anio de fundacion */
    public void setAniofundacion(int aniofundacion){ this.aniofundacion=aniofundacion; }

    /**
     * Calcula la antiguedad de la entidad.
     * @param anioActual anio actual
     * @return edad no negativa
     */
    public int antiguedad(int anioActual){
        return Math.max(0, anioActual - aniofundacion);
    }

    /** @return cadena de depuracion */
    public String toString(){
        return "EntidadEmisora{id=" + id + ", nombre='" + nombre + "', pais=" + pais + ", fundacion=" + aniofundacion + "}";
    }
}