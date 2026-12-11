package dominio;

import util.Validador;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

//clase abstracta
public class Prenda implements Serializable {
    private int idPrenda;
    private String nombre;
    private String color;
    private boolean disponibleLimpia;
    private String ocasionUso;
    private String tipoClimaIdeal;
    private ClasificacionPrenda clasificacion;
    private FotoPrenda[] fotos;

    // CONSTRUCTORES
    public Prenda() {
        this(0, "Nueva Prenda", "Blanco", true, "Casual", "Templado");
    }

    public Prenda(int idPrenda, String nombre, String color, boolean disponibleLimpia, String ocasionUso, String tipoClimaIdeal) {
        super();
        this.idPrenda = (idPrenda >= 0) ? idPrenda : 0;
        this.nombre = (nombre != null && Validador.validarCaracteres(nombre)) ? nombre.trim() : "Nueva Prenda";
        this.color = (color != null && Validador.validarCaracteres(color)) ? color.trim() : "Blanco";
        this.disponibleLimpia = disponibleLimpia;
        this.ocasionUso = (ocasionUso != null && Validador.validarOcasion(ocasionUso)) ? ocasionUso.trim() : "Casual";
        this.tipoClimaIdeal = (tipoClimaIdeal != null && Validador.validarClimaIdeal(tipoClimaIdeal)) ? tipoClimaIdeal.trim() : "Templado";
        this.fotos = new FotoPrenda[0];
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
        return Arrays.copyOf(fotos, fotos.length);
    }

    public void setFotos(FotoPrenda[] fotos) {
        if (fotos != null) {
            this.fotos = Arrays.copyOf(fotos, fotos.length);
        }
    }

    public FotoPrenda getFoto() {
        return (fotos == null || fotos.length == 0) ? null : fotos[0];
    }

    // CRUD Y RELACIONES (1 A MUCHOS CON FOTOPRENDA)
    public boolean existeFoto(FotoPrenda foto) {
        if (foto == null) return false;
        for (FotoPrenda f : fotos) {
            if (f != null && f.equals(foto)) {
                return true;
            }
        }
        return false;
    }

    // Crear
    public void agregarFoto(FotoPrenda foto) {
        if (foto != null && !existeFoto(foto)) {
            fotos = Arrays.copyOf(fotos, fotos.length + 1);
            fotos[fotos.length - 1] = foto;
        }
    }

    public void agregarFoto(int idFoto, String urlImagen, boolean fondoEliminado) {
        agregarFoto(new FotoPrenda(idFoto, urlImagen, fondoEliminado));
    }

    // Consultar (
    public FotoPrenda consultarFoto(int indice) {
        if (indice >= 0 && indice < fotos.length) {
            return fotos[indice];
        }
        return null;
    }

    public FotoPrenda consultarFoto(FotoPrenda buscada) {
        if (buscada == null) return null;
        for (FotoPrenda f : fotos) {
            if (f != null && f.equals(buscada)) {
                return f;
            }
        }
        return null;
    }

    // Editar
    public boolean editarFoto(int indice, FotoPrenda nuevaFoto) {
        if (indice < 0 || indice >= fotos.length || nuevaFoto == null) {
            return false;
        }
        if (!fotos[indice].equals(nuevaFoto) && existeFoto(nuevaFoto)) {
            return false;
        }
        fotos[indice] = nuevaFoto;
        return true;
    }

    public boolean editarFoto(FotoPrenda actual, FotoPrenda nuevaFoto) {
        if (actual == null || nuevaFoto == null) return false;
        for (int i = 0; i < fotos.length; i++) {
            if (fotos[i] != null && fotos[i].equals(actual)) {
                return editarFoto(i, nuevaFoto);
            }
        }
        return false;
    }

    // Eliminar
    public FotoPrenda eliminarFoto(int indice) {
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

    public boolean eliminarFoto(FotoPrenda foto) {
        if (foto == null) return false;
        for (int i = 0; i < fotos.length; i++) {
            if (fotos[i] != null && fotos[i].equals(foto)) {
                eliminarFoto(i);
                return true;
            }
        }
        return false;
    }

    // METODOS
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

    public void cambiarDisponibilidad(boolean estado) {
        this.disponibleLimpia = estado;
        System.out.println("[RESULTADO]: Prenda marcada como " + (estado ? "limpia y disponible." : "no disponible (sucia)."));
    }

    public void cambiarDisponibilidad(Prenda referencia) {
        if (referencia != null) {
            cambiarDisponibilidad(referencia.isDisponibleLimpia());
        }
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Prenda prenda)) return false;
        return  Objects.equals(nombre, prenda.nombre) && Objects.equals(color, prenda.color) && Objects.equals(ocasionUso, prenda.ocasionUso)  && Objects.equals(clasificacion, prenda.clasificacion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, color, ocasionUso, tipoClimaIdeal, clasificacion);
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

    // CRUD Y RELACIONES (1 A MUCHOS CON FOTOPRENDA)
    public boolean existeVersion(FotoPrenda foto) {
        if (foto == null) return false;
        for (FotoPrenda f : fotos) {
            if (f != null && f.equals(foto)) {
                return true;
            }
        }
        return false;
    }

    public boolean agregarVersion(FotoPrenda foto) {
        if (foto == null || existeVersion(foto)) {
            return false;
        }
        fotos = Arrays.copyOf(fotos, fotos.length + 1);
        fotos[fotos.length - 1] = foto;
        return true;
    }

    public boolean agregarVersion(int idFoto, String urlImagen, boolean fondoEliminado) {
        return agregarVersion(new FotoPrenda(idFoto, urlImagen, fondoEliminado));
    }

    // Consultar
    public FotoPrenda consultarVersion(int indice) {
        if (indice >= 0 && indice < fotos.length) {
            return fotos[indice];
        }
        return null;
    }

    public FotoPrenda consultarVersion(FotoPrenda buscada) {
        if (buscada == null) return null;
        for (FotoPrenda f : fotos) {
            if (f != null && f.equals(buscada)) {
                return f;
            }
        }
        return null;
    }

    // Editar
    public boolean editarVersion(int indice, FotoPrenda nuevaFoto) {
        if (indice < 0 || indice >= fotos.length || nuevaFoto == null) {
            return false;
        }
        if (!fotos[indice].equals(nuevaFoto) && existeVersion(nuevaFoto)) {
            return false;
        }
        fotos[indice] = nuevaFoto;
        return true;
    }

    public boolean editarVersion(FotoPrenda actual, FotoPrenda nuevaFoto) {
        if (actual == null || nuevaFoto == null) return false;
        for (int i = 0; i < fotos.length; i++) {
            if (fotos[i] != null && fotos[i].equals(actual)) {
                return editarVersion(i, nuevaFoto);
            }
        }
        return false;
    }

    // Eliminar
    public FotoPrenda eliminarVersion(int indice) {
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

    public boolean eliminarVersion(FotoPrenda foto) {
        if (foto == null) return false;
        for (int i = 0; i < fotos.length; i++) {
            if (fotos[i] != null && fotos[i].equals(foto)) {
                eliminarVersion(i);
                return true;
            }
        }
        return false;
    }
}