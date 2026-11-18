package dominio;

import util.Validador;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

public class ClasificacionPrenda implements Serializable {
    private int idClasificacion;
    private String categoria;
    private String subcategoria;
    private ClasificacionPrenda[] subclasificaciones;

    // CONSTRUCTORES
    public ClasificacionPrenda() {
        this(0, "General", "General");
    }

    public ClasificacionPrenda(int idClasificacion, String categoria, String subcategoria) {
        super();
        this.idClasificacion = (idClasificacion >= 0) ? idClasificacion : 0;
        this.categoria = (categoria != null && Validador.validarCaracteres(categoria))
                ? categoria.trim() : "General";
        this.subcategoria = (subcategoria != null && Validador.validarCaracteres(subcategoria))
                ? subcategoria.trim() : "General";
        this.subclasificaciones = new ClasificacionPrenda[0];
    }

    // GETTERS Y SETTERS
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
            this.categoria = categoria.trim();
        }
    }

    public String getSubcategoria() {
        return subcategoria;
    }

    public void setSubcategoria(String subcategoria) {
        if (subcategoria != null && Validador.validarCaracteres(subcategoria)) {
            this.subcategoria = subcategoria.trim();
        }
    }

    public ClasificacionPrenda[] getSubclasificaciones() {
        return Arrays.copyOf(subclasificaciones, subclasificaciones.length);
    }

    public void setSubclasificaciones(ClasificacionPrenda[] subclasificaciones) {
        if (subclasificaciones != null) {
            this.subclasificaciones = Arrays.copyOf(subclasificaciones, subclasificaciones.length);
        }
    }

    // CRUD Y RELACIONES (1 A MUCHOS CON CLASIFICACIONPRENDA)
    public boolean existeSubclasificacion(ClasificacionPrenda item) {
        if (item == null) return false;
        for (ClasificacionPrenda c : subclasificaciones) {
            if (c != null && c.equals(item)) {
                return true;
            }
        }
        return false;
    }

    // Crear (sobrecargado)
    public boolean agregarSubclasificacion(ClasificacionPrenda nueva) {
        if (nueva == null || existeSubclasificacion(nueva)) {
            return false;
        }
        subclasificaciones = Arrays.copyOf(subclasificaciones, subclasificaciones.length + 1);
        subclasificaciones[subclasificaciones.length - 1] = nueva;
        return true;
    }

    public boolean agregarSubclasificacion(int id, String categoria, String subcategoria) {
        return agregarSubclasificacion(new ClasificacionPrenda(id, categoria, subcategoria));
    }

    // Consultar (sobrecargado)
    public ClasificacionPrenda consultarSubclasificacion(int indice) {
        if (indice >= 0 && indice < subclasificaciones.length) {
            return subclasificaciones[indice];
        }
        return null;
    }

    public ClasificacionPrenda consultarSubclasificacion(ClasificacionPrenda buscada) {
        if (buscada == null) return null;
        for (ClasificacionPrenda c : subclasificaciones) {
            if (c != null && c.equals(buscada)) {
                return c;
            }
        }
        return null;
    }

    // Editar (sobrecargado)
    public boolean editarSubclasificacion(int indice, ClasificacionPrenda nueva) {
        if (indice < 0 || indice >= subclasificaciones.length || nueva == null) {
            return false;
        }
        if (!subclasificaciones[indice].equals(nueva) && existeSubclasificacion(nueva)) {
            return false;
        }
        subclasificaciones[indice] = nueva;
        return true;
    }

    public boolean editarSubclasificacion(ClasificacionPrenda actual, ClasificacionPrenda nueva) {
        if (actual == null || nueva == null) return false;
        for (int i = 0; i < subclasificaciones.length; i++) {
            if (subclasificaciones[i] != null && subclasificaciones[i].equals(actual)) {
                return editarSubclasificacion(i, nueva);
            }
        }
        return false;
    }

    // Eliminar (sobrecargado)
    public ClasificacionPrenda eliminarSubclasificacion(int indice) {
        if (indice < 0 || indice >= subclasificaciones.length) {
            return null;
        }
        ClasificacionPrenda eliminada = subclasificaciones[indice];
        ClasificacionPrenda[] nuevo = new ClasificacionPrenda[subclasificaciones.length - 1];
        for (int i = 0, j = 0; i < subclasificaciones.length; i++) {
            if (i != indice) {
                nuevo[j++] = subclasificaciones[i];
            }
        }
        subclasificaciones = nuevo;
        return eliminada;
    }

    public boolean eliminarSubclasificacion(ClasificacionPrenda item) {
        if (item == null) return false;
        for (int i = 0; i < subclasificaciones.length; i++) {
            if (subclasificaciones[i] != null && subclasificaciones[i].equals(item)) {
                eliminarSubclasificacion(i);
                return true;
            }
        }
        return false;
    }

    // METODOS
    public String clasificarAutomatico() {
        String cat = (categoria != null) ? categoria : "";
        String sub = (subcategoria != null) ? subcategoria : "";
        return Validador.deducirTipoPrenda(cat + " " + sub);
    }

    public String clasificarAutomatico(Prenda prenda) {
        if (prenda == null) {
            return clasificarAutomatico();
        }
        return Validador.deducirTipoPrenda(prenda.getNombre());
    }

    public String clasificarAutomatico(ClasificacionPrenda referencia) {
        if (referencia == null) {
            return clasificarAutomatico();
        }
        return referencia.clasificarAutomatico();
    }

    public void asignarCategoria(String categoria) {
        if (categoria != null && Validador.validarCaracteres(categoria)) {
            this.categoria = categoria.trim();
            System.out.println("[RESULTADO]: Categoría asignada: " + this.categoria + ".");
        } else {
            System.out.println("[ERROR]: Categoría inválida, use solo letras y espacios.");
        }
    }

    public void asignarCategoria(ClasificacionPrenda referencia) {
        if (referencia != null) {
            asignarCategoria(referencia.getCategoria());
            setSubcategoria(referencia.getSubcategoria());
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof ClasificacionPrenda)) return false;
        ClasificacionPrenda otra = (ClasificacionPrenda) obj;
        return this.idClasificacion == otra.idClasificacion
                && Objects.equals(this.categoria, otra.categoria)
                && Objects.equals(this.subcategoria, otra.subcategoria);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idClasificacion, categoria, subcategoria);
    }

    @Override
    public String toString() {
        return categoria + " / " + subcategoria;
    }
}