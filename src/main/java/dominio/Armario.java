package dominio;

import util.Validador;
import java.io.Serializable;
import java.util.Objects;

public class Armario implements Serializable {
    private static final int CAPACIDAD_INICIAL = 3;

    private int idArmario;
    private String nombreArmario;
    private int totalPrendas;
    private Prenda[] prendas;

    // CONSTRUCTORES
    public Armario() {
        this(0, "Mi Armario");
    }

    public Armario(int idArmario, String nombreArmario) {
        this.idArmario = (idArmario >= 0) ? idArmario : 0;
        this.nombreArmario = (nombreArmario != null && Validador.validarCaracteres(nombreArmario))
                ? nombreArmario.trim() : "Mi Armario";
        this.prendas = new Prenda[CAPACIDAD_INICIAL];
        this.totalPrendas = 0;
    }

    // GETTERS Y SETTERS
    public int getIdArmario() {
        return idArmario;
    }

    public void setIdArmario(int idArmario) {
        if (idArmario >= 0) {
            this.idArmario = idArmario;
        }
    }

    public String getNombreArmario() {
        return nombreArmario;
    }

    public void setNombreArmario(String nombreArmario) {
        if (nombreArmario != null && Validador.validarCaracteres(nombreArmario)) {
            this.nombreArmario = nombreArmario.trim();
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

    // Sobrecarga: busca una Prenda que YA existe en una lista por su ID (sin crear otra)
    public boolean agregarPrenda(Prenda[] prendasExistentes, int idPrenda) {
        if (prendasExistentes == null) return false;
        for (Prenda existente : prendasExistentes) {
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

    public Prenda buscarPrendaPorId(int idPrenda) {
        for (int i = 0; i < totalPrendas; i++) {
            if (prendas[i].getIdPrenda() == idPrenda) {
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
            throw new ArrayIndexOutOfBoundsException("Índice de prenda fuera de rango: " + indice);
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

    public boolean estaVacio() {
        return totalPrendas == 0;
    }

    public Prenda[] buscarPrendasPorPatron(String regex) {
        if (!Validador.esRegexValido(regex)) {
            return new Prenda[0];
        }
        Prenda[] temp = new Prenda[totalPrendas];
        int encontrados = 0;
        for (int i = 0; i < totalPrendas; i++) {
            Prenda p = prendas[i];
            if (Validador.contienePatron(p.getNombre(), regex) || Validador.contienePatron(p.getColor(), regex)) {
                temp[encontrados++] = p;
            }
        }
        Prenda[] resultado = new Prenda[encontrados];
        System.arraycopy(temp, 0, resultado, 0, encontrados);
        return resultado;
    }

    public String consultarInventario() {
        String texto = "Armario: " + nombreArmario + " | Total de prendas: " + totalPrendas;
        if (totalPrendas == 0) {
            return texto + "\nArmario vacío.";
        }
        for (int i = 0; i < totalPrendas; i++) {
            Prenda p = prendas[i];
            String estado = p.isDisponibleLimpia() ? "Limpia" : "Sucia";
            texto += "\n- ID: " + p.getIdPrenda()
                    + " | " + p.getNombre() + " (" + p.getColor() + ")"
                    + " | " + p.getClass().getSimpleName()
                    + " | " + estado;
            if (p.getClasificacion() != null) {
                texto += " | " + p.getClasificacion();
            }
            if (p.getFoto() != null) {
                texto += " | Foto: " + p.getFoto().getUrlImagen() + " [" + p.getFoto().getFormato() + "]";
            }
        }
        return texto;
    }

    public String analizarFaltantes() {
        boolean haySuperior = false, hayInferior = false, hayCalzado = false;
        for (int i = 0; i < totalPrendas; i++) {
            Prenda p = prendas[i];
            if (p instanceof PrendaSuperior) haySuperior = true;
            else if (p instanceof PrendaInferior) hayInferior = true;
            else if (p instanceof Calzado) hayCalzado = true;
        }
        String[] faltantes = new String[6];
        int totalFaltantes = 0;
        if (!haySuperior) faltantes[totalFaltantes++] = "prenda superior";
        if (!hayInferior) faltantes[totalFaltantes++] = "prenda inferior";
        if (!hayCalzado) faltantes[totalFaltantes++] = "calzado";

        for (String ocasion : new String[]{"Oficina", "Casual", "Deporte"}) {
            boolean cubierta = false;
            for (int i = 0; i < totalPrendas; i++) {
                if (ocasion.equalsIgnoreCase(prendas[i].getOcasionUso())) {
                    cubierta = true;
                    break;
                }
            }
            if (!cubierta) {
                faltantes[totalFaltantes++] = "prendas para la ocasión " + ocasion;
            }
        }
        if (totalFaltantes == 0) {
            return "No faltan prendas esenciales en el armario.";
        }
        String[] exactos = new String[totalFaltantes];
        System.arraycopy(faltantes, 0, exactos, 0, totalFaltantes);
        return "Faltan: " + String.join(", ", exactos) + ".";
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Armario armario)) return false;
        return idArmario == armario.idArmario && Objects.equals(nombreArmario, armario.nombreArmario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idArmario, nombreArmario);
    }

    @Override
    public String toString() {
        return "Armario{" +
                "idArmario=" + idArmario +
                ", nombreArmario='" + nombreArmario + '\'' +
                ", totalPrendas=" + totalPrendas +
                '}';
    }
}