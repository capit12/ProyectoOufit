package dominio;

import util.Validador;
import java.io.Serializable;
import java.util.Objects;

/*
- Clase Armario:
- Representa el clóset virtual del usuario donde se guardan, buscan,
- editan y organizan todas sus prendas de vestir.
 */
public class Armario implements Serializable, IGestionable<Prenda> {
    /* Espacios iniciales con los que empieza el armario */
    private static final int CAPACIDAD_INICIAL = 3;

    private int idArmario;
    private String nombreArmario;
    private int totalPrendas; /* Cuenta cuántas prendas reales hay guardadas */
    private Prenda[] prendas;

    /* Constructor vacío: crea un armario con nombre "Mi Armario" */
    public Armario() {
        this(0, "Mi Armario");
    }

    /* Constructor con datos: inicializa el nombre y deja listo el espacio para prendas */
    public Armario(int idArmario, String nombreArmario) {
        this.idArmario = (idArmario >= 0) ? idArmario : 0;
        this.nombreArmario = (nombreArmario != null && Validador.validarCaracteres(nombreArmario))
                ? nombreArmario.trim() : "Mi Armario";
        this.prendas = new Prenda[CAPACIDAD_INICIAL];
        this.totalPrendas = 0;
    }

    /* Implementación de la interfaz IGestionable<Prenda> */
    @Override
    public boolean agregar(Prenda elemento) {
        return agregarPrenda(elemento);
    }

    @Override
    public Prenda consultar(int indice) {
        return consultarPrenda(indice);
    }

    @Override
    public boolean editar(int indice, Prenda nuevoElemento) {
        return editarPrenda(indice, nuevoElemento);
    }

    @Override
    public Prenda eliminar(int indice) {
        return eliminarPrenda(indice);
    }

    @Override
    public boolean existe(Prenda elemento) {
        return existePrenda(elemento);
    }

    @Override
    public Prenda[] listar() {
        return getPrendas();
    }

    /* Getters y Setters de los datos del armario */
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

    /* Devuelve solo las prendas realmente guardadas, sin espacios vacíos */
    public Prenda[] getPrendas() {
        Prenda[] copia = new Prenda[totalPrendas];
        System.arraycopy(prendas, 0, copia, 0, totalPrendas);
        return copia;
    }

    /* Carga un arreglo completo de prendas en el armario */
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

    /* Verifica si una prenda ya está registrada dentro del armario */
    public boolean existePrenda(Prenda prenda) {
        if (prenda == null) return false;
        for (int i = 0; i < totalPrendas; i++) {
            if (prendas[i].equals(prenda)) {
                return true;
            }
        }
        return false;
    }

    /* Guarda una prenda nueva en el armario y amplía la capacidad si hace falta */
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

    /* Busca una prenda existente por su ID en otra lista y la agrega al armario */
    public boolean agregarPrenda(Prenda[] prendasExistentes, int idPrenda) {
        if (prendasExistentes == null) return false;
        for (Prenda existente : prendasExistentes) {
            if (existente != null && existente.getIdPrenda() == idPrenda) {
                return agregarPrenda(existente);
            }
        }
        return false;
    }

    /* Obtiene una prenda por su posición */
    public Prenda consultarPrenda(int indice) {
        if (indice >= 0 && indice < totalPrendas) {
            return prendas[indice];
        }
        return null;
    }

    /* Busca una prenda que coincida con la prenda enviada */
    public Prenda consultarPrenda(Prenda buscada) {
        if (buscada == null) return null;
        for (int i = 0; i < totalPrendas; i++) {
            if (prendas[i].equals(buscada)) {
                return prendas[i];
            }
        }
        return null;
    }

    /* Busca una prenda dentro del armario usando su número de ID */
    public Prenda buscarPrendaPorId(int idPrenda) {
        for (int i = 0; i < totalPrendas; i++) {
            if (prendas[i].getIdPrenda() == idPrenda) {
                return prendas[i];
            }
        }
        return null;
    }

    /* Reemplaza una prenda en una posición dada por otra nueva */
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

    /* Busca una prenda actual y la actualiza con los datos de una nueva */
    public boolean editarPrenda(Prenda actual, Prenda nuevaPrenda) {
        if (actual == null || nuevaPrenda == null) return false;
        for (int i = 0; i < totalPrendas; i++) {
            if (prendas[i].equals(actual)) {
                return editarPrenda(i, nuevaPrenda);
            }
        }
        return false;
    }

    /* Saca una prenda por su posición y acomoda las restantes para no dejar espacios vacíos */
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

    /* Busca una prenda por objeto y la elimina del armario */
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

    /* Indica si el armario no tiene ninguna prenda guardada */
    public boolean estaVacio() {
        return totalPrendas == 0;
    }

    /* Filtra prendas cuyo nombre o color coincida con un texto o patrón de búsqueda */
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

    /* Genera un listado en texto con todas las prendas del armario y su estado */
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

    /* Revisa qué tipos básicos de ropa u ocasiones faltan en el armario */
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

        for (TipoOcasion ocasion : TipoOcasion.values()) {
            boolean cubierta = false;
            for (int i = 0; i < totalPrendas; i++) {
                if (prendas[i].getOcasionUso() == ocasion) {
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

    /* Dos armarios son iguales si tienen el mismo nombre (sin importar mayúsculas) */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Armario armario)) return false;
        return Objects.equals(nombreArmario != null ? nombreArmario.toLowerCase() : null,
                armario.nombreArmario != null ? armario.nombreArmario.toLowerCase() : null);
    }

    /* Código numérico basado en el nombre del armario */
    @Override
    public int hashCode() {
        return Objects.hash(nombreArmario != null ? nombreArmario.toLowerCase() : null);
    }

    /* Resumen corto del armario */
    @Override
    public String toString() {
        return "Armario{" +
                "idArmario=" + idArmario +
                ", nombreArmario='" + nombreArmario + '\'' +
                ", totalPrendas=" + totalPrendas +
                '}';
    }
}