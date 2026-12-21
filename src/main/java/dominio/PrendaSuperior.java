package dominio;

import util.Validador;

/*
- Clase PrendaSuperior:
- Representa ropa para el torso (camisetas, camisas, buzos o chaquetas).
- Hereda de Prenda y añade el tipo de manga y el nivel de abrigo.
 */
public class PrendaSuperior extends Prenda {
    private String tipoManga;
    private NivelAbrigo nivelAbrigo;

    /* Constructor vacío: crea una prenda superior de manga corta y abrigo ligero */
    public PrendaSuperior() {
        this(0, "Nueva Prenda", "Blanco", true, TipoOcasion.CASUAL, SensacionTermica.TEMPLADO, "Corta", NivelAbrigo.LIGERO);
    }

    /* Constructor completo: envía datos generales a Prenda y guarda manga y nivel de abrigo */
    public PrendaSuperior(int idPrenda, String nombre, String color, boolean disponibleLimpia,
                          TipoOcasion ocasionUso, SensacionTermica tipoClimaIdeal,
                          String tipoManga, NivelAbrigo nivelAbrigo) {
        super(idPrenda, nombre, color, disponibleLimpia, ocasionUso, tipoClimaIdeal);
        this.tipoManga = (tipoManga != null && Validador.validarCaracteres(tipoManga)) ? tipoManga.trim() : "Corta";
        this.nivelAbrigo = (nivelAbrigo != null) ? nivelAbrigo : NivelAbrigo.LIGERO;
    }

    /* Getters y Setters propios */
    public String getTipoManga() {
        return tipoManga;
    }

    public void setTipoManga(String tipoManga) {
        if (tipoManga != null && Validador.validarCaracteres(tipoManga)) {
            this.tipoManga = tipoManga.trim();
        }
    }

    public NivelAbrigo getNivelAbrigo() {
        return nivelAbrigo;
    }

    public void setNivelAbrigo(NivelAbrigo nivelAbrigo) {
        if (nivelAbrigo != null) {
            this.nivelAbrigo = nivelAbrigo;
        }
    }

    /* Devuelve true si la prenda abriga lo suficiente (nivel MEDIO o ALTO) */
    public boolean evaluarCapas() {
        return nivelAbrigo == NivelAbrigo.MEDIO || nivelAbrigo == NivelAbrigo.ALTO;
    }

    /* Evalúa si el nivel de abrigo sirve para el clima enviado */
    public boolean evaluarCapas(Clima clima) {
        if (clima == null) {
            return evaluarCapas();
        }
        if (clima.getSensacionTermica() == SensacionTermica.FRIO) {
            return evaluarCapas();
        }
        return true;
    }

    /* Revisa si esta prenda o una de referencia abrigan bien */
    public boolean evaluarCapas(PrendaSuperior referencia) {
        if (referencia == null) {
            return false;
        }
        return this.evaluarCapas() || referencia.evaluarCapas();
    }

    /* Actualiza tipo de manga y nivel de abrigo */
    public void actualizarPrendaSuperior(String tipoManga, NivelAbrigo nivelAbrigo) {
        setTipoManga(tipoManga);
        setNivelAbrigo(nivelAbrigo);
    }

    /* Copia manga y abrigo desde otra prenda superior */
    public void actualizarPrendaSuperior(PrendaSuperior referencia) {
        if (referencia != null) {
            setTipoManga(referencia.getTipoManga());
            setNivelAbrigo(referencia.getNivelAbrigo());
        }
    }

    /* Devuelve los datos de Prenda más los detalles de la prenda superior */
    @Override
    public String toString() {
        return "PrendaSuperior{" + super.toString() +
                ", tipoManga='" + tipoManga + '\'' +
                ", nivelAbrigo=" + nivelAbrigo +
                '}';
    }

    /* Devuelve el detalle específico propio de la prenda superior */
    @Override
    public String obtenerDetalleEspecifico() {
        return "Manga: " + tipoManga + " | Abrigo: " + nivelAbrigo;
    }
}