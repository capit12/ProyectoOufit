package dominio;

import util.Validador;

public class PrendaSuperior extends Prenda {
    private String tipoManga;
    private String nivelAbrigo;

    public PrendaSuperior() {
        super();
        this.tipoManga = "Corta";
        this.nivelAbrigo = "Ligero";
    }

    public PrendaSuperior(int idPrenda, String nombre, String color, boolean disponibleLimpia, String ocasionUso,
                          String tipoClimaIdeal, String tipoManga, String nivelAbrigo) {
        super(idPrenda, nombre, color, disponibleLimpia, ocasionUso, tipoClimaIdeal);
        this.tipoManga = tipoManga;
        this.nivelAbrigo = nivelAbrigo;
    }

    //GETTERS Y SETTERS
    public String getTipoManga() {
        return tipoManga;
    }
    public void setTipoManga(String tipoManga) {
        if (Validador.validarCaracteres(tipoManga)) {
            this.tipoManga = tipoManga;
        }
    }

    public String getNivelAbrigo() {
        return nivelAbrigo;
    }
    public void setNivelAbrigo(String nivelAbrigo) {
        if (Validador.validarNivelAbrigo(nivelAbrigo)) {
            this.nivelAbrigo = nivelAbrigo;
        }
    }

    //METODOS
    /** true si la prenda abriga lo suficiente (nivel Medio o Alto) para usarse como una de las capas del outfit. */
    public boolean evaluarCapas() {
        return "medio".equalsIgnoreCase(nivelAbrigo) || "alto".equalsIgnoreCase(nivelAbrigo);
    }

    @Override
    public String toString() {
        return "PrendaSuperior{" + super.toString() +
                ", tipoManga='" + tipoManga + '\'' +
                ", nivelAbrigo='" + nivelAbrigo + '\'' +
                '}';
    }
}
