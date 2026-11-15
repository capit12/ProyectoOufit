package dominio;

import util.Validador;

public class PrendaInferior extends Prenda {
    private String corte;
    private String largo;

    public PrendaInferior() {
        super();
        this.corte = "Recto";
        this.largo = "Largo";
    }

    public PrendaInferior(int idPrenda, String nombre, String color, boolean disponibleLimpia, String ocasionUso,
                          String tipoClimaIdeal, String corte, String largo) {
        super(idPrenda, nombre, color, disponibleLimpia, ocasionUso, tipoClimaIdeal);
        this.corte = corte;
        this.largo = largo;
    }

    //GETTERS Y SETTERS
    public String getCorte() {
        return corte;
    }
    public void setCorte(String corte) {
        if (Validador.validarCaracteres(corte)) {
            this.corte = corte;
        }
    }

    public String getLargo() {
        return largo;
    }
    public void setLargo(String largo) {
        if (Validador.validarCaracteres(largo)) {
            this.largo = largo;
        }
    }

    //METODOS
    /** Combina bien con la prenda superior si ambas están limpias y son para la misma ocasión de uso. */
    public boolean verificarCombinacionSuperior(PrendaSuperior superior) {
        if (superior == null) {
            return false;
        }
        return isDisponibleLimpia() && superior.isDisponibleLimpia()
                && getOcasionUso().equalsIgnoreCase(superior.getOcasionUso());
    }

    @Override
    public String toString() {
        return "PrendaInferior{" + super.toString() +
                ", corte='" + corte + '\'' +
                ", largo='" + largo + '\'' +
                '}';
    }
}
