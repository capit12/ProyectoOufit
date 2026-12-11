package dominio;

import util.Validador;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Objects;

public class Outfit {
    private static final int CAPACIDAD_INICIAL = 3;
    private static final String[] DIAS = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

    private int idOutfit;
    private LocalDate fechaSugerencia;
    private String ocasionEvento;
    private int valoracion;
    private Prenda[] prendas;
    private int totalPrendas;

    // CONSTRUCTORES
    public Outfit() {
        this(0, LocalDate.now(), "Casual", 3);
    }

    public Outfit(int idOutfit, LocalDate fechaSugerencia, String ocasionEvento, int valoracion) {
        this.idOutfit = (idOutfit >= 0) ? idOutfit : 0;
        this.fechaSugerencia = (fechaSugerencia != null) ? fechaSugerencia : LocalDate.now();
        this.ocasionEvento = (ocasionEvento != null && Validador.validarOcasion(ocasionEvento))
                ? ocasionEvento.trim() : "Casual";
        this.valoracion = (valoracion >= 1 && valoracion <= 5) ? valoracion : 3;
        this.prendas = new Prenda[CAPACIDAD_INICIAL];
        this.totalPrendas = 0;
    }

    // GETTERS Y SETTERS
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

    // CRUD CONTROLADO POR CONTADOR totalPrendas
    public boolean existePrenda(Prenda prenda) {
        if (prenda == null) return false;
        for (int i = 0; i < totalPrendas; i++) {
            if (prendas[i].equals(prenda)) {
                return true;
            }
        }
        return false;
    }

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

    // Sobrecarga: busca una Prenda que YA existe en el armario por su ID (sin crear otra)
    public boolean agregarPrenda(Prenda[] prendasArmario, int idPrenda) {
        if (prendasArmario == null) return false;
        for (Prenda existente : prendasArmario) {
            if (existente != null && existente.getIdPrenda() == idPrenda) {
                return agregarPrenda(existente);
            }
        }
        return false;
    }

    public Prenda consultarPrenda(int indice) {
        if (indice >= 0 && indice < totalPrendas) {
            return prendas[indice];
        }
        return null;
    }

    public Prenda consultarPrenda(Prenda buscada) {
        if (buscada == null) return null;
        for (int i = 0; i < totalPrendas; i++) {
            if (prendas[i].equals(buscada)) {
                return prendas[i];
            }
        }
        return null;
    }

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

    public boolean editarPrenda(Prenda actual, Prenda nuevaPrenda) {
        if (actual == null || nuevaPrenda == null) return false;
        for (int i = 0; i < totalPrendas; i++) {
            if (prendas[i].equals(actual)) {
                return editarPrenda(i, nuevaPrenda);
            }
        }
        return false;
    }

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

    // METODOS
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

    public void valorarOutfit(int puntos) {
        if (puntos >= 1 && puntos <= 5) {
            this.valoracion = puntos;
            System.out.println("[RESULTADO]: Outfit valorado con " + puntos + "/5 estrellas.");
        } else {
            System.out.println("[ERROR]: La valoración debe estar entre 1 y 5.");
        }
    }

    public void valorarOutfit(Outfit referencia) {
        if (referencia != null) {
            valorarOutfit(referencia.getValoracion());
        }
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Outfit outfit)) return false;
        return idOutfit == outfit.idOutfit
                && valoracion == outfit.valoracion
                && Objects.equals(ocasionEvento, outfit.ocasionEvento)
                && Objects.deepEquals(getPrendas(), outfit.getPrendas());
    }

    @Override
    public int hashCode() {
        return Objects.hash(idOutfit, ocasionEvento, valoracion, Arrays.hashCode(getPrendas()));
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