package co.edu.poli.pif.model;
import java.io.Serializable; import java.text.*; import java.util.*;
/**
 * Clase base abstracta para todos los productos del inventario.
 * Centraliza campos comunes reglas de verificacion y metodos de utilidad.
 */
public abstract class ProductoEspacial implements Serializable {
    private int id;
    private Fabricante fabricante;
    private Ingrediente ingrediente;
    private String nombre;
    private TipoProducto tipo;
    private double masaKg;
    private Categoria categoria;
    private int cantidad;
    private Certificacion certificacion;
    private String estado;
    private String fechaCaducidad;
    private Almacen almacen;

    /** Constructor por defecto. */
    public ProductoEspacial() {}

    /**
     * Constructor minimo con identidad y masa.
     * @param id id del producto
     * @param nombre nombre del producto
     * @param tipo tipo de producto
     * @param masaKg masa en kilogramos
     * @param cantidad unidades en inventario
     */
    public ProductoEspacial(int id, String nombre, TipoProducto tipo, double masaKg, int cantidad){
        this.id=id; this.nombre=nombre; this.tipo=tipo; this.masaKg=Math.max(0,masaKg); this.cantidad=Math.max(0,cantidad);
    }

    /** @return id */
    public int getId(){ return id; }
    /** @param id nuevo id */
    public void setId(int id){ this.id=id; }
    /** @return fabricante */
    public Fabricante getFabricante(){ return fabricante; }
    /** @param fabricante nuevo fabricante */
    public void setFabricante(Fabricante fabricante){ this.fabricante=fabricante; }
    /** @return ingrediente */
    public Ingrediente getIngrediente(){ return ingrediente; }
    /** @param ingrediente nuevo ingrediente */
    public void setIngrediente(Ingrediente ingrediente){ this.ingrediente=ingrediente; }
    /** @return nombre */
    public String getNombre(){ return nombre; }
    /** @param nombre nuevo nombre */
    public void setNombre(String nombre){ this.nombre=nombre; }
    /** @return tipo de producto */
    public TipoProducto getTipo(){ return tipo; }
    /** @param tipo nuevo tipo */
    public void setTipo(TipoProducto tipo){ this.tipo=tipo; }
    /** @return masa en kg */
    public double getMasaKg(){ return masaKg; }
    /** @param masaKg nueva masa */
    public void setMasaKg(double masaKg){ this.masaKg=Math.max(0,masaKg); }
    /** @return categoria */
    public Categoria getCategoria(){ return categoria; }
    /** @param categoria nueva categoria */
    public void setCategoria(Categoria categoria){ this.categoria=categoria; }
    /** @return cantidad */
    public int getCantidad(){ return cantidad; }
    /** @param cantidad nueva cantidad */
    public void setCantidad(int cantidad){ this.cantidad=Math.max(0,cantidad); }
    /** @return certificacion */
    public Certificacion getCertificacion(){ return certificacion; }
    /** @param certificacion nueva certificacion */
    public void setCertificacion(Certificacion certificacion){ this.certificacion=certificacion; }
    /** @return estado */
    public String getEstado(){ return estado; }
    /** @param estado nuevo estado */
    public void setEstado(String estado){ this.estado=estado; }
    /** @return fecha de caducidad como texto */
    public String getFechaCaducidad(){ return fechaCaducidad; }
    /** @param fechaCaducidad nueva fecha de caducidad */
    public void setFechaCaducidad(String fechaCaducidad){ this.fechaCaducidad=fechaCaducidad; }
    /** @return almacen */
    public Almacen getAlmacen(){ return almacen; }
    /** @param almacen nuevo almacen */
    public void setAlmacen(Almacen almacen){ this.almacen=almacen; }

    /** @return true si el producto es de tipo consumible */
    public boolean esConsumible(){ return TipoProducto.CONSUMIBLE.equals(this.tipo); }

    /**
     * Devuelve etiqueta corta de instrucciones.
     * @return etiqueta formateada
     */
    public final String mostrarInstrucciones(){
        return "[#" + id + "] " + nombre + " - " + (tipo!=null?tipo.name():"SIN_TIPO");
    }

    /**
     * Verifica el estado del producto.
     * @param modoVisual bandera de render no usada
     * @return 0 OK 1 vencido 2 sin stock 3 datos invalidos
     */
    public int verificacionProducto(int modoVisual){
        if (masaKg < 0 || cantidad < 0) return 3;
        if (esConsumible() && fechaEstaVencida()) return 1;
        if (cantidad == 0) return 2;
        return 0;
    }

    /**
     * Registra un movimiento de stock.
     * No permite cantidades negativas.
     * @param delta unidades a sumar o restar
     */
    public void registrarMovimiento(int delta){
        int nuev=cantidad+delta; if(nuev<0) nuev=0; setCantidad(nuev);
    }

    /**
     * Indica si la fecha de caducidad ya paso.
     * @return true si esta vencido
     */
    public boolean fechaEstaVencida(){
        Date f=parseFecha(this.fechaCaducidad); if(f==null) return false; return new Date().after(f);
    }

    /** @return masa base total */
    public double calcularMasaBase(){ return masaKg; }

    /**
     * Calcula masa base segun condicion.
     * @param condicion valores unitaria conempaque o total
     * @return masa calculada
     */
    public double calcularMasaBase(String condicion){
        String c = condicion==null? "" : condicion.toLowerCase().trim();
        switch(c){
            case "unitaria": return cantidad>0? masaKg/cantidad : masaKg;
            case "conempaque": return masaKg*1.05;
            case "total":
            default: return masaKg;
        }
    }

    /**
     * Parsea una fecha dd/MM/yyyy.
     * Protegido para reutilizar en subclases.
     * @param ddMMyyyy texto de fecha
     * @return fecha o null
     */
    protected Date parseFecha(String ddMMyyyy){
        if (ddMMyyyy==null || ddMMyyyy.isBlank()) return null;
        try { return new SimpleDateFormat("dd/MM/yyyy").parse(ddMMyyyy); } catch(ParseException e){ return null; }
    }

    /** @return cadena de depuracion */
    public String toString(){
        return "ProductoEspacial{id=" + id + ", nombre='" + nombre + "', tipo=" + tipo + ", masaKg=" + masaKg + ", cantidad=" + cantidad + ", estado='" + estado + "'}";
    }

    /**
     * Resumen imprimible requerido por el UML.
     * @return texto resumen
     */
    public abstract String listar();
}