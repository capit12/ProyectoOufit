package dominio;

import util.Validador;
import java.util.Arrays;
import java.util.Objects;

public class Actividad {
    private int idActividad;
    private String nombreActividad;
    private String fechaHora;
    private String tipoOcasion;
    private Outfit[] outfits;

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
        this.outfits = new Outfit[0];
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

    public Outfit[] getOutfits() {
        return Arrays.copyOf(outfits, outfits.length);
    }

    public void setOutfits(Outfit[] outfits) {
        if (outfits != null) {
            this.outfits = Arrays.copyOf(outfits, outfits.length);
        }
    }

    // CRUD Y RELACIONES (1 A MUCHOS CON OUTFIT)
    public boolean existeOutfit(Outfit outfit) {
        if (outfit == null) return false;
        for (Outfit o : outfits) {
            if (o != null && o.equals(outfit)) {
                return true;
            }
        }
        return false;
    }

    // Crear (sobrecargado)
    public boolean agregarOutfit(Outfit outfit) {
        if (outfit == null || existeOutfit(outfit)) {
            return false;
        }
        outfits = Arrays.copyOf(outfits, outfits.length + 1);
        outfits[outfits.length - 1] = outfit;
        return true;
    }

    public boolean agregarOutfit(int idOutfit, String ocasionEvento, int valoracion) {
        Outfit nuevo = new Outfit(idOutfit, java.time.LocalDate.now(), ocasionEvento, valoracion);
        return agregarOutfit(nuevo);
    }

    // Consultar (sobrecargado)
    public Outfit consultarOutfit(int indice) {
        if (indice >= 0 && indice < outfits.length) {
            return outfits[indice];
        }
        return null;
    }

    public Outfit consultarOutfit(Outfit buscado) {
        if (buscado == null) return null;
        for (Outfit o : outfits) {
            if (o != null && o.equals(buscado)) {
                return o;
            }
        }
        return null;
    }

    // Editar (sobrecargado)
    public boolean editarOutfit(int indice, Outfit nuevoOutfit) {
        if (indice < 0 || indice >= outfits.length || nuevoOutfit == null) {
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
        for (int i = 0; i < outfits.length; i++) {
            if (outfits[i] != null && outfits[i].equals(actual)) {
                return editarOutfit(i, nuevoOutfit);
            }
        }
        return false;
    }

    // Eliminar (sobrecargado)
    public Outfit eliminarOutfit(int indice) {
        if (indice < 0 || indice >= outfits.length) {
            return null;
        }
        Outfit eliminado = outfits[indice];
        Outfit[] nuevo = new Outfit[outfits.length - 1];
        for (int i = 0, j = 0; i < outfits.length; i++) {
            if (i != indice) {
                nuevo[j++] = outfits[i];
            }
        }
        outfits = nuevo;
        return eliminado;
    }

    public boolean eliminarOutfit(Outfit outfit) {
        if (outfit == null) return false;
        for (int i = 0; i < outfits.length; i++) {
            if (outfits[i] != null && outfits[i].equals(outfit)) {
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
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Actividad)) return false;
        Actividad otra = (Actividad) obj;
        return this.idActividad == otra.idActividad
                && Objects.equals(this.nombreActividad, otra.nombreActividad)
                && Objects.equals(this.fechaHora, otra.fechaHora)
                && Objects.equals(this.tipoOcasion, otra.tipoOcasion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idActividad, nombreActividad, fechaHora, tipoOcasion);
    }

    @Override
    public String toString() {
        return "Actividad{" +
                "idActividad=" + idActividad +
                ", nombreActividad='" + nombreActividad + '\'' +
                ", fechaHora='" + fechaHora + '\'' +
                ", tipoOcasion='" + tipoOcasion + '\'' +
                ", totalOutfits=" + outfits.length +
                '}';
    }
}