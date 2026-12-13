package dominio;

import util.Validador;
import java.util.Objects;

/*
 * Clase PrendaSuperior:
 * Representa ropa para el torso (camisetas, camisas, buzos o chaquetas).
 * Hereda de Prenda y añade el tipo de manga y el nivel de abrigo.
 */
public class PrendaSuperior extends Prenda {
    private String tipoManga;
    private String nivelAbrigo;

    /* Constructor vacío: crea una prenda superior de manga corta y abrigo ligero */
    public PrendaSuperior() {
        this(0, "Nueva Prenda", "Blanco", true, "Casual", "Templado", "Corta", "Ligero");
    }

    /* Constructor completo: envía datos generales a Prenda y guarda manga y nivel de abrigo */
    public PrendaSuperior(int idPrenda, String nombre, String color, boolean disponibleLimpia, String ocasionUso,
                          String tipoClimaIdeal, String tipoManga, String nivelAbrigo) {
        super(idPrenda, nombre, color, disponibleLimpia, ocasionUso, tipoClimaIdeal);
        this.tipoManga = (tipoManga != null && Validador.validarCaracteres(tipoManga)) ? tipoManga.trim() : "Corta";
        this.nivelAbrigo = (nivelAbrigo != null && Validador.validarNivelAbrigo(nivelAbrigo)) ? nivelAbrigo.trim() : "Ligero";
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

    public String getNivelAbrigo() {
        return nivelAbrigo;
    }

    public void setNivelAbrigo(String nivelAbrigo) {
        if (nivelAbrigo != null && Validador.validarNivelAbrigo(nivelAbrigo)) {
            this.nivelAbrigo = nivelAbrigo.trim();
        }
    }

    /* Devuelve true si la prenda abriga lo suficiente (nivel Medio o Alto) */
    public boolean evaluarCapas() {
        return "medio".equalsIgnoreCase(nivelAbrigo) || "alto".equalsIgnoreCase(nivelAbrigo);
    }

    /* Evalúa si el nivel de abrigo sirve para el clima enviado */
    public boolean evaluarCapas(Clima clima) {
        if (clima == null) {
            return evaluarCapas();
        }
        if ("Frío".equalsIgnoreCase(clima.getSensacionTermica())) {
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
    public void actualizarPrendaSuperior(String tipoManga, String nivelAbrigo) {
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

    @Override
    public String toString() {
        return "PrendaSuperior{" + super.toString() +
                ", tipoManga='" + tipoManga + '\'' +
                ", nivelAbrigo='" + nivelAbrigo + '\'' +
                '}';
    }
    @Override
    public String obtenerDetalleEspecifico() {
        return "Manga: " + tipoManga + " | Abrigo: " + nivelAbrigo;
    }
}