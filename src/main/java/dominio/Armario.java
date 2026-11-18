package dominio;

import util.Validador;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

public class Armario implements Serializable {
    private int idArmario;
    private String nombreArmario;
    private int totalPrendas;
    private Prenda[] prendas;

    // CONSTRUCTORES
    public Armario() {
        this(0, "Mi Armario");
    }

    public Armario(int idArmario, String nombreArmario) {
        super();
        this.idArmario = (idArmario >= 0) ? idArmario : 0;
        this.nombreArmario = (nombreArmario != null && Validador.validarCaracteres(nombreArmario))
                ? nombreArmario.trim() : "Mi Armario";
        this.prendas = new Prenda[0];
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

    public void setTotalPrendas(int totalPrendas) {
        if (totalPrendas >= 0) {
            this.totalPrendas = totalPrendas;
        }
    }

    public Prenda[] getPrendas() {
        return Arrays.copyOf(prendas, prendas.length);
    }

    public void setPrendas(Prenda[] prendas) {
        if (prendas != null) {
            this.prendas = Arrays.copyOf(prendas, prendas.length);
            this.totalPrendas = this.prendas.length;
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
            totalPrendas = prendas.length;
        }
    }

    public void agregarPrenda(int idPrenda, String nombre, String color, boolean disponibleLimpia,
                              String ocasionUso, String tipoClimaIdeal) {
        agregarPrenda(new Prenda(idPrenda, nombre, color, disponibleLimpia, ocasionUso, tipoClimaIdeal));
    }

    // Consultar (sobrecargado)
    public Prenda buscarPrendaPorId(int idPrenda) {
        for (Prenda p : prendas) {
            if (p.getIdPrenda() == idPrenda) {
                return p;
            }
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
            throw new ArrayIndexOutOfBoundsException("Fuera de rango: " + indice);
        }
        Prenda eliminada = prendas[indice];
        Prenda[] nuevo = new Prenda[prendas.length - 1];

        int j = 0;
        for (int i = 0; i < prendas.length; i++) {
            if (i != indice) {
                nuevo[j] = prendas[i];
                j++;
            }
        }

        prendas = nuevo;
        totalPrendas = prendas.length;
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
    public boolean estaVacio() {
        return prendas.length == 0;
    }

    public Prenda[] buscarPrendasPorPatron(String regex) {
        Prenda[] encontradas = new Prenda[0];
        for (Prenda p : prendas) {
            if (Validador.contienePatron(p.getNombre(), regex) || Validador.contienePatron(p.getColor(), regex)) {
                encontradas = Arrays.copyOf(encontradas, encontradas.length + 1);
                encontradas[encontradas.length - 1] = p;
            }
        }
        return encontradas;
    }

    public String consultarInventario() {
        StringBuilder sb = new StringBuilder();
        sb.append("Armario: ").append(nombreArmario).append(" | Total de prendas: ").append(totalPrendas);
        if (prendas.length == 0) {
            sb.append("\nArmario vacío.");
            return sb.toString();
        }
        for (Prenda p : prendas) {
            sb.append("\n- ID: ").append(p.getIdPrenda())
                    .append(" | ").append(p.getNombre()).append(" (").append(p.getColor()).append(")")
                    .append(" | ").append(p.getClass().getSimpleName())
                    .append(p.isDisponibleLimpia() ? " | Limpia" : " | Sucia");
            if (p.getClasificacion() != null) {
                sb.append(" | ").append(p.getClasificacion());
            }
            if (p.getFoto() != null) {
                sb.append(" | Foto: ").append(p.getFoto().getUrlImagen()).append(" [").append(p.getFoto().getFormato()).append("]");
            }
        }
        return sb.toString();
    }

    public String analizarFaltantes() {
        boolean haySuperior = false, hayInferior = false, hayCalzado = false;
        for (Prenda p : prendas) {
            if (p instanceof PrendaSuperior) haySuperior = true;
            else if (p instanceof PrendaInferior) hayInferior = true;
            else if (p instanceof Calzado) hayCalzado = true;
        }
        String[] faltantes = new String[0];
        if (!haySuperior) {
            faltantes = Arrays.copyOf(faltantes, faltantes.length + 1);
            faltantes[faltantes.length - 1] = "prenda superior";
        }
        if (!hayInferior) {
            faltantes = Arrays.copyOf(faltantes, faltantes.length + 1);
            faltantes[faltantes.length - 1] = "prenda inferior";
        }
        if (!hayCalzado) {
            faltantes = Arrays.copyOf(faltantes, faltantes.length + 1);
            faltantes[faltantes.length - 1] = "calzado";
        }
        for (String ocasion : new String[]{"Oficina", "Casual", "Deporte"}) {
            boolean cubierta = false;
            for (Prenda p : prendas) {
                if (ocasion.equalsIgnoreCase(p.getOcasionUso())) {
                    cubierta = true;
                    break;
                }
            }
            if (!cubierta) {
                faltantes = Arrays.copyOf(faltantes, faltantes.length + 1);
                faltantes[faltantes.length - 1] = "prendas para la ocasión " + ocasion;
            }
        }
        if (faltantes.length == 0) {
            return "No faltan prendas esenciales en el armario.";
        }
        return "Faltan: " + String.join(", ", faltantes) + ".";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Armario)) return false;
        Armario otro = (Armario) obj;
        return this.idArmario == otro.idArmario
                && Objects.equals(this.nombreArmario, otro.nombreArmario);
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
                ", prendas=" + Arrays.toString(prendas) +
                '}';
    }
}