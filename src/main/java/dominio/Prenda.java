package dominio;

import util.Validador;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

/*
- Clase abstracta Prenda:
- Es la clase base para cualquier artículo de ropa del armario.
- Guarda los datos comunes (nombre, color, si está limpia, ocasión y clima ideal),
- su clasificación y sus fotos asociadas. No se instancia directamente, sino a través
- de sus subclases: PrendaSuperior, PrendaInferior y Calzado.
 */
public abstract class Prenda implements Serializable, IGestionable<FotoPrenda> {
    private int idPrenda;
    private String nombre;
    private String color;
    private boolean disponibleLimpia;
    private TipoOcasion ocasionUso;
    private SensacionTermica tipoClimaIdeal;
    private ClasificacionPrenda clasificacion;
    private FotoPrenda[] fotos;

    /* Constructor vacío: crea una prenda blanca, limpia y casual por defecto */
    public Prenda() {
        this(0, "Nueva Prenda", "Blanco", true, TipoOcasion.CASUAL, SensacionTermica.TEMPLADO);
    }

    /* Constructor con datos: valida todos los textos y deja sin fotos al inicio */
    public Prenda(int idPrenda, String nombre, String color, boolean disponibleLimpia,
                  TipoOcasion ocasionUso, SensacionTermica tipoClimaIdeal) {
        super();
        this.idPrenda = (idPrenda >= 0) ? idPrenda : 0;
        this.nombre = (nombre != null && Validador.validarCaracteres(nombre)) ? nombre.trim() : "Nueva Prenda";
        this.color = (color != null && Validador.validarCaracteres(color)) ? color.trim() : "Blanco";
        this.disponibleLimpia = disponibleLimpia;
        this.ocasionUso = (ocasionUso != null) ? ocasionUso : TipoOcasion.CASUAL;
        this.tipoClimaIdeal = (tipoClimaIdeal != null) ? tipoClimaIdeal : SensacionTermica.TEMPLADO;
        this.fotos = new FotoPrenda[0];
    }

    /* Metodo abstracto: obliga a cada subclase (Superior, Inferior, Calzado) a describir su detalle propio */
    public abstract String obtenerDetalleEspecifico();

    /* ================= CRUD DIRECTO (IGestionable<FotoPrenda>) ================= */

    /* Agrega una foto a la prenda si no está repetida */
    @Override
    public boolean agregar(FotoPrenda foto) {
        if (foto == null || existe(foto)) {
            return false;
        }
        fotos = Arrays.copyOf(fotos, fotos.length + 1);
        fotos[fotos.length - 1] = foto;
        return true;
    }

    /* Sobrecarga: crea una FotoPrenda con sus datos y la agrega */
    public boolean agregar(int idFoto, String urlImagen, boolean fondoEliminado) {
        return agregar(new FotoPrenda(idFoto, urlImagen, fondoEliminado));
    }

    /* Busca una foto por su posición */
    @Override
    public FotoPrenda consultar(int indice) {
        if (indice >= 0 && indice < fotos.length) {
            return fotos[indice];
        }
        return null;
    }

    /* Sobrecarga: busca una foto comparándola con otra */
    public FotoPrenda consultar(FotoPrenda buscada) {
        if (buscada == null) return null;
        for (FotoPrenda f : fotos) {
            if (f != null && f.equals(buscada)) {
                return f;
            }
        }
        return null;
    }

    /* Reemplaza una foto en una posición por otra nueva */
    @Override
    public boolean editar(int indice, FotoPrenda nuevaFoto) {
        if (indice < 0 || indice >= fotos.length || nuevaFoto == null) {
            return false;
        }
        if (!fotos[indice].equals(nuevaFoto) && existe(nuevaFoto)) {
            return false;
        }
        fotos[indice] = nuevaFoto;
        return true;
    }

    /* Sobrecarga: busca una foto existente y la reemplaza por otra */
    public boolean editar(FotoPrenda actual, FotoPrenda nuevaFoto) {
        if (actual == null || nuevaFoto == null) return false;
        for (int i = 0; i < fotos.length; i++) {
            if (fotos[i] != null && fotos[i].equals(actual)) {
                return editar(i, nuevaFoto);
            }
        }
        return false;
    }

    /* Quita una foto según su posición */
    @Override
    public FotoPrenda eliminar(int indice) {
        if (indice < 0 || indice >= fotos.length) {
            return null;
        }
        FotoPrenda eliminada = fotos[indice];
        FotoPrenda[] nuevo = new FotoPrenda[fotos.length - 1];
        for (int i = 0, j = 0; i < fotos.length; i++) {
            if (i != indice) {
                nuevo[j++] = fotos[i];
            }
        }
        fotos = nuevo;
        return eliminada;
    }

    /* Sobrecarga: busca una foto por objeto y la elimina */
    public boolean eliminar(FotoPrenda foto) {
        if (foto == null) return false;
        for (int i = 0; i < fotos.length; i++) {
            if (fotos[i] != null && fotos[i].equals(foto)) {
                eliminar(i);
                return true;
            }
        }
        return false;
    }

