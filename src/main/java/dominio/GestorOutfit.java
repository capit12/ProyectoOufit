package dominio;

import util.Validador;
import java.text.Normalizer;
import java.time.LocalDate;
import java.util.Arrays;

/**
 * Coordina la generación de outfits: cruza el clima registrado, la ocasión de la actividad
 * y las prendas limpias del armario del usuario.
 */
public class GestorOutfit {
    private String criterioClima;
    private String criterioOcasion;
    private boolean sugerenciaValida;
    private Usuario usuario;
    private Clima[] climas = new Clima[0];
    private Actividad[] actividades = new Actividad[0];
    private Outfit[] outfits = new Outfit[0];

    public GestorOutfit() {
        this(null);
    }

    public GestorOutfit(Usuario usuario) {
        this.criterioClima = "Templado";
        this.criterioOcasion = "Casual";
        this.sugerenciaValida = false;
        this.usuario = usuario;
    }

    // GETTERS Y SETTERS
    public String getCriterioClima() {
        return criterioClima;
    }

    public void setCriterioClima(String criterioClima) {
        if (criterioClima != null && Validador.validarClimaIdeal(criterioClima)) {
            this.criterioClima = criterioClima.trim();
        }
    }

    public String getCriterioOcasion() {
        return criterioOcasion;
    }

    public void setCriterioOcasion(String criterioOcasion) {
        if (criterioOcasion != null && Validador.validarOcasion(criterioOcasion)) {
            this.criterioOcasion = criterioOcasion.trim();
        }
    }

    public boolean isSugerenciaValida() {
        return sugerenciaValida;
    }

