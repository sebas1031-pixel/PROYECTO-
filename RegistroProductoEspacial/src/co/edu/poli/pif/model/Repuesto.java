package co.edu.poli.pif.model;
import java.io.Serializable;
/**
 * Subclase de ProductoEspacial para piezas de repuesto.
 * Incluye numero de parte vida util y bandera de criticidad.
 */
public class Repuesto extends ProductoEspacial implements Serializable {
    private int ndepartre;
    private String vidautil;
    private boolean componenteCritico;

    /** Constructor por defecto. */
    public Repuesto() {}

    /**
     * Constructor completo.
     * @param id id
     * @param nombre nombre
     * @param masaKg masa en kg
     * @param cantidad cantidad
     * @param ndepartre numero de parte
     * @param vidautil descripcion de vida util
     * @param componenteCritico indicador de componente critico
     */
    public Repuesto(int id, String nombre, double masaKg, int cantidad, int ndepartre, String vidautil, boolean componenteCritico){
        super(id,nombre,TipoProducto.REPUESTO,masaKg,cantidad);
        this.ndepartre=ndepartre; this.vidautil=vidautil; this.componenteCritico=componenteCritico;
    }

    /** @return numero de parte */
    public int getNdepartre(){ return ndepartre; }
    /** @param ndepartre nuevo numero de parte */
    public void setNdepartre(int ndepartre){ this.ndepartre=ndepartre; }
    /** @return vida util */
    public String getVidautil(){ return vidautil; }
    /** @param vidautil nueva vida util */
    public void setVidautil(String vidautil){ this.vidautil=vidautil; }
    /** @return es componente critico */
    public boolean isComponenteCritico(){ return componenteCritico; }
    /** @param componenteCritico nuevo indicador critico */
    public void setComponenteCritico(boolean componenteCritico){ this.componenteCritico=componenteCritico; }

    /** @return true si la cantidad es mayor que cero */
    public boolean aptoParaInventario(){ return getCantidad() > 0; }

    /** {@inheritDoc} */
    public String listar(){ return "Repuesto - parte #" + ndepartre + " - " + getNombre(); }
}