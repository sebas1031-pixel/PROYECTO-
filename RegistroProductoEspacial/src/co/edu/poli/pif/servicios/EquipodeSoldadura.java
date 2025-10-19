package co.edu.poli.pif.servicios;

import co.edu.poli.pif.model.EquipodeHerramienta;
import java.io.Serializable;

/**
 * Sub sub clase de EquipodeHerramienta para equipos de soldadura.
 * Agrega tipo de soldadura y potencia y metodos de energia y desgaste.
 */
public class EquipodeSoldadura extends EquipodeHerramienta implements Serializable {
    private String tipoSoldadura;
    private int potenciaW;

    /** Constructor por defecto. */
    public EquipodeSoldadura() {}

    /**
     * Constructor completo.
     * @param id id
     * @param nombre nombre
     * @param masaKg masa en kg
     * @param cantidad cantidad
     * @param nivelDesgaste nivel de desgaste 0..1
     * @param requiereEnergia indicador de energia
     * @param tipoSoldadura tipo de soldadura
     * @param potenciaW potencia en vatios
     */
    public EquipodeSoldadura(int id,String nombre,double masaKg,int cantidad,double nivelDesgaste,boolean requiereEnergia,String tipoSoldadura,int potenciaW){
        super(id,nombre,masaKg,cantidad,nivelDesgaste,requiereEnergia);
        this.tipoSoldadura=tipoSoldadura; this.potenciaW=Math.max(0,potenciaW);
    }

    /** @return tipo de soldadura */
    public String getTipoSoldadura(){ return tipoSoldadura; }
    /** @param tipoSoldadura nuevo tipo de soldadura */
    public void setTipoSoldadura(String tipoSoldadura){ this.tipoSoldadura=tipoSoldadura; }
    /** @return potencia en vatios */
    public int getPotenciaW(){ return potenciaW; }
    /** @param potenciaW nueva potencia en vatios */
    public void setPotenciaW(int potenciaW){ this.potenciaW=Math.max(0,potenciaW); }

    /** Estimacion de consumo energetico en kWh. */
    public double consumoEnergetico(double horas){ return Math.max(0,horas) * potenciaW / 1000.0; }

    /** Estimacion de aumento de desgaste con tope en 1.0. */
    public double estimarDesgaste(double horas){
        double inc = Math.max(0,horas) * 0.02;
        setNivelDesgaste(Math.min(1.0, getNivelDesgaste() + inc));
        return getNivelDesgaste();
    }

    /** {@inheritDoc} */
    public String listar(){ return "Equipo de Soldadura - " + getNombre() + " (" + (tipoSoldadura==null? "N/A": tipoSoldadura) + ", " + potenciaW + "W)"; }
}