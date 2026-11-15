package dominio;

import util.Validador;
import java.io.Serializable;

public class ClasificacionPrenda implements Serializable {
    private int idClasificacion;
    private String categoria;
    private String subcategoria;

    public ClasificacionPrenda() {
        this.idClasificacion = 0;
        this.categoria = "General";
        this.subcategoria = "General";
    }

    public ClasificacionPrenda(int idClasificacion, String categoria, String subcategoria) {
        this.idClasificacion = idClasificacion;
        this.categoria = categoria;
        this.subcategoria = subcategoria;
    }
    //GETTERS Y SETTERS
    public int getIdClasificacion() {
        return idClasificacion;
    }

    public void setIdClasificacion(int idClasificacion) {
        if (idClasificacion >= 0) {
            this.idClasificacion = idClasificacion;
        }
    }
    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        if (categoria != null && Validador.validarCaracteres(categoria)) {
            this.categoria = categoria;
        }
    }

    public String getSubcategoria() {
        return subcategoria;
    }

    public void setSubcategoria(String subcategoria) {
        if (subcategoria != null && Validador.validarCaracteres(subcategoria)) {
            this.subcategoria = subcategoria;
        }
    }
    //METODOS
    /* Deduce el tipo de prenda (Superior, Inferior, Calzado) a partir de la categoría y subcategoría, con regex. */
    public String clasificarAutomatico() {
        String cat = (categoria != null) ? categoria : "";
        String sub = (subcategoria != null) ? subcategoria : "";
        return Validador.deducirTipoPrenda(cat + " " + sub);
    }

    public void asignarCategoria(String categoria) {
        if (categoria != null && Validador.validarCaracteres(categoria)) {
            this.categoria = categoria;
            System.out.println("[RESULTADO]: Categoría asignada: " + categoria + ".");
        } else {
            System.out.println("[ERROR]: Categoría inválida, use solo letras y espacios.");
        }
    }
    @Override
    public String toString() { return categoria + " / " + subcategoria; }
}