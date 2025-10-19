package co.edu.poli.pif.servicios;

import java.io.Serializable;
import co.edu.poli.pif.model.Consumible;
/**
 * Sub sub clase de Consumible para alimentos.
 * Agrega calorias por unidad y calculo de calorias totales.
 */
public class Alimento extends Consumible implements Serializable {
    private int kcalPorUnidad;

    /** Constructor por defecto. */
    public Alimento() {}

    /**
     * Constructor completo.
     * @param id id
     * @param nombre nombre
     * @param masaKg masa en kg
     * @param cantidad cantidad
     * @param fechaVencimiento fecha de vencimiento dd/MM/yyyy
     * @param tipoConsumible tipo de consumible
     * @param kcalPorUnidad calorias por unidad
     */
    public Alimento(int id,String nombre,double masaKg,int cantidad,String fechaVencimiento,String tipoConsumible,int kcalPorUnidad){
        super(id,nombre,masaKg,cantidad,fechaVencimiento,tipoConsumible);
        this.kcalPorUnidad=Math.max(0,kcalPorUnidad);
    }

    /** @return calorias por unidad */
    public int getKcalPorUnidad(){ return kcalPorUnidad; }
    /** @param kcalPorUnidad nuevas calorias por unidad */
    public void setKcalPorUnidad(int kcalPorUnidad){ this.kcalPorUnidad=Math.max(0,kcalPorUnidad); }

    /**
     * Calcula calorias totales en stock.
     * @return calorias no negativas
     */
    public int kcalTotales(){ return Math.max(0,getCantidad()) * Math.max(0,kcalPorUnidad); }

    /** {@inheritDoc} */
    public String listar(){
        return "Alimento - vence: " + (getFechaVencimiento()==null? "N/A": getFechaVencimiento())
                + " - kcal totales: " + kcalTotales() + " - " + getNombre();
    }
}