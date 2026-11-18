package dominio;

import util.Validador;
import java.util.Objects;

public class Calzado extends Prenda {
    private String tipoSuela;
    private boolean impermeable;

    // CONSTRUCTORES
    public Calzado() {
        this(0, "Nueva Prenda", "Blanco", true, "Casual", "Templado", "Goma", false);
    }

    public Calzado(int idPrenda, String nombre, String color, boolean disponibleLimpia, String ocasionUso,
                   String tipoClimaIdeal, String tipoSuela, boolean impermeable) {
        super(idPrenda, nombre, color, disponibleLimpia, ocasionUso, tipoClimaIdeal);
        this.tipoSuela = (tipoSuela != null && Validador.validarCaracteres(tipoSuela))
                ? tipoSuela.trim() : "Goma";
        this.impermeable = impermeable;
    }

    // GETTERS Y SETTERS
    public String getTipoSuela() {
        return tipoSuela;
    }

    public void setTipoSuela(String tipoSuela) {
        if (tipoSuela != null && Validador.validarCaracteres(tipoSuela)) {
            this.tipoSuela = tipoSuela.trim();
        }
    }

    public boolean isImpermeable() {
        return impermeable;
    }

    public void setImpermeable(boolean impermeable) {
        this.impermeable = impermeable;
    }

    // METODOS
    public boolean esAptoParaLluvia() {
        return impermeable;
    }

    public boolean esAptoParaLluvia(Clima clima) {
        if (clima == null) {
            return impermeable;
        }
        return !clima.verificarLluvia() || impermeable;
    }

    public boolean esAptoParaLluvia(Calzado otroCalzado) {
        if (otroCalzado == null) {
            return false;
        }
        return this.impermeable || otroCalzado.isImpermeable();
    }

    public void actualizarCalzado(String tipoSuela, boolean impermeable) {
        setTipoSuela(tipoSuela);
        setImpermeable(impermeable);
    }

    public void actualizarCalzado(Calzado referencia) {
        if (referencia != null) {
            setTipoSuela(referencia.getTipoSuela());
            setImpermeable(referencia.isImpermeable());
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Calzado)) return false;
        if (!super.equals(obj)) return false;
        Calzado otro = (Calzado) obj;
        return this.impermeable == otro.impermeable
                && Objects.equals(this.tipoSuela, otro.tipoSuela);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), tipoSuela, impermeable);
    }

    @Override
    public String toString() {
        return "Calzado{" + super.toString() +
                ", tipoSuela='" + tipoSuela + '\'' +
                ", impermeable=" + impermeable +
                '}';
    }
}