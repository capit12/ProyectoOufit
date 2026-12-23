package dominio;

import util.Validador;
import java.util.Objects;

/*
- Clase Actividad:
- Representa un evento o compromiso en la agenda del usuario (por ejemplo:
- una clase, una reunión de trabajo o ir al gimnasio) y guarda los outfits
- que se han asignado para ese evento.
 */
public class Actividad implements IGestionable<Outfit>{
    /* Cantidad de espacios iniciales para guardar outfits antes de ampliar la lista */
    private static final int CAPACIDAD_INICIAL = 3;
    private static int contadorId = 1;

    private int idActividad;
    private String nombreActividad;
    private String fechaHora;
    private TipoOcasion tipoOcasion;
    private Outfit[] outfits;
    private int totalOutfits; /* Cuenta cuántos outfits reales hay guardados */

    /* Constructor vacío: crea una actividad con valores por defecto */
    public Actividad() {
        this(0, "Evento General", "00:00", TipoOcasion.CASUAL);
    }

    /* Constructor con datos: valida cada dato y prepara la lista vacía de outfits */
    public Actividad(int idActividad, String nombreActividad, String fechaHora, TipoOcasion tipoOcasion) {
        super();
        if (idActividad >= 1) {
            this.idActividad = idActividad;
            if (idActividad >= contadorId) {
                contadorId = idActividad + 1;
            }
        } else {
            this.idActividad = contadorId++;
        }
        this.nombreActividad = (nombreActividad != null && Validador.validarCaracteres(nombreActividad))
                ? nombreActividad.trim() : "Evento General";
        this.fechaHora = (fechaHora != null && Validador.validarFechaHora(fechaHora))
                ? fechaHora.trim() : "00:00";
        this.tipoOcasion = (tipoOcasion != null) ? tipoOcasion : TipoOcasion.CASUAL;
        this.outfits = new Outfit[CAPACIDAD_INICIAL];
        this.totalOutfits = 0;
    }

    /* Reinicia el contador a 1 (útil para pruebas unitarias) */
    public static void reiniciarContadorId() {
        contadorId = 1;
    }

    /* Métodos para leer y modificar los datos de la actividad */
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

    public TipoOcasion getTipoOcasion() {
        return tipoOcasion;
    }

    public void setTipoOcasion(TipoOcasion tipoOcasion) {
        if (tipoOcasion != null) {
            this.tipoOcasion = tipoOcasion;
        }
    }

    public int getTotalOutfits() {
        return totalOutfits;
    }

    /* Devuelve una copia limpia solo con los outfits guardados, sin espacios vacíos */
    public Outfit[] getOutfits() {
        return listar();
    }

    /* Reemplaza toda la lista de outfits ignorando los valores nulos */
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

    @Override
    /* Revisa si un outfit ya está guardado en esta actividad para no repetirlo */
    public boolean existe(Outfit outfit) {
        if (outfit == null) return false;
        for (int i = 0; i < totalOutfits; i++) {
            if (outfits[i].equals(outfit)) {
                return true;
            }
        }
        return false;
    }

