package dominio;

import util.Validador;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Objects;

/*
 * Clase Outfit:
 * Representa una combinación completa de ropa (por ejemplo: camisa + pantalón + zapatos)
 * sugerida para una fecha y una ocasión, con su calificación en estrellas.
 */
public class Outfit {
    private static final int CAPACIDAD_INICIAL = 3;
    private static final String[] DIAS = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

    private int idOutfit;
    private LocalDate fechaSugerencia;
    private String ocasionEvento;
    private int valoracion;
    private Prenda[] prendas;
    private int totalPrendas;

    /* Constructor vacío: crea un outfit casual para hoy con valoración 3 */
    public Outfit() {
        this(0, LocalDate.now(), "Casual", 3);
    }

    /* Constructor con datos: valida la fecha, ocasión y puntuación (1 a 5) */
    public Outfit(int idOutfit, LocalDate fechaSugerencia, String ocasionEvento, int valoracion) {
        this.idOutfit = (idOutfit >= 0) ? idOutfit : 0;
        this.fechaSugerencia = (fechaSugerencia != null) ? fechaSugerencia : LocalDate.now();
        this.ocasionEvento = (ocasionEvento != null && Validador.validarOcasion(ocasionEvento))
                ? ocasionEvento.trim() : "Casual";
        this.valoracion = (valoracion >= 1 && valoracion <= 5) ? valoracion : 3;
        this.prendas = new Prenda[CAPACIDAD_INICIAL];
        this.totalPrendas = 0;
    }

    /* Getters y Setters */
    public int getIdOutfit() {
        return idOutfit;
    }

    public void setIdOutfit(int idOutfit) {
        if (idOutfit >= 0) {
            this.idOutfit = idOutfit;
        }
    }

    public LocalDate getFechaSugerencia() {
        return fechaSugerencia;
    }

    public void setFechaSugerencia(LocalDate fechaSugerencia) {
        if (fechaSugerencia != null) {
            this.fechaSugerencia = fechaSugerencia;
        }
    }

    /* Devuelve el nombre del día de la semana (Lunes a Domingo) según la fecha */
    public String getDiaSemana() {
        LocalDate fecha = (fechaSugerencia != null) ? fechaSugerencia : LocalDate.now();
        return DIAS[fecha.getDayOfWeek().getValue() - 1];
    }

    public String getOcasionEvento() {
        return ocasionEvento;
    }

    public void setOcasionEvento(String ocasionEvento) {
        if (ocasionEvento != null && Validador.validarOcasion(ocasionEvento)) {
            this.ocasionEvento = ocasionEvento.trim();
        }
    }

    public int getValoracion() {
        return valoracion;
    }

    public void setValoracion(int valoracion) {
        if (valoracion >= 1 && valoracion <= 5) {
            this.valoracion = valoracion;
        }
    }

    public int getTotalPrendas() {
        return totalPrendas;
    }

    /* Devuelve solo las prendas que forman parte del outfit */
    public Prenda[] getPrendas() {
        Prenda[] copia = new Prenda[totalPrendas];
        System.arraycopy(prendas, 0, copia, 0, totalPrendas);
        return copia;
    }

    public void setPrendas(Prenda[] nuevasPrendas) {
        if (nuevasPrendas != null) {
            int capacidad = Math.max(CAPACIDAD_INICIAL, nuevasPrendas.length);
            this.prendas = new Prenda[capacidad];
            this.totalPrendas = 0;
            for (Prenda p : nuevasPrendas) {
                if (p != null) {
                    this.prendas[totalPrendas++] = p;
                }
            }
        }
    }

    /* Revisa si una prenda ya está incluida en este outfit */
    public boolean existePrenda(Prenda prenda) {
        if (prenda == null) return false;
        for (int i = 0; i < totalPrendas; i++) {
            if (prendas[i].equals(prenda)) {
                return true;
            }
        }
        return false;
    }

    /* Agrega una prenda al conjunto y amplía la capacidad si hace falta */
    public boolean agregarPrenda(Prenda prenda) {
        if (prenda == null || existePrenda(prenda)) {
            return false;
        }
        if (totalPrendas == prendas.length) {
            Prenda[] ampliado = new Prenda[prendas.length + CAPACIDAD_INICIAL];
            System.arraycopy(prendas, 0, ampliado, 0, totalPrendas);
            prendas = ampliado;
        }
        prendas[totalPrendas] = prenda;
        totalPrendas++;
        return true;
    }

    /* Busca una prenda ya existente en el armario por ID y la agrega al outfit */
    public boolean agregarPrenda(Prenda[] prendasArmario, int idPrenda) {
        if (prendasArmario == null) return false;
        for (Prenda existente : prendasArmario) {
            if (existente != null && existente.getIdPrenda() == idPrenda) {
                return agregarPrenda(existente);
            }
        }
        return false;
    }

