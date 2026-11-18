package dominio;

import util.Validador;
import java.util.Objects;

public class PrendaInferior extends Prenda {
    private String corte;
    private String largo;

    // CONSTRUCTORES
    public PrendaInferior() {
        this(0, "Nueva Prenda", "Blanco", true, "Casual", "Templado", "Recto", "Largo");
    }

    public PrendaInferior(int idPrenda, String nombre, String color, boolean disponibleLimpia, String ocasionUso,
                          String tipoClimaIdeal, String corte, String largo) {
        super(idPrenda, nombre, color, disponibleLimpia, ocasionUso, tipoClimaIdeal);
        this.corte = (corte != null && Validador.validarCaracteres(corte)) ? corte.trim() : "Recto";
        this.largo = (largo != null && Validador.validarCaracteres(largo)) ? largo.trim() : "Largo";
    }

    // GETTERS Y SETTERS
    public String getCorte() {
        return corte;
    }

    public void setCorte(String corte) {
        if (corte != null && Validador.validarCaracteres(corte)) {
            this.corte = corte.trim();
        }
    }

    public String getLargo() {
        return largo;
    }

    public void setLargo(String largo) {
        if (largo != null && Validador.validarCaracteres(largo)) {
            this.largo = largo.trim();
        }
    }

    // METODOS
    public boolean verificarCombinacionSuperior(PrendaSuperior superior) {
        if (superior == null || getOcasionUso() == null) {
            return false;
        }
        return isDisponibleLimpia() && superior.isDisponibleLimpia()
                && getOcasionUso().equalsIgnoreCase(superior.getOcasionUso());
    }

    public boolean verificarCombinacionSuperior(PrendaSuperior superior, PrendaInferior referencia) {
        if (superior == null || referencia == null) {
            return false;
        }
        return referencia.verificarCombinacionSuperior(superior);
    }

    public void actualizarPrendaInferior(String corte, String largo) {
        setCorte(corte);
        setLargo(largo);
    }

    public void actualizarPrendaInferior(PrendaInferior referencia) {
        if (referencia != null) {
            setCorte(referencia.getCorte());
            setLargo(referencia.getLargo());
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof PrendaInferior)) return false;
        if (!super.equals(obj)) return false;
        PrendaInferior otra = (PrendaInferior) obj;
        return Objects.equals(this.corte, otra.corte)
                && Objects.equals(this.largo, otra.largo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), corte, largo);
    }

    @Override
    public String toString() {
        return "PrendaInferior{" + super.toString() +
                ", corte='" + corte + '\'' +
                ", largo='" + largo + '\'' +
                '}';
    }
}