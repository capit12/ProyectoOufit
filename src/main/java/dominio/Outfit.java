package dominio;

import util.Validador;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Objects;

public class Outfit {
    private static final String[] DIAS = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

    private int idOutfit;
    private LocalDate fechaSugerencia;
    private String ocasionEvento;
    private int valoracion;
    private Prenda[] prendas;

    // CONSTRUCTORES
    public Outfit() {
        this(0, LocalDate.now(), "Casual", 5);
    }

    public Outfit(int idOutfit, LocalDate fechaSugerencia, String ocasionEvento, int valoracion) {
        super();
        this.idOutfit = (idOutfit >= 0) ? idOutfit : 0;
        this.fechaSugerencia = (fechaSugerencia != null) ? fechaSugerencia : LocalDate.now();
        this.ocasionEvento = (ocasionEvento != null && Validador.validarOcasion(ocasionEvento)) ? ocasionEvento.trim() : "Casual";
        this.valoracion = (valoracion >= 1 && valoracion <= 5) ? valoracion : 5;
        this.prendas = new Prenda[0];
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

    public Prenda[] getPrendas() {
        return Arrays.copyOf(prendas, prendas.length);
    }

    public void setPrendas(Prenda[] prendas) {
        if (prendas != null) {
            this.prendas = Arrays.copyOf(prendas, prendas.length);
        }
    }

    // CRUD Y RELACIONES (1 A MUCHOS CON PRENDA)
    public boolean existePrenda(Prenda prenda) {
        if (prenda == null) return false;
        for (Prenda p : prendas) {
            if (p != null && p.equals(prenda)) {
                return true;
            }
        }
        return false;
    }

    // Crear (sobrecargado)
    public void agregarPrenda(Prenda prenda) {
        if (prenda != null && !existePrenda(prenda)) {
            prendas = Arrays.copyOf(prendas, prendas.length + 1);
            prendas[prendas.length - 1] = prenda;
        }
    }

    public void agregarPrenda(int idPrenda, String nombre, String color, boolean disponibleLimpia,
                              String ocasionUso, String tipoClimaIdeal) {
        agregarPrenda(new Prenda(idPrenda, nombre, color, disponibleLimpia, ocasionUso, tipoClimaIdeal));
    }

    // Consultar (sobrecargado)
    public Prenda consultarPrenda(int indice) {
        if (indice >= 0 && indice < prendas.length) {
            return prendas[indice];
        }
        return null;
    }

    public Prenda consultarPrenda(Prenda buscada) {
        if (buscada == null) return null;
        for (Prenda p : prendas) {
            if (p != null && p.equals(buscada)) {
                return p;
            }
        }
        return null;
    }

    // Editar (sobrecargado)
    public boolean editarPrenda(int indice, Prenda nuevaPrenda) {
        if (indice < 0 || indice >= prendas.length || nuevaPrenda == null) {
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
        for (int i = 0; i < prendas.length; i++) {
            if (prendas[i] != null && prendas[i].equals(actual)) {
                return editarPrenda(i, nuevaPrenda);
            }
        }
        return false;
    }

    // Eliminar (sobrecargado)
    public Prenda eliminarPrenda(int indice) {
        if (indice < 0 || indice >= prendas.length) {
            return null;
        }
        Prenda eliminada = prendas[indice];
        Prenda[] nuevo = new Prenda[prendas.length - 1];
        for (int i = 0, j = 0; i < prendas.length; i++) {
            if (i != indice) {
                nuevo[j++] = prendas[i];
            }
        }
        prendas = nuevo;
        return eliminada;
    }

    public boolean eliminarPrenda(Prenda prenda) {
        if (prenda == null) return false;
        for (int i = 0; i < prendas.length; i++) {
            if (prendas[i] != null && prendas[i].equals(prenda)) {
                eliminarPrenda(i);
                return true;
            }
        }
        return false;
    }

    // METODOS
    public void reemplazarPrenda(Prenda nueva) {
        if (nueva == null) {
            return;
        }
        for (int i = 0; i < prendas.length; i++) {
            if (prendas[i] != null && prendas[i].getClass() == nueva.getClass()) {
                if (!prendas[i].equals(nueva) && existePrenda(nueva)) {
                    return;
                }
                prendas[i] = nueva;
                return;
            }
        }
        if (!existePrenda(nueva)) {
            prendas = Arrays.copyOf(prendas, prendas.length + 1);
            prendas[prendas.length - 1] = nueva;
        }
    }

    public void valorarOutfit(int puntos) {
        if (puntos >= 1 && puntos <= 5) {
            this.valoracion = puntos;
            System.out.println("[RESULTADO]: Puntuación de " + puntos + " estrellas guardada.");
        } else {
            System.out.println("[ERROR]: La valoración debe estar entre 1 y 5 estrellas.");
        }
    }

    public void valorarOutfit(Outfit referencia) {
        if (referencia != null) {
            valorarOutfit(referencia.getValoracion());
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Outfit)) return false;
        Outfit otro = (Outfit) obj;
        return this.idOutfit == otro.idOutfit
                && this.valoracion == otro.valoracion
                && Objects.equals(this.fechaSugerencia, otro.fechaSugerencia)
                && Objects.equals(this.ocasionEvento, otro.ocasionEvento);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idOutfit, fechaSugerencia, ocasionEvento, valoracion);
    }

    @Override
    public String toString() {
        StringBuilder nombres = new StringBuilder();
        for (Prenda p : prendas) {
            if (p != null) {
                if (nombres.length() > 0) nombres.append(", ");
                nombres.append(p.getNombre());
            }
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