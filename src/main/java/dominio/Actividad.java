package dominio;

import util.Validador;
import java.util.Arrays;
import java.util.Objects;

public class Actividad {
    private static final int CAPACIDAD_INICIAL = 3;

    private int idActividad;
    private String nombreActividad;
    private String fechaHora;
    private String tipoOcasion;
    private Outfit[] outfits;
    private int totalOutfits; // Contador de elementos reales ocupados

    // CONSTRUCTORES
    public Actividad() {
        this(0, "Evento General", "00:00", "Casual");
    }

    public Actividad(int idActividad, String nombreActividad, String fechaHora, String tipoOcasion) {
        super();
        this.idActividad = (idActividad >= 0) ? idActividad : 0;
        this.nombreActividad = (nombreActividad != null && Validador.validarCaracteres(nombreActividad))
                ? nombreActividad.trim() : "Evento General";
        this.fechaHora = (fechaHora != null && Validador.validarFechaHora(fechaHora))
                ? fechaHora.trim() : "00:00";
        this.tipoOcasion = (tipoOcasion != null && Validador.validarOcasion(tipoOcasion))
                ? tipoOcasion.trim() : "Casual";
        this.outfits = new Outfit[CAPACIDAD_INICIAL]; // Nace con espacios libres (null)
        this.totalOutfits = 0;                        // Contador en 0
    }

    // GETTERS Y SETTERS
    public int getIdActividad() {
        return idActividad;
    }

    public void setIdActividad(int idActividad) {
        if (idActividad >= 0) {
            this.idActividad = idActividad;
        }
    }

    public String getNombreActividad() {
        return nombreActividad;
    }

    public void setNombreActividad(String nombreActividad) {
        if (nombreActividad != null && Validador.validarCaracteres(nombreActividad)) {
            this.nombreActividad = nombreActividad.trim();
        }
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        if (fechaHora != null && Validador.validarFechaHora(fechaHora)) {
            this.fechaHora = fechaHora.trim();
        }
    }

    public String getTipoOcasion() {
        return tipoOcasion;
    }

    public void setTipoOcasion(String tipoOcasion) {
        if (tipoOcasion != null && Validador.validarOcasion(tipoOcasion)) {
            this.tipoOcasion = tipoOcasion.trim();
        }
    }

    public int getTotalOutfits() {
        return totalOutfits;
    }

    // Devuelve solo los elementos reales (sin los null sobrantes)
    public Outfit[] getOutfits() {
        Outfit[] copia = new Outfit[totalOutfits];
        System.arraycopy(outfits, 0, copia, 0, totalOutfits);
        return copia;
    }

    public void setOutfits(Outfit[] nuevosOutfits) {
        if (nuevosOutfits != null) {
            int capacidad = Math.max(CAPACIDAD_INICIAL, nuevosOutfits.length);
            this.outfits = new Outfit[capacidad];
            this.totalOutfits = 0;
            for (Outfit o : nuevosOutfits) {
                if (o != null) {
                    this.outfits[totalOutfits++] = o;
                }
            }
        }
    }

    // CRUD Y RELACIONES (CONTROLADO POR CONTADOR totalOutfits)
    public boolean existeOutfit(Outfit outfit) {
        if (outfit == null) return false;
        // Solo recorre hasta totalOutfits, ignorando los null del final
        for (int i = 0; i < totalOutfits; i++) {
            if (outfits[i].equals(outfit)) {
                return true;
            }
        }
        return false;
    }

    // Crear: verifica con el contador si aún hay espacios null disponibles antes de redimensionar
    // Crear: agrega un objeto Outfit directamente
    public boolean agregarOutfit(Outfit outfit) {
        if (outfit == null || existeOutfit(outfit)) {
            return false;
        }
        if (totalOutfits == outfits.length) {
            Outfit[] ampliado = new Outfit[outfits.length + CAPACIDAD_INICIAL];
            System.arraycopy(outfits, 0, ampliado, 0, totalOutfits);
            outfits = ampliado;
        }
        outfits[totalOutfits] = outfit;
        totalOutfits++;
        return true;
    }