    public void setSugerenciaValida(boolean sugerenciaValida) {
        this.sugerenciaValida = sugerenciaValida;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Clima[] getClimas() {
        return climas;
    }

    public void setClimas(Clima[] climas) {
        if (climas != null) {
            this.climas = Arrays.copyOf(climas, climas.length);
        }
    }

    public Actividad[] getActividades() {
        return actividades;
    }

    public void setActividades(Actividad[] actividades) {
        if (actividades != null) {
            this.actividades = Arrays.copyOf(actividades, actividades.length);
        }
    }

    public Outfit[] getOutfits() {
        return outfits;
    }

    public void setOutfits(Outfit[] outfits) {
        if (outfits != null) {
            this.outfits = Arrays.copyOf(outfits, outfits.length);
        }
    }

    /** Agrega un clima y adopta su sensación térmica como criterio de filtrado. */
    public void agregarClima(Clima clima) {
        if (clima != null) {
            climas = Arrays.copyOf(climas, climas.length + 1);
            climas[climas.length - 1] = clima;
            if (clima.getSensacionTermica() != null) {
                criterioClima = clima.getSensacionTermica();
            }
        }
    }

    public void agregarActividad(Actividad actividad) {
        if (actividad != null) {
            actividades = Arrays.copyOf(actividades, actividades.length + 1);
            actividades[actividades.length - 1] = actividad;
        }
    }

    /** Último clima registrado o null. */
    public Clima getClimaActual() {
        return climas.length == 0 ? null : climas[climas.length - 1];
    }

    /** Último outfit generado o null. */
    public Outfit getUltimoOutfit() {
        return outfits.length == 0 ? null : outfits[outfits.length - 1];
    }

    // MÉTODOS
    private Prenda[] prendasDelArmario() {
        if (usuario == null || usuario.getPerfil() == null || usuario.getPerfil().getArmario() == null) {
            return new Prenda[0];
        }
        Prenda[] prendas = usuario.getPerfil().getArmario().getPrendas();
        return (prendas != null) ? prendas : new Prenda[0];
    }

    /** Minúsculas y sin tildes, para comparar "Frío" con "frio". */
    private static String normalizar(String texto) {
        if (texto == null) return "";
        return Normalizer.normalize(texto, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase();
    }

    private static Prenda primeraDeTipo(Prenda[] lista, Class<? extends Prenda> tipo) {
        for (Prenda p : lista) {
            if (p != null && tipo.isInstance(p)) return p;
        }
        return null;
    }

    /** Prendas limpias cuyo clima ideal coincide con el criterio de clima. */
    public Prenda[] prendasPorClima() {
        Prenda[] resultado = new Prenda[0];
        for (Prenda p : prendasDelArmario()) {
            if (p != null && p.isDisponibleLimpia() && normalizar(p.getTipoClimaIdeal()).equals(normalizar(criterioClima))) {
                resultado = Arrays.copyOf(resultado, resultado.length + 1);
                resultado[resultado.length - 1] = p;
            }
        }
        return resultado;
    }

    public String filtrarPrendasPorClima() {
        Prenda[] filtradas = prendasPorClima();
        if (filtradas.length == 0) {
            return "No hay prendas limpias para clima " + criterioClima + ".";
        }
        StringBuilder sb = new StringBuilder("Prendas para clima " + criterioClima + ":");
        for (Prenda p : filtradas) {
            sb.append("\nID: ").append(p.getIdPrenda()).append(" | ").append(p.getNombre())
                    .append(" (").append(p.getColor()).append(") | ").append(p.getClass().getSimpleName());
        }
        return sb.toString();
    }

    /**
     * Arma un outfit para la actividad: una prenda superior, una inferior y un calzado (si existen)
     * que estén limpios y coincidan con el clima y la ocasión. Si llueve prefiere calzado impermeable.
     * Devuelve null si no hay ninguna prenda adecuada.
     */
    public Outfit generarOutfit(Actividad actividad) {
        if (actividad == null) {
            sugerenciaValida = false;
            System.out.println("[ERROR]: Se necesita una actividad para generar el outfit.");
            return null;
        }
        if (actividad.getTipoOcasion() != null) {
            criterioOcasion = actividad.getTipoOcasion();
        }
        Clima clima = getClimaActual();
        if (clima != null && clima.getSensacionTermica() != null) {
            criterioClima = clima.getSensacionTermica();
        }
        boolean lluvia = clima != null && clima.verificarLluvia();

        Prenda[] candidatas = new Prenda[0];
        for (Prenda p : prendasPorClima()) {
            if (normalizar(p.getOcasionUso()).equals(normalizar(criterioOcasion))) {
                candidatas = Arrays.copyOf(candidatas, candidatas.length + 1);
                candidatas[candidatas.length - 1] = p;
            }
        }

        Outfit outfit = new Outfit(outfits.length + 1, LocalDate.now(), criterioOcasion, 5);
        outfit.agregarPrenda(primeraDeTipo(candidatas, PrendaSuperior.class));
        outfit.agregarPrenda(primeraDeTipo(candidatas, PrendaInferior.class));

        Prenda calzado = null;
        if (lluvia) {
            for (Prenda p : candidatas) {
                if (p instanceof Calzado c && c.esAptoParaLluvia()) {
                    calzado = p;
                    break;
                }
            }
        }
        if (calzado == null) {
            calzado = primeraDeTipo(candidatas, Calzado.class);
        }
        outfit.agregarPrenda(calzado);

        if (outfit.getPrendas().length == 0 && candidatas.length > 0) {
            outfit.agregarPrenda(candidatas[0]);
        }
        if (outfit.getPrendas().length == 0) {
            sugerenciaValida = false;
            System.out.println("[RESULTADO]: No hay prendas limpias que coincidan con el clima y la ocasión.");
            return null;
        }

        outfits = Arrays.copyOf(outfits, outfits.length + 1);
        outfits[outfits.length - 1] = outfit;
        actividad.agregarOutfit(outfit);
        sugerenciaValida = true;
        System.out.println("[RESULTADO]: Combinación de outfit generada para la actividad.");
        return outfit;
    }

    /** Reemplaza (o agrega) en el último outfit una prenda del mismo tipo por la nueva. */
    public void modificarSugerencia(Prenda prendaNueva) {
        Outfit ultimo = getUltimoOutfit();
        if (ultimo == null || prendaNueva == null || !prendaNueva.isDisponibleLimpia()) {
            sugerenciaValida = false;
            System.out.println("[ERROR]: No hay un outfit que modificar o la prenda no está disponible.");
            return;
        }
        ultimo.reemplazarPrenda(prendaNueva);
        sugerenciaValida = true;
        System.out.println("[RESULTADO]: Alternativa de vestimenta asignada.");
    }

    @Override
    public String toString() {
        return "GestorOutfit{" +
                "criterioClima='" + criterioClima + '\'' +
                ", criterioOcasion='" + criterioOcasion + '\'' +
                ", sugerenciaValida=" + sugerenciaValida +
                ", outfits=" + outfits.length +
                '}';
    }
}