    /* Obtiene una prenda del outfit por su posición */
    public Prenda consultarPrenda(int indice) {
        if (indice >= 0 && indice < totalPrendas) {
            return prendas[indice];
        }
        return null;
    }

    /* Busca una prenda dentro del outfit */
    public Prenda consultarPrenda(Prenda buscada) {
        if (buscada == null) return null;
        for (int i = 0; i < totalPrendas; i++) {
            if (prendas[i].equals(buscada)) {
                return prendas[i];
            }
        }
        return null;
    }

    /* Cambia la prenda de una posición por otra nueva */
    public boolean editarPrenda(int indice, Prenda nuevaPrenda) {
        if (indice < 0 || indice >= totalPrendas || nuevaPrenda == null) {
            return false;
        }
        if (!prendas[indice].equals(nuevaPrenda) && existePrenda(nuevaPrenda)) {
            return false;
        }
        prendas[indice] = nuevaPrenda;
        return true;
    }

    /* Busca una prenda específica del outfit y la reemplaza por otra */
    public boolean editarPrenda(Prenda actual, Prenda nuevaPrenda) {
        if (actual == null || nuevaPrenda == null) return false;
        for (int i = 0; i < totalPrendas; i++) {
            if (prendas[i].equals(actual)) {
                return editarPrenda(i, nuevaPrenda);
            }
        }
        return false;
    }

    /* Quita una prenda del outfit por índice y reorganiza las demás */
    public Prenda eliminarPrenda(int indice) {
        if (indice < 0 || indice >= totalPrendas) {
            return null;
        }
        Prenda eliminada = prendas[indice];
        int elementosAMover = totalPrendas - indice - 1;
        if (elementosAMover > 0) {
            System.arraycopy(prendas, indice + 1, prendas, indice, elementosAMover);
        }
        prendas[totalPrendas - 1] = null;
        totalPrendas--;
        return eliminada;
    }

    /* Quita una prenda específica del outfit */
    public boolean eliminarPrenda(Prenda prenda) {
        if (prenda == null) return false;
        for (int i = 0; i < totalPrendas; i++) {
            if (prendas[i].equals(prenda)) {
                eliminarPrenda(i);
                return true;
            }
        }
        return false;
    }

    /* Cambia una prenda del mismo tipo (ej. camisa por otra camisa) o la agrega si no había */
    public void reemplazarPrenda(Prenda nueva) {
        if (nueva == null) return;
        for (int i = 0; i < totalPrendas; i++) {
            if (prendas[i].getClass() == nueva.getClass()) {
                prendas[i] = nueva;
                return;
            }
        }
        agregarPrenda(nueva);
    }

    /* Asigna una calificación de 1 a 5 estrellas al outfit */
    public void valorarOutfit(int puntos) {
        if (puntos >= 1 && puntos <= 5) {
            this.valoracion = puntos;
            System.out.println("[RESULTADO]: Outfit valorado con " + puntos + "/5 estrellas.");
        } else {
            System.out.println("[ERROR]: La valoración debe estar entre 1 y 5.");
        }
    }

    /* Copia la puntuación de estrellas de otro outfit de referencia */
    public void valorarOutfit(Outfit referencia) {
        if (referencia != null) {
            valorarOutfit(referencia.getValoracion());
        }
    }

    /* Dos outfits son iguales si tienen la misma fecha, ocasión y exactamente las mismas prendas */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Outfit outfit)) return false;
        return Objects.equals(fechaSugerencia, outfit.fechaSugerencia)
                && Objects.equals(ocasionEvento != null ? ocasionEvento.toLowerCase() : null,
                outfit.ocasionEvento != null ? outfit.ocasionEvento.toLowerCase() : null)
                && Objects.deepEquals(getPrendas(), outfit.getPrendas());
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                fechaSugerencia,
                ocasionEvento != null ? ocasionEvento.toLowerCase() : null,
                Arrays.hashCode(getPrendas())
        );
    }

    @Override
    public String toString() {
        String listaNombres = "";
        for (int i = 0; i < totalPrendas; i++) {
            if (i > 0) listaNombres += ", ";
            listaNombres += prendas[i].getNombre();
        }
        return "Outfit{" +
                "idOutfit=" + idOutfit +
                ", dia='" + getDiaSemana() + '\'' +
                ", fechaSugerencia=" + fechaSugerencia +
                ", ocasionEvento='" + ocasionEvento + '\'' +
                ", valoracion=" + valoracion +
                ", prendas=[" + listaNombres + "]" +
                '}';
    }
}