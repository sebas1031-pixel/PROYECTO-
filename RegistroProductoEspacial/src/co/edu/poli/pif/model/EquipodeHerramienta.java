package co.edu.poli.pif.model;
import java.io.Serializable;
/**
 * Subclase de ProductoEspacial para equipos y herramientas.
 * Controla nivel de desgaste y si requiere energia.
 */
public class EquipodeHerramienta extends ProductoEspacial implements Serializable {
    private double nivelDesgaste;
    private boolean requiereEnergia;

    /** Constructor por defecto. */
    public EquipodeHerramienta() {}

    /**
     * Constructor completo.
     * @param id id
     * @param nombre nombre
     * @param masaKg masa en kg
     * @param cantidad cantidad
     * @param nivelDesgaste nivel de desgaste 0..1
     * @param requiereEnergia true si requiere energia
     */
    public EquipodeHerramienta(int id,String nombre,double masaKg,int cantidad,double nivelDesgaste,boolean requiereEnergia){
        super(id,nombre,TipoProducto.EQUIPO_HERRAMIENTA,masaKg,cantidad);
        setNivelDesgaste(nivelDesgaste); this.requiereEnergia=requiereEnergia;
    }

    /** @return nivel de desgaste 0..1 */
    public double getNivelDesgaste(){ return nivelDesgaste; }
    /** @param nivelDesgaste nuevo nivel 0..1 */
    public void setNivelDesgaste(double nivelDesgaste){ this.nivelDesgaste=Math.max(0,Math.min(1,nivelDesgaste)); }
    /** @return true si requiere energia */
    public boolean isRequiereEnergia(){ return requiereEnergia; }
    /** @param requiereEnergia nuevo indicador de energia */
    public void setRequiereEnergia(boolean requiereEnergia){ this.requiereEnergia=requiereEnergia; }

    /**
     * Devuelve etiqueta de seguridad segun estado.
     * @return texto con energia y advertencia de mantenimiento
     */
    public String etiquetaSeguridad(){
        String energia = requiereEnergia? "Requiere energia" : "Manual";
        String m = (nivelDesgaste>=0.7)? " - Atencion requiere mantenimiento" : "";
        return energia + m;
    }

    /** {@inheritDoc} */
    public String listar(){ return "EquipoHerramienta - " + getNombre() + " - " + etiquetaSeguridad(); }
}