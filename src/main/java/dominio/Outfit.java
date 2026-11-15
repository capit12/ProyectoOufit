package dominio;

import util.Validador;
import java.time.LocalDate;
import java.util.Arrays;

public class Outfit {
    private static final String[] DIAS = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

    private int idOutfit;
    private LocalDate fechaSugerencia;
    private String ocasionEvento;
    private int valoracion;
    private Prenda[] prendas = new Prenda[0]; // agregación: las prendas existen en el armario aunque no haya outfit

    public Outfit() {
        this(0, LocalDate.now(), "Casual", 5);
    }

    public Outfit(int idOutfit, LocalDate fechaSugerencia, String ocasionEvento, int valoracion) {
        this.idOutfit = idOutfit;
        this.fechaSugerencia = fechaSugerencia;
        this.ocasionEvento = ocasionEvento;
        this.valoracion = valoracion;
    }
    //GETTERS Y SETTERS
    public int getIdOutfit() {
        return idOutfit;
    }
    public void setIdOutfit(int idOutfit) {
        this.idOutfit = idOutfit;
    }

    public LocalDate getFechaSugerencia() {
        return fechaSugerencia;
    }
    public void setFechaSugerencia(LocalDate fechaSugerencia) {
        if (fechaSugerencia != null) {
            this.fechaSugerencia = fechaSugerencia;
        }
    }

    /** Día de la semana (en español) calculado a partir de la fecha de la sugerencia. */
    public String getDiaSemana() {
        return DIAS[fechaSugerencia.getDayOfWeek().getValue() - 1];
    }

    public String getOcasionEvento() {
        return ocasionEvento;
    }
    public void setOcasionEvento(String ocasionEvento) {
        if (Validador.validarOcasion(ocasionEvento)) {
            this.ocasionEvento = ocasionEvento;
        }
    }

    public int getValoracion() {
        return valoracion;
    }
    public void setValoracion(int valoracion) {
        this.valoracion = valoracion;
    }

    public Prenda[] getPrendas() {
        return prendas;
    }
    public void agregarPrenda(Prenda prenda) {
        if (prenda != null) {
            prendas = Arrays.copyOf(prendas, prendas.length + 1);
            prendas[prendas.length - 1] = prenda;
        }
    }
    /** Reemplaza la prenda del mismo tipo (superior, inferior, calzado...) o la agrega si el outfit no tenía una. */
    public void reemplazarPrenda(Prenda nueva) {
        if (nueva == null) {
            return;
        }
        for (int i = 0; i < prendas.length; i++) {
            if (prendas[i].getClass() == nueva.getClass()) {
                prendas[i] = nueva;
                return;
            }
        }
        prendas = Arrays.copyOf(prendas, prendas.length + 1);
        prendas[prendas.length - 1] = nueva;
    }

    //METODOS
    public void valorarOutfit(int puntos) {
        this.valoracion = puntos;
        System.out.println("[RESULTADO]: Puntuación de " + puntos + " estrellas guardada.");
    }

    @Override
    public String toString() {
        StringBuilder nombres = new StringBuilder();
        for (Prenda p : prendas) {
            if (nombres.length() > 0) nombres.append(", ");
            nombres.append(p.getNombre());
        }
        return "Outfit{" +
                "idOutfit=" + idOutfit +
                ", fechaSugerencia=" + fechaSugerencia +
                ", ocasionEvento='" + ocasionEvento + '\'' +
                ", valoracion=" + valoracion +
                ", prendas=[" + nombres + "]" +
                '}';
    }
}
