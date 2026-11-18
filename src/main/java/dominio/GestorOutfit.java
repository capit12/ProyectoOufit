package dominio;

import util.Validador;
import java.text.Normalizer;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Objects;

public class GestorOutfit {
    private String criterioClima;
    private String criterioOcasion;
    private boolean sugerenciaValida;
    private Usuario usuario;
    private Clima[] climas;
    private Actividad[] actividades;
    private Outfit[] outfits;

    // CONSTRUCTORES
    public GestorOutfit() {
        this(null);
    }

    public GestorOutfit(Usuario usuario) {
        super();
        this.criterioClima = "Templado";
        this.criterioOcasion = "Casual";
        this.sugerenciaValida = false;
        this.usuario = usuario;
        this.climas = new Clima[0];
        this.actividades = new Actividad[0];
        this.outfits = new Outfit[0];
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
        if (usuario != null) {
            this.usuario = usuario;
        }
    }

    public Clima[] getClimas() {
        return Arrays.copyOf(climas, climas.length);
    }

    public void setClimas(Clima[] climas) {
        if (climas != null) {
            this.climas = Arrays.copyOf(climas, climas.length);
        }
    }

    public Actividad[] getActividades() {
        return Arrays.copyOf(actividades, actividades.length);
    }

    public void setActividades(Actividad[] actividades) {
        if (actividades != null) {
            this.actividades = Arrays.copyOf(actividades, actividades.length);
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

    // CRUD Y RELACIONES (1 A MUCHOS CON CLIMA, ACTIVIDAD Y OUTFIT)
    public boolean existeClima(Clima clima) {
        if (clima == null) return false;
        for (Clima c : climas) {
            if (c != null && c.equals(clima)) return true;
        }
        return false;
    }

    // Crear Clima (sobrecargado)
    public void agregarClima(Clima clima) {
        if (clima != null && !existeClima(clima)) {
            climas = Arrays.copyOf(climas, climas.length + 1);
            climas[climas.length - 1] = clima;
            if (clima.getSensacionTermica() != null) {
                criterioClima = clima.getSensacionTermica();
            }
        }
    }

    public void agregarClima(int idClima, double temperatura, double probabilidadLluvia, String tipoClima) {
        agregarClima(new Clima(idClima, temperatura, probabilidadLluvia, tipoClima));
    }

    // Consultar Clima (sobrecargado)
    public Clima consultarClima(int indice) {
        return (indice >= 0 && indice < climas.length) ? climas[indice] : null;
    }

    public Clima consultarClima(Clima buscado) {
        if (buscado == null) return null;
        for (Clima c : climas) {
            if (c != null && c.equals(buscado)) return c;
        }
        return null;
    }

    // Editar Clima (sobrecargado)
    public boolean editarClima(int indice, Clima nuevoClima) {
        if (indice < 0 || indice >= climas.length || nuevoClima == null) return false;
        if (!climas[indice].equals(nuevoClima) && existeClima(nuevoClima)) return false;
        climas[indice] = nuevoClima;
        return true;
    }

    public boolean editarClima(Clima actual, Clima nuevoClima) {
        if (actual == null || nuevoClima == null) return false;
        for (int i = 0; i < climas.length; i++) {
            if (climas[i] != null && climas[i].equals(actual)) {
                return editarClima(i, nuevoClima);
            }
        }
        return false;
    }

    // Eliminar Clima (sobrecargado)
    public Clima eliminarClima(int indice) {
        if (indice < 0 || indice >= climas.length) return null;
        Clima eliminado = climas[indice];
        Clima[] nuevo = new Clima[climas.length - 1];
        for (int i = 0, j = 0; i < climas.length; i++) {
            if (i != indice) nuevo[j++] = climas[i];
        }
        climas = nuevo;
        return eliminado;
    }

    public boolean eliminarClima(Clima clima) {
        if (clima == null) return false;
        for (int i = 0; i < climas.length; i++) {
            if (climas[i] != null && climas[i].equals(clima)) {
                eliminarClima(i);
                return true;
            }
        }
        return false;
    }

    public boolean existeActividad(Actividad actividad) {
        if (actividad == null) return false;
        for (Actividad a : actividades) {
            if (a != null && a.equals(actividad)) return true;
        }
        return false;
    }

    // Crear Actividad (sobrecargado)
    public void agregarActividad(Actividad actividad) {
        if (actividad != null && !existeActividad(actividad)) {
            actividades = Arrays.copyOf(actividades, actividades.length + 1);
            actividades[actividades.length - 1] = actividad;
        }
    }

    public void agregarActividad(int idActividad, String nombreActividad, String fechaHora, String tipoOcasion) {
        agregarActividad(new Actividad(idActividad, nombreActividad, fechaHora, tipoOcasion));
    }

    // Consultar Actividad (sobrecargado)
    public Actividad consultarActividad(int indice) {
        return (indice >= 0 && indice < actividades.length) ? actividades[indice] : null;
    }

    public Actividad consultarActividad(Actividad buscada) {
        if (buscada == null) return null;
        for (Actividad a : actividades) {
            if (a != null && a.equals(buscada)) return a;
        }
        return null;
    }

    // Editar Actividad (sobrecargado)
    public boolean editarActividad(int indice, Actividad nuevaActividad) {
        if (indice < 0 || indice >= actividades.length || nuevaActividad == null) return false;
        if (!actividades[indice].equals(nuevaActividad) && existeActividad(nuevaActividad)) return false;
        actividades[indice] = nuevaActividad;
        return true;
    }

    public boolean editarActividad(Actividad actual, Actividad nuevaActividad) {
        if (actual == null || nuevaActividad == null) return false;
        for (int i = 0; i < actividades.length; i++) {
            if (actividades[i] != null && actividades[i].equals(actual)) {
                return editarActividad(i, nuevaActividad);
            }
        }
        return false;
    }

    // Eliminar Actividad (sobrecargado)
    public Actividad eliminarActividad(int indice) {
        if (indice < 0 || indice >= actividades.length) return null;
        Actividad eliminada = actividades[indice];
        Actividad[] nuevo = new Actividad[actividades.length - 1];
        for (int i = 0, j = 0; i < actividades.length; i++) {
            if (i != indice) nuevo[j++] = actividades[i];
        }
        actividades = nuevo;
        return eliminada;
    }

    public boolean eliminarActividad(Actividad actividad) {
        if (actividad == null) return false;
        for (int i = 0; i < actividades.length; i++) {
            if (actividades[i] != null && actividades[i].equals(actividad)) {
                eliminarActividad(i);
                return true;
            }
        }
        return false;
    }

    public boolean existeOutfit(Outfit outfit) {
        if (outfit == null) return false;
        for (Outfit o : outfits) {
            if (o != null && o.equals(outfit)) return true;
        }
        return false;
    }

    // Crear Outfit (sobrecargado)
    public boolean agregarOutfit(Outfit outfit) {
        if (outfit == null || existeOutfit(outfit)) return false;
        outfits = Arrays.copyOf(outfits, outfits.length + 1);
        outfits[outfits.length - 1] = outfit;
        return true;
    }

    // Consultar Outfit (sobrecargado)
    public Outfit consultarOutfit(int indice) {
        return (indice >= 0 && indice < outfits.length) ? outfits[indice] : null;
    }

    public Outfit consultarOutfit(Outfit buscado) {
        if (buscado == null) return null;
        for (Outfit o : outfits) {
            if (o != null && o.equals(buscado)) return o;
        }
        return null;
    }

    // Editar Outfit (sobrecargado)
    public boolean editarOutfit(int indice, Outfit nuevoOutfit) {
        if (indice < 0 || indice >= outfits.length || nuevoOutfit == null) return false;
        if (!outfits[indice].equals(nuevoOutfit) && existeOutfit(nuevoOutfit)) return false;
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

    // Eliminar Outfit (sobrecargado)
    public Outfit eliminarOutfit(int indice) {
        if (indice < 0 || indice >= outfits.length) return null;
        Outfit eliminado = outfits[indice];
        Outfit[] nuevo = new Outfit[outfits.length - 1];
        for (int i = 0, j = 0; i < outfits.length; i++) {
            if (i != indice) nuevo[j++] = outfits[i];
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
    public Clima getClimaActual() {
        return climas.length == 0 ? null : climas[climas.length - 1];
    }

    public Outfit getUltimoOutfit() {
        return outfits.length == 0 ? null : outfits[outfits.length - 1];
    }

    private Prenda[] prendasDelArmario() {
        if (usuario == null || usuario.getPerfil() == null || usuario.getPerfil().getArmario() == null) {
            return new Prenda[0];
        }
        Prenda[] prendas = usuario.getPerfil().getArmario().getPrendas();
        return (prendas != null) ? prendas : new Prenda[0];
    }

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

    public Outfit generarOutfit(Actividad actividad, Clima clima) {
        if (clima != null) {
            agregarClima(clima);
        }
        return generarOutfit(actividad);
    }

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

    public void modificarSugerencia(Outfit outfitObjetivo, Prenda prendaNueva) {
        if (outfitObjetivo == null || prendaNueva == null || !prendaNueva.isDisponibleLimpia()) {
            sugerenciaValida = false;
            System.out.println("[ERROR]: No hay un outfit que modificar o la prenda no está disponible.");
            return;
        }
        outfitObjetivo.reemplazarPrenda(prendaNueva);
        sugerenciaValida = true;
        System.out.println("[RESULTADO]: Alternativa de vestimenta asignada.");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof GestorOutfit)) return false;
        GestorOutfit otro = (GestorOutfit) obj;
        return this.sugerenciaValida == otro.sugerenciaValida
                && Objects.equals(this.criterioClima, otro.criterioClima)
                && Objects.equals(this.criterioOcasion, otro.criterioOcasion)
                && Objects.equals(this.usuario, otro.usuario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(criterioClima, criterioOcasion, sugerenciaValida, usuario);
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