    @Override
    /* Agrega un outfit a la actividad y agranda el arreglo si ya se llenó */
    public boolean agregar(Outfit outfit) {
        if (outfit == null || existe(outfit)) {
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

    /* Busca un outfit que ya existe en la lista del gestor por su ID y lo asocia */
    public boolean agregar(Outfit[] listaGestor, int idOutfit) {
        if (listaGestor == null) return false;
        for (Outfit existente : listaGestor) {
            if (existente != null && existente.getIdOutfit() == idOutfit) {
                return agregar(existente);
            }
        }
        return false;
    }

    /* Crea un outfit nuevo con los datos recibidos y lo agrega a la actividad */
    public boolean agregar(int idOutfit, TipoOcasion ocasionEvento, int valoracion) {
        Outfit nuevo = new Outfit(idOutfit, java.time.LocalDate.now(), ocasionEvento, valoracion);
        return agregar(nuevo);
    }

    @Override
    /* Busca y devuelve un outfit según su posición en la lista */
    public Outfit consultar(int indice) {
        if (indice >= 0 && indice < totalOutfits) {
            return outfits[indice];
        }
        return null;
    }

    /* Busca y devuelve un outfit comparándolo con otro de referencia */
    public Outfit consultar(Outfit buscado) {
        if (buscado == null) return null;
        for (int i = 0; i < totalOutfits; i++) {
            if (outfits[i].equals(buscado)) {
                return outfits[i];
            }
        }
        return null;
    }

    @Override
    /* Cambia un outfit en una posición específica por uno nuevo sin duplicados */
    public boolean editar(int indice, Outfit nuevoOutfit) {
        if (indice < 0 || indice >= totalOutfits || nuevoOutfit == null) {
            return false;
        }
        if (!outfits[indice].equals(nuevoOutfit) && existe(nuevoOutfit)) {
            return false;
        }
        outfits[indice] = nuevoOutfit;
        return true;
    }

    /* Busca un outfit existente y lo reemplaza por otro nuevo */
    public boolean editar(Outfit actual, Outfit nuevoOutfit) {
        if (actual == null || nuevoOutfit == null) return false;
        for (int i = 0; i < totalOutfits; i++) {
            if (outfits[i].equals(actual)) {
                return editar(i, nuevoOutfit);
            }
        }
        return false;
    }

    @Override
    /* Quita un outfit por su posición y recorre los demás para no dejar huecos */
    public Outfit eliminar(int indice) {
        if (indice < 0 || indice >= totalOutfits) {
            return null;
        }
        Outfit eliminado = outfits[indice];
        int elementosAMover = totalOutfits - indice - 1;
        if (elementosAMover > 0) {
            System.arraycopy(outfits, indice + 1, outfits, indice, elementosAMover);
        }
        outfits[totalOutfits - 1] = null;
        totalOutfits--;
        return eliminado;
    }

    /* Busca un outfit específico y lo elimina de la actividad */
    public boolean eliminar(Outfit outfit) {
        if (outfit == null) return false;
        for (int i = 0; i < totalOutfits; i++) {
            if (outfits[i].equals(outfit)) {
                eliminar(i);
                return true;
            }
        }
        return false;
    }

    @Override
    /* Devuelve una copia limpia solo con los outfits guardados, sin espacios vacíos */
    public Outfit[] listar() {
        Outfit[] copia = new Outfit[totalOutfits];
        System.arraycopy(outfits, 0, copia, 0, totalOutfits);
        return copia;
    }

    /* Mensajes de confirmación de acciones en la agenda */
    public void registrarActividad() {
        System.out.println("[RESULTADO]: Actividad agregada a la agenda.");
    }

    public void modificarActividad() {
        System.out.println("[RESULTADO]: Datos de la actividad editados.");
    }

    public void eliminarActividad() {
        System.out.println("[RESULTADO]: Actividad removida de la agenda.");
    }

    /* Dos actividades se consideran iguales si tienen el mismo nombre, hora y ocasión */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Actividad actividad)) return false;
        return Objects.equals(nombreActividad != null ? nombreActividad.toLowerCase() : null,
                actividad.nombreActividad != null ? actividad.nombreActividad.toLowerCase() : null)
                && Objects.equals(fechaHora, actividad.fechaHora)
                && tipoOcasion == actividad.tipoOcasion;
    }

    /* Genera el código numérico único coherente con equals */
    @Override
    public int hashCode() {
        return Objects.hash(
                nombreActividad != null ? nombreActividad.toLowerCase() : null,
                fechaHora,
                tipoOcasion
        );
    }

    /* Muestra un resumen en texto de la actividad */
    @Override
    public String toString() {
        return "Actividad{" +
                "idActividad=" + idActividad +
                ", nombreActividad='" + nombreActividad + '\'' +
                ", fechaHora='" + fechaHora + '\'' +
                ", tipoOcasion=" + tipoOcasion +
                ", totalOutfits=" + totalOutfits +
                '}';
    }
}