package co.edu.poli.pif.model;
import java.io.Serializable;
/**
 * Entidad Fabricante con nombre nit telefono y pais.
 * Ofrece etiqueta corta para vistas.
 */
public class Fabricante implements Serializable {
    private String nombre;
    private int nit;
    private String ndetelefono;
    private Pais pais;

    /** Constructor por defecto. */
    public Fabricante() {}

    /**
     * Constructor completo.
     * @param nombre nombre del fabricante
     * @param nit identificador tributario
     * @param ndetelefono numero de telefono
     * @param pais pais del fabricante
     */
    public Fabricante(String nombre, int nit, String ndetelefono, Pais pais){
        this.nombre=nombre; this.nit=nit; this.ndetelefono=ndetelefono; this.pais=pais;
    }

    /** @return nombre */
    public String getNombre(){ return nombre; }
    /** @param nombre nuevo nombre */
    public void setNombre(String nombre){ this.nombre=nombre; }
    /** @return nit */
    public int getNit(){ return nit; }
    /** @param nit nuevo nit */
    public void setNit(int nit){ this.nit=nit; }
    /** @return telefono */
    public String getNdetelefono(){ return ndetelefono; }
    /** @param ndetelefono nuevo telefono */
    public void setNdetelefono(String ndetelefono){ this.ndetelefono=ndetelefono; }
    /** @return pais */
    public Pais getPais(){ return pais; }
    /** @param pais nuevo pais */
    public void setPais(Pais pais){ this.pais=pais; }

    /** @return etiqueta legible del fabricante */
    public String etiquetaFabricante(){
        return nombre + " (NIT " + nit + ", " + (pais!=null?pais.getCodigo():"N/A") + ")";
    }

    /** @return cadena de depuracion */
    public String toString(){
        return "Fabricante{nombre='" + nombre + "', nit=" + nit + ", tel='" + ndetelefono + "', pais=" + pais + "}";
    }
}