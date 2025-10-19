package co.edu.poli.pif.servicios;
import co.edu.poli.pif.model.ProductoEspacial;
import java.io.*; import java.util.*;
/**
 * Implementacion en memoria de CRUD con soporte de archivos.
 * Usa serializacion binaria para guardar y cargar la lista.
 */
@SuppressWarnings("unchecked")
public class ImplementacionOperacionCRUD implements OperacionCRUD, OperacionArchivo, Serializable {
    /** Lista interna de inventario. */
    private final List<ProductoEspacial> inventario = new ArrayList<>();

    /** {@inheritDoc} */
    public String create(ProductoEspacial p){
        if(p==null) return "ERROR: objeto null";
        if(readId(p.getId())!=null) return "ERROR: ID duplicado";
        inventario.add(p); return "OK: creado ID=" + p.getId();
    }

    /** {@inheritDoc} */
    public ProductoEspacial[] readAll(){ return inventario.toArray(new ProductoEspacial[0]); }

    /** {@inheritDoc} */
    public ProductoEspacial readId(int id){
        for(ProductoEspacial p:inventario){ if(p.getId()==id) return p; } return null;
    }

    /** {@inheritDoc} */
    public String update(int id, ProductoEspacial p){
        if(p==null) return "ERROR: objeto null";
        for(int i=0;i<inventario.size();i++){
            if(inventario.get(i).getId()==id){ inventario.set(i,p); return "OK: actualizado ID=" + id; }
        }
        return "ERROR: no existe ID=" + id;
    }

    /** {@inheritDoc} */
    public ProductoEspacial delete(int id){
        Iterator<ProductoEspacial> it=inventario.iterator();
        while(it.hasNext()){
            ProductoEspacial p=it.next();
            if(p.getId()==id){ it.remove(); return p; }
        }
        return null;
    }

    /** {@inheritDoc} */
    public String serializar(String ruta){
        try(ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream(ruta))){
            oos.writeObject(inventario);
            return "OK: archivo guardado en " + ruta + " | objetos=" + inventario.size();
        } catch(NotSerializableException nse){
            return "Error al guardar: NotSerializableException - " + nse.getMessage();
        } catch(IOException e){
            return "Error al guardar: " + e.getClass().getSimpleName() + " - " + e.getMessage();
        }
    }

    /** {@inheritDoc} */
    public String deserializar(String ruta){
        File f=new File(ruta); if(!f.exists()) return "ERROR: archivo no existe -> " + ruta;
        try(ObjectInputStream ois=new ObjectInputStream(new FileInputStream(ruta))){
            Object obj=ois.readObject();
            if(obj instanceof List){
                this.inventario.clear();
                this.inventario.addAll((List<ProductoEspacial>)obj);
                return "OK: archivo cargado desde " + ruta + " | objetos=" + inventario.size();
            } else {
                return "ERROR: contenido inesperado en " + ruta;
            }
        } catch(Exception e){
            return "Error al leer: " + e.getClass().getSimpleName() + " - " + e.getMessage();
        }
    }
}
