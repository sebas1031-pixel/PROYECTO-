package co.edu.poli.pif.model;
import java.io.Serializable;
/**
 * Objeto de valor Certificacion.
 * Guarda id nombre entidad emisora y fecha de emision.
 */
public class Certificacion implements Serializable {
    private int idcertificacion;
    private String nombrecertificacion;
    private EntidadEmisora entidademisora;
    private String fechaemision;

    /** Constructor por defecto. */
    public Certificacion() {}

    /**
     * Constructor completo.
     * @param idcertificacion id de certificacion
     * @param nombrecertificacion nombre de certificacion
     * @param entidademisora entidad emisora
     * @param fechaemision fecha de emision como texto
     */
    public Certificacion(int idcertificacion, String nombrecertificacion, EntidadEmisora entidademisora, String fechaemision){
        this.idcertificacion=idcertificacion; this.nombrecertificacion=nombrecertificacion;
        this.entidademisora=entidademisora; this.fechaemision=fechaemision;
    }

    /** @return id */
    public int getIdcertificacion(){ return idcertificacion; }
    /** @param idcertificacion nuevo id */
    public void setIdcertificacion(int idcertificacion){ this.idcertificacion=idcertificacion; }
    /** @return nombre de certificacion */
    public String getNombrecertificacion(){ return nombrecertificacion; }
    /** @param nombrecertificacion nuevo nombre */
    public void setNombrecertificacion(String nombrecertificacion){ this.nombrecertificacion=nombrecertificacion; }
    /** @return entidad emisora */
    public EntidadEmisora getEntidademisora(){ return entidademisora; }
    /** @param entidademisora nueva entidad emisora */
    public void setEntidademisora(EntidadEmisora entidademisora){ this.entidademisora=entidademisora; }
    /** @return fecha de emision */
    public String getFechaemision(){ return fechaemision; }
    /** @param fechaemision nueva fecha de emision */
    public void setFechaemision(String fechaemision){ this.fechaemision=fechaemision; }

    /**
     * Metodo de ejemplo segun UML.
     * @param type etiqueta
     * @return texto formateado
     */
    public String method(String type){ return "Certificacion.method(" + type + ") -> " + nombrecertificacion; }

    /** @return cadena de depuracion */
    public String toString(){
        return "Certificacion{id=" + idcertificacion + ", nombre='" + nombrecertificacion + "', entidad=" + entidademisora + ", emision='" + fechaemision + "'}";
    }
}