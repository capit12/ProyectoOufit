package dominio;

import util.Validador;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;
//buscar constante con final
/*
poner id final autogenerado, en base al numero de casillas
 */
//clase abstracta
public class FotoPrenda implements Serializable {
    private int idFoto;
    private String urlImagen;
    private String formato;
    private boolean fondoEliminado;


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
    public boolean equals(Object o) {
        if (!(o instanceof FotoPrenda that)) return false;
        return Objects.equals(urlImagen, that.urlImagen) && Objects.equals(formato, that.formato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(urlImagen, formato);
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