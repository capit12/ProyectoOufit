package dominio;

import util.Validador;
import java.io.Serializable;
import java.util.Objects;

/*
- Clase FotoPrenda:
- Guarda la información de la imagen asociada a una prenda (ruta o enlace,
- formato como JPEG, PNG o WEBP y si ya se le quitó el fondo).
 */
public class FotoPrenda implements Serializable {
    private static int contadorId = 1;

    private int idFoto;
    private String urlImagen;
    private FormatoImagen formato;
    private boolean fondoEliminado;

    /* Constructor vacío: crea una foto sin ruta y con formato JPEG */
    public FotoPrenda() {
        this(0, "", false);
    }

    /* Constructor con datos: valida la URL de la imagen y detecta su formato */
    public FotoPrenda(int idFoto, String urlImagen, boolean fondoEliminado) {
        super();
        if (idFoto >= 1) {
            this.idFoto = idFoto;
            if (idFoto >= contadorId) {
                contadorId = idFoto + 1;
            }
        } else {
            this.idFoto = contadorId++;
        }
        this.fondoEliminado = fondoEliminado;
        this.urlImagen = "";
        this.formato = FormatoImagen.JPG;
        setUrlImagen(urlImagen);
    }

    /* Reinicia el contador a 1 (útil para pruebas unitarias) */
    public static void reiniciarContadorId() {
        contadorId = 1;
    }

    /* Getters y Setters */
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

    /* Guarda la ruta de la foto si es válida y extrae automáticamente su extensión */
    public void setUrlImagen(String urlImagen) {
        if (urlImagen != null && Validador.validarUriImagen(urlImagen)) {
            this.urlImagen = urlImagen.trim();
            String ext = Validador.extraerFormatoImagen(this.urlImagen).toUpperCase();
            try {
                this.formato = FormatoImagen.valueOf(ext);
            } catch (IllegalArgumentException e) {
                this.formato = FormatoImagen.JPG;
            }
        }
    }

    public FormatoImagen getFormato() {
        return formato;
    }

    public void setFormato(FormatoImagen formato) {
        if (formato != null) {
            this.formato = formato;
        }
    }

    public boolean isFondoEliminado() {
        return fondoEliminado;
    }

    public void setFondoEliminado(boolean fondoEliminado) {
        this.fondoEliminado = fondoEliminado;
    }

    /* Muestra un mensaje indicando que la imagen se cargó */
    public void cargarFoto() {
        System.out.println("[RESULTADO]: Foto cargada desde " + (urlImagen == null || urlImagen.isEmpty() ? "(sin URL)" : urlImagen) + ".");
    }

    /* Cambia la URL de la foto y la carga */
    public void cargarFoto(String nuevaUrl) {
        setUrlImagen(nuevaUrl);
        cargarFoto();
    }

    /* Copia la URL y el estado del fondo desde otra foto de referencia */
    public void cargarFoto(FotoPrenda referencia) {
        if (referencia != null) {
            setUrlImagen(referencia.getUrlImagen());
            setFondoEliminado(referencia.isFondoEliminado());
            cargarFoto();
        }
    }

    /* Marca la foto como sin fondo si tiene una ruta válida */
    public boolean quitarFondo() {
        if (urlImagen == null || urlImagen.isEmpty()) {
            return false;
        }
        fondoEliminado = true;
        return true;
    }

    /* Quita el fondo a otra foto enviada por parámetro */
    public boolean quitarFondo(FotoPrenda referencia) {
        if (referencia == null) {
            return false;
        }
        return referencia.quitarFondo();
    }

    /* Dos fotos son iguales si apuntan a la misma ruta y tienen el mismo formato */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof FotoPrenda that)) return false;
        return Objects.equals(urlImagen, that.urlImagen) && formato == that.formato;
    }

    /* Genera el código numérico único coherente con equals */
    @Override
    public int hashCode() {
        return Objects.hash(urlImagen, formato);
    }

    /* Muestra un resumen en texto de la foto */
    @Override
    public String toString() {
        return "FotoPrenda{" +
                "idFoto=" + idFoto +
                ", urlImagen='" + urlImagen + '\'' +
                ", formato=" + formato +
                ", fondoEliminado=" + fondoEliminado +
                '}';
    }
}