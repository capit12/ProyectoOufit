package dominio;

import util.Validador;
import java.io.Serializable;
import java.util.Arrays;

public class Prenda implements Serializable {
    private int idPrenda;
    private String nombre;
    private String color;
    private boolean disponibleLimpia;
    private String ocasionUso;
    private String tipoClimaIdeal;
    private ClasificacionPrenda clasificacion;
    private FotoPrenda[] fotos = new FotoPrenda[0]; // composición: las fotos pertenecen a la prenda

    public Prenda() {
        this(0, "Nueva Prenda", "Blanco", true, "Casual", "Templado");
    }

    public Prenda(int idPrenda, String nombre, String color, boolean disponibleLimpia, String ocasionUso, String tipoClimaIdeal) {
        this.idPrenda = (idPrenda >= 0) ? idPrenda : 0;
        this.nombre = (nombre != null && Validador.validarCaracteres(nombre)) ? nombre.trim() : "Nueva Prenda";
        this.color = (color != null && Validador.validarCaracteres(color)) ? color.trim() : "Blanco";
        this.disponibleLimpia = disponibleLimpia;
        this.ocasionUso = (ocasionUso != null && Validador.validarOcasion(ocasionUso)) ? ocasionUso.trim() : "Casual";
        this.tipoClimaIdeal = (tipoClimaIdeal != null && Validador.validarClimaIdeal(tipoClimaIdeal)) ? tipoClimaIdeal.trim() : "Templado";
    }

    // GETTERS Y SETTERS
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

    public String getOcasionUso() {
        return ocasionUso;
    }

    public void setOcasionUso(String ocasionUso) {
        if (ocasionUso != null && Validador.validarOcasion(ocasionUso)) {
            this.ocasionUso = ocasionUso.trim();
        }
    }

    public String getTipoClimaIdeal() {
        return tipoClimaIdeal;
    }

    public void setTipoClimaIdeal(String tipoClimaIdeal) {
        if (tipoClimaIdeal != null && Validador.validarClimaIdeal(tipoClimaIdeal)) {
            this.tipoClimaIdeal = tipoClimaIdeal.trim();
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
        return fotos;
    }

    public void setFotos(FotoPrenda[] fotos) {
        if (fotos != null) {
            this.fotos = Arrays.copyOf(fotos, fotos.length);
        }
    }

    /** Foto principal (la primera cargada) o null si la prenda no tiene fotos. */
    public FotoPrenda getFoto() {
        return (fotos == null || fotos.length == 0) ? null : fotos[0];
    }

    public void agregarFoto(FotoPrenda foto) {
        if (foto != null) {
            fotos = Arrays.copyOf(fotos, fotos.length + 1);
            fotos[fotos.length - 1] = foto;
        }
    }

    // MÉTODOS
    public void crearPrenda() {
        System.out.println("[RESULTADO]: Prenda registrada en el clóset virtual.");
    }

    public void actualizarPrenda() {
        System.out.println("[RESULTADO]: Estado de la prenda modificado.");
    }

    public void eliminarPrenda() {
        System.out.println("[RESULTADO]: Prenda removida permanentemente.");
    }

    public void cambiarDisponibilidad(boolean estado) {
        this.disponibleLimpia = estado;
        System.out.println("[RESULTADO]: Prenda marcada como " + (estado ? "limpia y disponible." : "no disponible (sucia)."));
    }

    @Override
    public String toString() {
        return "Prenda{" +
                "idPrenda=" + idPrenda +
                ", nombre='" + nombre + '\'' +
                ", color='" + color + '\'' +
                ", disponibleLimpia=" + disponibleLimpia +
                ", ocasionUso='" + ocasionUso + '\'' +
                ", tipoClimaIdeal='" + tipoClimaIdeal + '\'' +
                ", clasificacion=" + clasificacion +
                ", fotos=" + Arrays.toString(fotos) +
                '}';
    }
}
