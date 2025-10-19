package co.edu.poli.pif.model;
import java.io.Serializable;
/**
 * Subclase de ProductoEspacial para bienes consumibles.
 * Maneja fecha de vencimiento y tipo de consumible.
 */
public class Consumible extends ProductoEspacial implements Serializable {
    private String fechaVencimiento;
    private String tipoConsumible;

    /** Constructor por defecto. */
    public Consumible() {}

    /**
     * Constructor completo.
     * @param id id
     * @param nombre nombre
     * @param masaKg masa en kg
     * @param cantidad cantidad
     * @param fechaVencimiento fecha dd/MM/yyyy
     * @param tipoConsumible tipo de consumible
     */
    public Consumible(int id,String nombre,double masaKg,int cantidad,String fechaVencimiento,String tipoConsumible){
        super(id,nombre,TipoProducto.CONSUMIBLE,masaKg,cantidad);
        this.fechaVencimiento=fechaVencimiento; this.tipoConsumible=tipoConsumible; setFechaCaducidad(fechaVencimiento);
    }

    /** @return texto de fecha de vencimiento */
    public String getFechaVencimiento(){ return fechaVencimiento; }

    /** @param fechaVencimiento nueva fecha de vencimiento */
    public void setFechaVencimiento(String fechaVencimiento){
        this.fechaVencimiento=fechaVencimiento; setFechaCaducidad(fechaVencimiento);
    }

    /** @return tipo de consumible */
    public String getTipoConsumible(){ return tipoConsumible; }
    /** @param tipoConsumible nuevo tipo */
    public void setTipoConsumible(String tipoConsumible){ this.tipoConsumible=tipoConsumible; }

    /**
     * Calcula dias restantes para vencer.
     * @return dias restantes no negativos
     */
    public int diasParaVencer(){
        java.util.Date f = parseFecha(fechaVencimiento); if(f==null) return 0;
        long diff=f.getTime()-new java.util.Date().getTime(); return (int)Math.max(0, Math.ceil(diff/86_400_000.0));
    }

    /** {@inheritDoc} */
    public String listar(){ return "Consumible - vence: " + (fechaVencimiento==null? "N/A": fechaVencimiento) + " - " + getNombre(); }
}