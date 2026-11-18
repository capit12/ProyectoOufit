package dominio;

import util.Validador;
import java.util.Objects;

public class PrendaSuperior extends Prenda {
    private String tipoManga;
    private String nivelAbrigo;

    // CONSTRUCTORES
    public PrendaSuperior() {
        this(0, "Nueva Prenda", "Blanco", true, "Casual", "Templado", "Corta", "Ligero");
    }

    public PrendaSuperior(int idPrenda, String nombre, String color, boolean disponibleLimpia, String ocasionUso,
                          String tipoClimaIdeal, String tipoManga, String nivelAbrigo) {
        super(idPrenda, nombre, color, disponibleLimpia, ocasionUso, tipoClimaIdeal);
        this.tipoManga = (tipoManga != null && Validador.validarCaracteres(tipoManga)) ? tipoManga.trim() : "Corta";
        this.nivelAbrigo = (nivelAbrigo != null && Validador.validarNivelAbrigo(nivelAbrigo)) ? nivelAbrigo.trim() : "Ligero";
    }

    // GETTERS Y SETTERS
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

    // METODOS
    public boolean evaluarCapas() {
        return "medio".equalsIgnoreCase(nivelAbrigo) || "alto".equalsIgnoreCase(nivelAbrigo);
    }

    public boolean evaluarCapas(Clima clima) {
        if (clima == null) {
            return evaluarCapas();
        }
        if ("Frío".equalsIgnoreCase(clima.getSensacionTermica())) {
            return evaluarCapas();
        }
        return true;
    }

    public boolean evaluarCapas(PrendaSuperior referencia) {
        if (referencia == null) {
            return false;
        }
        return this.evaluarCapas() || referencia.evaluarCapas();
    }

    public void actualizarPrendaSuperior(String tipoManga, String nivelAbrigo) {
        setTipoManga(tipoManga);
        setNivelAbrigo(nivelAbrigo);
    }

    public void actualizarPrendaSuperior(PrendaSuperior referencia) {
        if (referencia != null) {
            setTipoManga(referencia.getTipoManga());
            setNivelAbrigo(referencia.getNivelAbrigo());
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof PrendaSuperior)) return false;
        if (!super.equals(obj)) return false;
        PrendaSuperior otra = (PrendaSuperior) obj;
        return Objects.equals(this.tipoManga, otra.tipoManga)
                && Objects.equals(this.nivelAbrigo, otra.nivelAbrigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), tipoManga, nivelAbrigo);
    }

    @Override
    public String toString() {
        return "PrendaSuperior{" + super.toString() +
                ", tipoManga='" + tipoManga + '\'' +
                ", nivelAbrigo='" + nivelAbrigo + '\'' +
                '}';
    }
}