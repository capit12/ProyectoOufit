package dominio;

import util.Validador;

public class Calzado extends Prenda {
    private String tipoSuela;
    private boolean impermeable;

    public Calzado() {
        super();
        this.tipoSuela = "Goma";
        this.impermeable = false;
    }

    public Calzado(int idPrenda, String nombre, String color, boolean disponibleLimpia, String ocasionUso,
                   String tipoClimaIdeal, String tipoSuela, boolean impermeable) {
        super(idPrenda, nombre, color, disponibleLimpia, ocasionUso, tipoClimaIdeal);
        this.tipoSuela = tipoSuela;
        this.impermeable = impermeable;
    }

    //GETTERS Y SETTERS
    public String getTipoSuela() {
        return tipoSuela;
    }

    public void setTipoSuela(String tipoSuela) {
        if (tipoSuela != null && Validador.validarCaracteres(tipoSuela)) {
            this.tipoSuela = tipoSuela;
        }
    }

    public boolean isImpermeable() {
        return impermeable;
    }
    public void setImpermeable(boolean impermeable) {
        this.impermeable = impermeable;
    }

    //METODOS
    public boolean esAptoParaLluvia() {
        return impermeable;
    }

    @Override
    public String toString() {
        return "Calzado{" + super.toString() +
                ", tipoSuela='" + tipoSuela + '\'' +
                ", impermeable=" + impermeable +
                '}';
    }
}