    // Sobrecarga: busca un outfit que YA existe en la lista del gestor por su ID (sin crear otro nuevo)
    public boolean agregarOutfit(Outfit[] listaGestor, int idOutfit) {
        if (listaGestor == null) return false;
        for (Outfit existente : listaGestor) {
            if (existente != null && existente.getIdOutfit() == idOutfit) {
                return agregarOutfit(existente);
            }
        }
        return false;
    }

    public boolean agregarOutfit(int idOutfit, String ocasionEvento, int valoracion) {
        Outfit nuevo = new Outfit(idOutfit, java.time.LocalDate.now(), ocasionEvento, valoracion);
        return agregarOutfit(nuevo);
    }

    // Consultar: valida contra totalOutfits (no contra outfits.length)
    public Outfit consultarOutfit(int indice) {
        if (indice >= 0 && indice < totalOutfits) {
            return outfits[indice];
        }
        return null;
    }

    public Outfit consultarOutfit(Outfit buscado) {
        if (buscado == null) return null;
        for (int i = 0; i < totalOutfits; i++) {
            if (outfits[i].equals(buscado)) {
                return outfits[i];
            }
        }
        return null;
    }

    // Editar
    public boolean editarOutfit(int indice, Outfit nuevoOutfit) {
        if (indice < 0 || indice >= totalOutfits || nuevoOutfit == null) {
            return false;
        }
        if (!outfits[indice].equals(nuevoOutfit) && existeOutfit(nuevoOutfit)) {
            return false;
        }
        outfits[indice] = nuevoOutfit;
        return true;
    }

    public boolean editarOutfit(Outfit actual, Outfit nuevoOutfit) {
        if (actual == null || nuevoOutfit == null) return false;
        for (int i = 0; i < totalOutfits; i++) {
            if (outfits[i].equals(actual)) {
                return editarOutfit(i, nuevoOutfit);
            }
        }
        return false;
    }

    // Eliminar: desplaza con System.arraycopy y deja en null la casilla liberada
    public Outfit eliminarOutfit(int indice) {
        if (indice < 0 || indice >= totalOutfits) {
            return null;
        }
        Outfit eliminado = outfits[indice];
        int elementosAMover = totalOutfits - indice - 1;
        if (elementosAMover > 0) {
            System.arraycopy(outfits, indice + 1, outfits, indice, elementosAMover);
        }
        outfits[totalOutfits - 1] = null; // Libera la referencia del último espacio
        totalOutfits--;
        return eliminado;
    }

    public boolean eliminarOutfit(Outfit outfit) {
        if (outfit == null) return false;
        for (int i = 0; i < totalOutfits; i++) {
            if (outfits[i].equals(outfit)) {
                eliminarOutfit(i);
                return true;
            }
        }
        return false;
    }

    // METODOS
    public void registrarActividad() {
        System.out.println("[RESULTADO]: Actividad agregada a la agenda.");
    }

    public void modificarActividad() {
        System.out.println("[RESULTADO]: Datos de la actividad editados.");
    }

    public void eliminarActividad() {
        System.out.println("[RESULTADO]: Actividad removida de la agenda.");
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Actividad actividad)) return false;
        return idActividad == actividad.idActividad
                && Objects.equals(nombreActividad, actividad.nombreActividad)
                && Objects.equals(fechaHora, actividad.fechaHora)
                && Objects.equals(tipoOcasion, actividad.tipoOcasion)
                && Objects.deepEquals(getOutfits(), actividad.getOutfits());
    }

    @Override
    public int hashCode() {
        return Objects.hash(idActividad, nombreActividad, fechaHora, tipoOcasion, Arrays.hashCode(getOutfits()));
    }

    @Override
    public String toString() {
        return "Actividad{" +
                "idActividad=" + idActividad +
                ", nombreActividad='" + nombreActividad + '\'' +
                ", fechaHora='" + fechaHora + '\'' +
                ", tipoOcasion='" + tipoOcasion + '\'' +
                ", totalOutfits=" + totalOutfits +
                '}';
    }
}