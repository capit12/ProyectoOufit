package dominio;

import util.Validador;

/*
- Clase PrendaInferior:
- Representa ropa para la parte baja del cuerpo (pantalones, jeans, faldas o shorts).
- Hereda de Prenda y añade el tipo de corte y el largo.
 */
public class PrendaInferior extends Prenda {
    private String corte;
    private String largo;

    /* Constructor vacío: crea una prenda inferior de corte recto y largo */
    public PrendaInferior() {
        this(0, "Nueva Prenda", "Blanco", true, TipoOcasion.CASUAL, SensacionTermica.TEMPLADO, "Recto", "Largo");
    }

    /* Constructor completo: pasa los datos generales a Prenda y guarda corte y largo */
    public PrendaInferior(int idPrenda, String nombre, String color, boolean disponibleLimpia,
                          TipoOcasion ocasionUso, SensacionTermica tipoClimaIdeal,
                          String corte, String largo) {
        super(idPrenda, nombre, color, disponibleLimpia, ocasionUso, tipoClimaIdeal);
        this.corte = (corte != null && Validador.validarCaracteres(corte)) ? corte.trim() : "Recto";
        this.largo = (largo != null && Validador.validarCaracteres(largo)) ? largo.trim() : "Largo";
    }

    /* Getters y Setters propios */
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

    /* Verifica si combina con una prenda superior (ambas limpias y para la misma ocasión) */
    public boolean verificarCombinacionSuperior(PrendaSuperior superior) {
        if (superior == null || getOcasionUso() == null) {
            return false;
        }
        return isDisponibleLimpia() && superior.isDisponibleLimpia()
                && getOcasionUso() == superior.getOcasionUso();
    }

    /* Verifica combinación usando otra prenda inferior de referencia */
    public boolean verificarCombinacionSuperior(PrendaSuperior superior, PrendaInferior referencia) {
        if (superior == null || referencia == null) {
            return false;
        }
        return referencia.verificarCombinacionSuperior(superior);
    }

    /* Actualiza el corte y el largo */
    public void actualizarPrendaInferior(String corte, String largo) {
        setCorte(corte);
        setLargo(largo);
    }

    /* Copia el corte y largo desde otra prenda inferior */
    public void actualizarPrendaInferior(PrendaInferior referencia) {
        if (referencia != null) {
            setCorte(referencia.getCorte());
            setLargo(referencia.getLargo());
        }
    }

    /* Devuelve los datos de Prenda más los detalles de la prenda inferior */
    @Override
    public String toString() {
        return "PrendaInferior{" + super.toString() +
                ", corte='" + corte + '\'' +
                ", largo='" + largo + '\'' +
                '}';
    }

    /* Devuelve el detalle específico propio de la prenda inferior */
    @Override
    public String obtenerDetalleEspecifico() {
        return "Corte: " + corte + " | Largo: " + largo;
    }
}