    /* Revisa si una foto ya está guardada en esta prenda */
    @Override
    public boolean existe(FotoPrenda foto) {
        if (foto == null) return false;
        for (FotoPrenda f : fotos) {
            if (f != null && f.equals(foto)) {
                return true;
            }
        }
        return false;
    }

    /* Devuelve una copia de todas las fotos de la prenda */
    @Override
    public FotoPrenda[] listar() {
        return Arrays.copyOf(fotos, fotos.length);
    }

    /* ================= GETTERS, SETTERS Y LÓGICA ================= */

    public int getIdPrenda() {
        return idPrenda;
    }

    public void setIdPrenda(int idPrenda) {
        if (idPrenda >= 0) {
            this.idPrenda = idPrenda;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && Validador.validarCaracteres(nombre)) {
            this.nombre = nombre.trim();
        }
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if (color != null && Validador.validarCaracteres(color)) {
            this.color = color.trim();
        }
    }

    public boolean isDisponibleLimpia() {
        return disponibleLimpia;
    }

    public void setDisponibleLimpia(boolean disponibleLimpia) {
        this.disponibleLimpia = disponibleLimpia;
    }

    public TipoOcasion getOcasionUso() {
        return ocasionUso;
    }

    public void setOcasionUso(TipoOcasion ocasionUso) {
        if (ocasionUso != null) {
            this.ocasionUso = ocasionUso;
        }
    }

    public SensacionTermica getTipoClimaIdeal() {
        return tipoClimaIdeal;
    }

    public void setTipoClimaIdeal(SensacionTermica tipoClimaIdeal) {
        if (tipoClimaIdeal != null) {
            this.tipoClimaIdeal = tipoClimaIdeal;
        }
    }

    public ClasificacionPrenda getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(ClasificacionPrenda clasificacion) {
        if (clasificacion != null) {
            this.clasificacion = clasificacion;
        }
    }

    public FotoPrenda[] getFotos() {
        return listar();
    }

    public void setFotos(FotoPrenda[] fotos) {
        if (fotos != null) {
            this.fotos = Arrays.copyOf(fotos, fotos.length);
        }
    }

    /* Devuelve la primera foto de la prenda o null si no tiene fotos */
    public FotoPrenda getFoto() {
        return (fotos == null || fotos.length == 0) ? null : fotos[0];
    }

    /* Métodos de acciones sobre la prenda */
    public void crearPrenda() {
        System.out.println("[RESULTADO]: Prenda registrada en el clóset virtual.");
    }

    public void actualizarPrenda() {
        System.out.println("[RESULTADO]: Estado de la prenda modificado.");
    }

    public void actualizarPrenda(ClasificacionPrenda clasificacion) {
        if (clasificacion != null) {
            setClasificacion(clasificacion);
            actualizarPrenda();
        }
    }

    public void actualizarPrenda(Prenda referencia) {
        if (referencia != null) {
            setNombre(referencia.getNombre());
            setColor(referencia.getColor());
            setDisponibleLimpia(referencia.isDisponibleLimpia());
            setOcasionUso(referencia.getOcasionUso());
            setTipoClimaIdeal(referencia.getTipoClimaIdeal());
            if (referencia.getClasificacion() != null) {
                setClasificacion(referencia.getClasificacion());
            }
            actualizarPrenda();
        }
    }

    public void eliminarPrenda() {
        System.out.println("[RESULTADO]: Prenda removida permanentemente.");
    }

    /* Cambia si la prenda está limpia (true) o sucia (false) */
    public void cambiarDisponibilidad(boolean estado) {
        this.disponibleLimpia = estado;
        System.out.println("[RESULTADO]: Prenda marcada como " + (estado ? "limpia y disponible." : "no disponible (sucia)."));
    }

    public void cambiarDisponibilidad(Prenda referencia) {
        if (referencia != null) {
            cambiarDisponibilidad(referencia.isDisponibleLimpia());
        }
    }

    /* Dos prendas son iguales si tienen el mismo nombre, color, ocasión y clima ideal */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Prenda prenda)) return false;
        return Objects.equals(nombre != null ? nombre.toLowerCase() : null, prenda.nombre != null ? prenda.nombre.toLowerCase() : null)
                && Objects.equals(color != null ? color.toLowerCase() : null, prenda.color != null ? prenda.color.toLowerCase() : null)
                && ocasionUso == prenda.ocasionUso
                && tipoClimaIdeal == prenda.tipoClimaIdeal;
    }

    /* Genera el código numérico único coherente con equals */
    @Override
    public int hashCode() {
        return Objects.hash(
                nombre != null ? nombre.toLowerCase() : null,
                color != null ? color.toLowerCase() : null,
                ocasionUso,
                tipoClimaIdeal
        );
    }

    /* Muestra un resumen en texto de la prenda */
    @Override
    public String toString() {
        return "Prenda{" +
                "idPrenda=" + idPrenda +
                ", nombre='" + nombre + '\'' +
                ", color='" + color + '\'' +
                ", disponibleLimpia=" + disponibleLimpia +
                ", ocasionUso=" + ocasionUso +
                ", tipoClimaIdeal=" + tipoClimaIdeal +
                ", clasificacion=" + clasificacion +
                ", fotos=" + Arrays.toString(fotos) +
                '}';
    }
}