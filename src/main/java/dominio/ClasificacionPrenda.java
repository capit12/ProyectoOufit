package dominio;

import util.Validador;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

/*
- Clase ClasificacionPrenda:
- Sirve para etiquetar y agrupar las prendas por categoría y subcategoría
- (por ejemplo: Superior / Camisa) y permite guardar subclasificaciones hijas.
 */
public class ClasificacionPrenda implements Serializable, IGestionable<ClasificacionPrenda> {
    private int idClasificacion;
    private String categoria;
    private String subcategoria;
    private ClasificacionPrenda[] subclasificaciones;

    /* Constructor vacío: crea una clasificación general */
    public ClasificacionPrenda() {
        this(0, "General", "General");
    }

    /* Constructor con datos: valida categoría y subcategoría */
    public ClasificacionPrenda(int idClasificacion, String categoria, String subcategoria) {
        super();
        this.idClasificacion = (idClasificacion >= 0) ? idClasificacion : 0;
        this.categoria = (categoria != null && Validador.validarCaracteres(categoria))
                ? categoria.trim() : "General";
        this.subcategoria = (subcategoria != null && Validador.validarCaracteres(subcategoria))
                ? subcategoria.trim() : "General";
        this.subclasificaciones = new ClasificacionPrenda[0];
    }

    /* Implementación de la interfaz IGestionable<ClasificacionPrenda> */
    @Override
    public boolean agregar(ClasificacionPrenda elemento) {
        return agregarSubclasificacion(elemento);
    }

    @Override
    public ClasificacionPrenda consultar(int indice) {
        return consultarSubclasificacion(indice);
    }

    @Override
    public boolean editar(int indice, ClasificacionPrenda nuevoElemento) {
        return editarSubclasificacion(indice, nuevoElemento);
    }

    @Override
    public ClasificacionPrenda eliminar(int indice) {
        return eliminarSubclasificacion(indice);
    }

    @Override
    public boolean existe(ClasificacionPrenda elemento) {
        return existeSubclasificacion(elemento);
    }

    @Override
    public ClasificacionPrenda[] listar() {
        return getSubclasificaciones();
    }

    /* Getters y Setters */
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

    /* Devuelve una copia del arreglo de subclasificaciones */
    public ClasificacionPrenda[] getSubclasificaciones() {
        return Arrays.copyOf(subclasificaciones, subclasificaciones.length);
    }

    public void setSubclasificaciones(ClasificacionPrenda[] subclasificaciones) {
        if (subclasificaciones != null) {
            this.subclasificaciones = Arrays.copyOf(subclasificaciones, subclasificaciones.length);
        }
    }

    /* Revisa si una subclasificación ya existe en la lista */
    public boolean existeSubclasificacion(ClasificacionPrenda item) {
        if (item == null) return false;
        for (ClasificacionPrenda c : subclasificaciones) {
            if (c != null && c.equals(item)) {
                return true;
            }
        }
        return false;
    }

    /* Agrega una nueva subclasificación al final de la lista */
    public boolean agregarSubclasificacion(ClasificacionPrenda nueva) {
        if (nueva == null || existeSubclasificacion(nueva)) {
            return false;
        }
        subclasificaciones = Arrays.copyOf(subclasificaciones, subclasificaciones.length + 1);
        subclasificaciones[subclasificaciones.length - 1] = nueva;
        return true;
    }

    /* Crea y agrega una subclasificación a partir de sus datos */
    public boolean agregarSubclasificacion(int id, String categoria, String subcategoria) {
        return agregarSubclasificacion(new ClasificacionPrenda(id, categoria, subcategoria));
    }

    /* Busca una subclasificación por su posición */
    public ClasificacionPrenda consultarSubclasificacion(int indice) {
        if (indice >= 0 && indice < subclasificaciones.length) {
            return subclasificaciones[indice];
        }
        return null;
    }

    /* Busca una subclasificación comparándola con otra */
    public ClasificacionPrenda consultarSubclasificacion(ClasificacionPrenda buscada) {
        if (buscada == null) return null;
        for (ClasificacionPrenda c : subclasificaciones) {
            if (c != null && c.equals(buscada)) {
                return c;
            }
        }
        return null;
    }

    /* Reemplaza una subclasificación en una posición específica */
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

    /* Busca una subclasificación existente y la cambia por una nueva */
    public boolean editarSubclasificacion(ClasificacionPrenda actual, ClasificacionPrenda nueva) {
        if (actual == null || nueva == null) return false;
        for (int i = 0; i < subclasificaciones.length; i++) {
            if (subclasificaciones[i] != null && subclasificaciones[i].equals(actual)) {
                return editarSubclasificacion(i, nueva);
            }
        }
        return false;
    }

    /* Elimina una subclasificación por su índice y reduce el tamaño del arreglo */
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

    /* Busca una subclasificación por objeto y la elimina */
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

    /* Deduce automáticamente el tipo de prenda según la categoría y subcategoría */
    public String clasificarAutomatico() {
        String cat = (categoria != null) ? categoria : "";
        String sub = (subcategoria != null) ? subcategoria : "";
        return Validador.deducirTipoPrenda(cat + " " + sub);
    }

    /* Deduce el tipo de prenda leyendo el nombre de una Prenda */
    public String clasificarAutomatico(Prenda prenda) {
        if (prenda == null) {
            return clasificarAutomatico();
        }
        return Validador.deducirTipoPrenda(prenda.getNombre());
    }

    /* Clasifica usando otra ClasificacionPrenda como guía */
    public String clasificarAutomatico(ClasificacionPrenda referencia) {
        if (referencia == null) {
            return clasificarAutomatico();
        }
        return referencia.clasificarAutomatico();
    }

    /* Asigna una nueva categoría principal si es texto válido */
    public void asignarCategoria(String categoria) {
        if (categoria != null && Validador.validarCaracteres(categoria)) {
            this.categoria = categoria.trim();
            System.out.println("[RESULTADO]: Categoría asignada: " + this.categoria + ".");
        } else {
            System.out.println("[ERROR]: Categoría inválida, use solo letras y espacios.");
        }
    }

    /* Copia categoría y subcategoría desde otra clasificación */
    public void asignarCategoria(ClasificacionPrenda referencia) {
        if (referencia != null) {
            asignarCategoria(referencia.getCategoria());
            setSubcategoria(referencia.getSubcategoria());
        }
    }

    /* Dos clasificaciones son iguales si tienen la misma categoría y subcategoría */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ClasificacionPrenda that)) return false;
        return Objects.equals(categoria != null ? categoria.toLowerCase() : null,
                that.categoria != null ? that.categoria.toLowerCase() : null)
                && Objects.equals(subcategoria != null ? subcategoria.toLowerCase() : null,
                that.subcategoria != null ? that.subcategoria.toLowerCase() : null);
    }

    /* Genera el código numérico único coherente con equals */
    @Override
    public int hashCode() {
        return Objects.hash(
                categoria != null ? categoria.toLowerCase() : null,
                subcategoria != null ? subcategoria.toLowerCase() : null
        );
    }

    /* Muestra la clasificación en formato Categoría / Subcategoría */
    @Override
    public String toString() {
        return categoria + " / " + subcategoria;
    }
}