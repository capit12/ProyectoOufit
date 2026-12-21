package dominio;

import util.Validador;

/*
- Clase Calzado:
- Es un tipo especializado de Prenda (hereda de Prenda) para zapatos, tenis o botas.
- Añade el tipo de suela y si resiste el agua.
 */
public class Calzado extends Prenda {
    private String tipoSuela;
    private boolean impermeable;

    /* Constructor vacío: crea un calzado básico de goma no impermeable */
    public Calzado() {
        this(0, "Nueva Prenda", "Blanco", true, TipoOcasion.CASUAL, SensacionTermica.TEMPLADO, "Goma", false);
    }

    /* Constructor completo: envía los datos generales a Prenda y guarda suela e impermeabilidad */
    public Calzado(int idPrenda, String nombre, String color, boolean disponibleLimpia,
                   TipoOcasion ocasionUso, SensacionTermica tipoClimaIdeal,
                   String tipoSuela, boolean impermeable) {
        super(idPrenda, nombre, color, disponibleLimpia, ocasionUso, tipoClimaIdeal);
        this.tipoSuela = (tipoSuela != null && Validador.validarCaracteres(tipoSuela))
                ? tipoSuela.trim() : "Goma";
        this.impermeable = impermeable;
    }

    /* Getters y Setters propios del calzado */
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

    /* Indica si el calzado sirve para días lluviosos */
    public boolean esAptoParaLluvia() {
        return impermeable;
    }

    /* Evalúa si el calzado sirve según un objeto Clima específico */
    public boolean esAptoParaLluvia(Clima clima) {
        if (clima == null) {
            return impermeable;
        }
        return !clima.verificarLluvia() || impermeable;
    }

    /* Compara si este calzado o uno de referencia sirven para la lluvia */
    public boolean esAptoParaLluvia(Calzado otroCalzado) {
        if (otroCalzado == null) {
            return false;
        }
        return this.impermeable || otroCalzado.isImpermeable();
    }

    /* Actualiza la suela y la resistencia al agua */
    public void actualizarCalzado(String tipoSuela, boolean impermeable) {
        setTipoSuela(tipoSuela);
        setImpermeable(impermeable);
    }

    /* Copia las características de suela e impermeabilidad desde otro calzado */
    public void actualizarCalzado(Calzado referencia) {
        if (referencia != null) {
            setTipoSuela(referencia.getTipoSuela());
            setImpermeable(referencia.isImpermeable());
        }
    }

    /* Devuelve los datos de Prenda más los detalles del calzado */
    @Override
    public String toString() {
        return "Calzado{" + super.toString() +
                ", tipoSuela='" + tipoSuela + '\'' +
                ", impermeable=" + impermeable +
                '}';
    }

    /* Devuelve el detalle específico propio del calzado */
    @Override
    public String obtenerDetalleEspecifico() {
        return "Suela: " + tipoSuela + (impermeable ? " | Impermeable" : " | No imp.");
    }
}