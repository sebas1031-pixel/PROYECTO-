package co.edu.poli.pif.servicios;

import co.edu.poli.pif.model.Repuesto;
import java.io.Serializable;

/**
 * Sub sub clase de Repuesto para piezas mecanicas.
 * Agrega material base y descripcion del material.
 */
public class RepuestoMecanico extends Repuesto implements Serializable {
    private String materialBase;

    /** Constructor por defecto. */
    public RepuestoMecanico() {}

    /**
     * Constructor completo.
     * @param id id
     * @param nombre nombre
     * @param masaKg masa en kg
     * @param cantidad cantidad
     * @param ndepartre numero de parte
     * @param vidautil vida util
     * @param componenteCritico indicador critico
     * @param materialBase material base
     */
    public RepuestoMecanico(int id,String nombre,double masaKg,int cantidad,int ndepartre,String vidautil,boolean componenteCritico,String materialBase){
        super(id,nombre,masaKg,cantidad,ndepartre,vidautil,componenteCritico);
        this.materialBase=materialBase;
    }

    /** @return material base */
    public String getMaterialBase(){ return materialBase; }
    /** @param materialBase nuevo material base */
    public void setMaterialBase(String materialBase){ this.materialBase=materialBase; }

    /** @return descripcion legible del material */
    public String descripcionMaterial(){ return "Material base: " + (materialBase==null? "N/A": materialBase); }

    /** {@inheritDoc} */
    public String listar(){ return "Repuesto Mecanico - " + getNombre() + " - " + descripcionMaterial(); }
}