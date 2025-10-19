package co.edu.poli.pif.model;
import java.io.Serializable;
/**
 * Objeto de valor Pais.
 * Almacena codigo ciudad e idioma principales.
 */
public class Pais implements Serializable {
    private String codigo;
    private String ciudad;
    private String idioma;

    /** Constructor por defecto. */
    public Pais() {}

    /**
     * Constructor completo.
     * @param codigo codigo de pais
     * @param ciudad ciudad principal
     * @param idioma idioma principal
     */
    public Pais(String codigo, String ciudad, String idioma){
        this.codigo=codigo; this.ciudad=ciudad; this.idioma=idioma;
    }

    /** @return codigo de pais */
    public String getCodigo(){ return codigo; }
    /** @param codigo nuevo codigo de pais */
    public void setCodigo(String codigo){ this.codigo=codigo; }
    /** @return ciudad */
    public String getCiudad(){ return ciudad; }
    /** @param ciudad nueva ciudad */
    public void setCiudad(String ciudad){ this.ciudad=ciudad; }
    /** @return idioma */
    public String getIdioma(){ return idioma; }
    /** @param idioma nuevo idioma */
    public void setIdioma(String idioma){ this.idioma=idioma; }

    /**
     * Metodo de ejemplo segun UML.
     * @param type etiqueta arbitraria
     * @return descripcion formateada
     */
    public String method(String type){
        return "Pais.method(" + type + ") -> " + codigo + "-" + ciudad + "-" + idioma;
    }

    /** @return cadena de depuracion */
    public String toString(){
        return "Pais{codigo='" + codigo + "', ciudad='" + ciudad + "', idioma='" + idioma + "'}";
    }
}