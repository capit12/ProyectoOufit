package dominio;

import util.Validador;
import java.io.Serializable;

public class FotoPrenda implements Serializable {
    private int idFoto;
    private String urlImagen;
    private String formato;
    private boolean fondoEliminado;

    public FotoPrenda() {
        this.idFoto = 0;
        this.urlImagen = "";
        this.formato = "jpg";
        this.fondoEliminado = false;
    }

    /** El formato se deduce de la extensión de la URL mediante regex. */
    public FotoPrenda(int idFoto, String urlImagen, boolean fondoEliminado) {
        this.idFoto = idFoto;
        this.fondoEliminado = fondoEliminado;
        this.urlImagen = "";
        this.formato = "jpg";
        setUrlImagen(urlImagen);
    }
    //GETTERS Y SETTERS
    public int getIdFoto() {
        return idFoto;
    }
    public void setIdFoto(int idFoto) {
        this.idFoto = idFoto;
    }

    public String getUrlImagen() {
        return urlImagen;
    }
    /** Acepta solo URLs terminadas en jpg/jpeg/png/webp y actualiza el formato automáticamente. */
    public void setUrlImagen(String urlImagen) {
        if (Validador.validarUriImagen(urlImagen)) {
            this.urlImagen = urlImagen;
            this.formato = Validador.extraerFormatoImagen(urlImagen);
        }
    }

    public String getFormato() {
        return formato;
    }
    public void setFormato(String formato) {
        if (Validador.validarFormatoImagen(formato)) {
            this.formato = formato.toLowerCase();
        }
    }

    public boolean isFondoEliminado() {
        return fondoEliminado;
    }
    public void setFondoEliminado(boolean fondoEliminado) {
        this.fondoEliminado = fondoEliminado;
    }

    //METODOS
    public void cargarFoto() {
        System.out.println("[RESULTADO]: Foto cargada desde " + (urlImagen.isEmpty() ? "(sin URL)" : urlImagen) + ".");
    }

    /** Marca el fondo como eliminado. Devuelve false si todavía no hay una imagen cargada. */
    public boolean quitarFondo() {
        if (urlImagen.isEmpty()) {
            return false;
        }
        fondoEliminado = true;
        return true;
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
