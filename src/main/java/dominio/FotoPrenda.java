package dominio;

import util.Validador;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

public class FotoPrenda implements Serializable {
    private int idFoto;
    private String urlImagen;
    private String formato;
    private boolean fondoEliminado;
    private FotoPrenda[] versiones;

    // CONSTRUCTORES
    public FotoPrenda() {
        this(0, "", false);
    }

    public FotoPrenda(int idFoto, String urlImagen, boolean fondoEliminado) {
        super();
        this.idFoto = (idFoto >= 0) ? idFoto : 0;
        this.fondoEliminado = fondoEliminado;
        this.urlImagen = "";
        this.formato = "jpg";
        this.versiones = new FotoPrenda[0];
        setUrlImagen(urlImagen);
    }

    // GETTERS Y SETTERS
    public int getIdFoto() {
        return idFoto;
    }

    public void setIdFoto(int idFoto) {
        if (idFoto >= 0) {
            this.idFoto = idFoto;
        }
    }

    public String getUrlImagen() {
        return urlImagen;
    }

    public void setUrlImagen(String urlImagen) {
        if (urlImagen != null && Validador.validarUriImagen(urlImagen)) {
            this.urlImagen = urlImagen.trim();
            this.formato = Validador.extraerFormatoImagen(this.urlImagen);
        }
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        if (formato != null && Validador.validarFormatoImagen(formato)) {
            this.formato = formato.trim().toLowerCase();
        }
    }

    public boolean isFondoEliminado() {
        return fondoEliminado;
    }

    public void setFondoEliminado(boolean fondoEliminado) {
        this.fondoEliminado = fondoEliminado;
    }

    public FotoPrenda[] getVersiones() {
        return Arrays.copyOf(versiones, versiones.length);
    }

    public void setVersiones(FotoPrenda[] versiones) {
        if (versiones != null) {
            this.versiones = Arrays.copyOf(versiones, versiones.length);
        }
    }

    // CRUD Y RELACIONES (1 A MUCHOS CON FOTOPRENDA)
    public boolean existeVersion(FotoPrenda foto) {
        if (foto == null) return false;
        for (FotoPrenda f : versiones) {
            if (f != null && f.equals(foto)) {
                return true;
            }
        }
        return false;
    }

    // Crear (sobrecargado)
    public boolean agregarVersion(FotoPrenda foto) {
        if (foto == null || existeVersion(foto)) {
            return false;
        }
        versiones = Arrays.copyOf(versiones, versiones.length + 1);
        versiones[versiones.length - 1] = foto;
        return true;
    }

    public boolean agregarVersion(int idFoto, String urlImagen, boolean fondoEliminado) {
        return agregarVersion(new FotoPrenda(idFoto, urlImagen, fondoEliminado));
    }

    // Consultar (sobrecargado)
    public FotoPrenda consultarVersion(int indice) {
        if (indice >= 0 && indice < versiones.length) {
            return versiones[indice];
        }
        return null;
    }

    public FotoPrenda consultarVersion(FotoPrenda buscada) {
        if (buscada == null) return null;
        for (FotoPrenda f : versiones) {
            if (f != null && f.equals(buscada)) {
                return f;
            }
        }
        return null;
    }

    // Editar (sobrecargado)
    public boolean editarVersion(int indice, FotoPrenda nuevaFoto) {
        if (indice < 0 || indice >= versiones.length || nuevaFoto == null) {
            return false;
        }
        if (!versiones[indice].equals(nuevaFoto) && existeVersion(nuevaFoto)) {
            return false;
        }
        versiones[indice] = nuevaFoto;
        return true;
    }

    public boolean editarVersion(FotoPrenda actual, FotoPrenda nuevaFoto) {
        if (actual == null || nuevaFoto == null) return false;
        for (int i = 0; i < versiones.length; i++) {
            if (versiones[i] != null && versiones[i].equals(actual)) {
                return editarVersion(i, nuevaFoto);
            }
        }
        return false;
    }

    // Eliminar (sobrecargado)
    public FotoPrenda eliminarVersion(int indice) {
        if (indice < 0 || indice >= versiones.length) {
            return null;
        }
        FotoPrenda eliminada = versiones[indice];
        FotoPrenda[] nuevo = new FotoPrenda[versiones.length - 1];
        for (int i = 0, j = 0; i < versiones.length; i++) {
            if (i != indice) {
                nuevo[j++] = versiones[i];
            }
        }
        versiones = nuevo;
        return eliminada;
    }

    public boolean eliminarVersion(FotoPrenda foto) {
        if (foto == null) return false;
        for (int i = 0; i < versiones.length; i++) {
            if (versiones[i] != null && versiones[i].equals(foto)) {
                eliminarVersion(i);
                return true;
            }
        }
        return false;
    }

    // METODOS
    public void cargarFoto() {
        System.out.println("[RESULTADO]: Foto cargada desde " + (urlImagen == null || urlImagen.isEmpty() ? "(sin URL)" : urlImagen) + ".");
    }

    public void cargarFoto(String nuevaUrl) {
        setUrlImagen(nuevaUrl);
        cargarFoto();
    }

    public void cargarFoto(FotoPrenda referencia) {
        if (referencia != null) {
            setUrlImagen(referencia.getUrlImagen());
            setFondoEliminado(referencia.isFondoEliminado());
            cargarFoto();
        }
    }

    public boolean quitarFondo() {
        if (urlImagen == null || urlImagen.isEmpty()) {
            return false;
        }
        fondoEliminado = true;
        return true;
    }

    public boolean quitarFondo(FotoPrenda referencia) {
        if (referencia == null) {
            return false;
        }
        return referencia.quitarFondo();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof FotoPrenda)) return false;
        FotoPrenda otra = (FotoPrenda) obj;
        return this.idFoto == otra.idFoto
                && this.fondoEliminado == otra.fondoEliminado
                && Objects.equals(this.urlImagen, otra.urlImagen)
                && Objects.equals(this.formato, otra.formato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idFoto, urlImagen, formato, fondoEliminado);
    }

    @Override
    public String toString() {
        return "FotoPrenda{" +
                "idFoto=" + idFoto +
                ", urlImagen='" + urlImagen + '\'' +
                ", formato='" + formato + '\'' +
                ", fondoEliminado=" + fondoEliminado +
                '}';
    }
}