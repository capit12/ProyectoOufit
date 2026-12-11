package dominio;

import java.text.Normalizer;
import java.time.LocalDate;
import java.util.Objects;

public class GestorOutfit {
    private static final int CAPACIDAD_INICIAL = 3;

    private String criterioClima;
    private String criterioOcasion;
    private String tipoDeClima;
    private Usuario usuario;

    private Clima[] climas;
    private int totalClimas;

    private Actividad[] actividades;
    private int totalActividades;

    private Outfit[] outfits;
    private int totalOutfits;

    // CONSTRUCTORES
    public GestorOutfit() {
        this(null);
    }

    public GestorOutfit(Usuario usuario) {
        this.usuario = usuario;
        this.criterioClima = "Templado";
        this.criterioOcasion = "Casual";
        this.tipoDeClima = "Nublado";
        this.climas = new Clima[CAPACIDAD_INICIAL];
        this.totalClimas = 0;
        this.actividades = new Actividad[CAPACIDAD_INICIAL];
        this.totalActividades = 0;
        this.outfits = new Outfit[CAPACIDAD_INICIAL];
        this.totalOutfits = 0;
    }

    // GETTERS Y SETTERS
    public String getCriterioClima() {
        return criterioClima;
    }

    public void setCriterioClima(String criterioClima) {
        if (criterioClima != null && !criterioClima.trim().isEmpty()) {
            this.criterioClima = criterioClima.trim();
        }
    }

    public String getCriterioOcasion() {
        return criterioOcasion;
    }

    public void setCriterioOcasion(String criterioOcasion) {
        if (criterioOcasion != null && !criterioOcasion.trim().isEmpty()) {
            this.criterioOcasion = criterioOcasion.trim();
        }
    }

    public String getTipoDeClima() {
        return tipoDeClima;
    }

    public void setTipoDeClima(String tipoDeClima) {
        if (tipoDeClima != null && !tipoDeClima.trim().isEmpty()) {
            this.tipoDeClima = tipoDeClima.trim();
        }
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public int getTotalClimas() {
        return totalClimas;
    }

    public Clima[] getClimas() {
        Clima[] copia = new Clima[totalClimas];
        System.arraycopy(climas, 0, copia, 0, totalClimas);
        return copia;
    }

    public int getTotalActividades() {
        return totalActividades;
    }

    public Actividad[] getActividades() {
        Actividad[] copia = new Actividad[totalActividades];
        System.arraycopy(actividades, 0, copia, 0, totalActividades);
        return copia;
    }

    public int getTotalOutfits() {
        return totalOutfits;
    }

    public Outfit[] getOutfits() {
        Outfit[] copia = new Outfit[totalOutfits];
        System.arraycopy(outfits, 0, copia, 0, totalOutfits);
        return copia;
    }

    public Outfit getUltimoOutfit() {
        return (totalOutfits == 0) ? null : outfits[totalOutfits - 1];
    }

    // CRUD DE CLIMAS (CONTROLADO POR CONTADOR totalClimas)
    public boolean existeClima(Clima clima) {
        if (clima == null) return false;
        for (int i = 0; i < totalClimas; i++) {
            if (climas[i].equals(clima)) return true;
        }
        return false;
    }

    public boolean agregarClima(Clima clima) {
        if (clima == null) return false;
        this.criterioClima = clima.getSensacionTermica();
        this.tipoDeClima = clima.getTipoClima();
        if (existeClima(clima)) return false;
        if (totalClimas == climas.length) {
            Clima[] ampliado = new Clima[climas.length + CAPACIDAD_INICIAL];
            System.arraycopy(climas, 0, ampliado, 0, totalClimas);
            climas = ampliado;
        }
        climas[totalClimas++] = clima;
        return true;
    }

    // Sobrecarga: busca un Clima que YA existe en la lista del gestor por su ID (sin crear uno nuevo)
    public Clima agregarClima(int idClima) {
        for (int i = 0; i < totalClimas; i++) {
            if (climas[i].getIdClima() == idClima) {
                this.criterioClima = climas[i].getSensacionTermica();
                this.tipoDeClima = climas[i].getTipoClima();
                return climas[i];
            }
        }
        return null;
    }

    // CRUD DE ACTIVIDADES (CONTROLADO POR CONTADOR totalActividades)
    public boolean existeActividad(Actividad actividad) {
        if (actividad == null) return false;
        for (int i = 0; i < totalActividades; i++) {
            if (actividades[i].equals(actividad)) return true;
        }
        return false;
    }

    public boolean agregarActividad(Actividad actividad) {
        if (actividad == null || existeActividad(actividad)) return false;
        if (totalActividades == actividades.length) {
            Actividad[] ampliado = new Actividad[actividades.length + CAPACIDAD_INICIAL];
            System.arraycopy(actividades, 0, ampliado, 0, totalActividades);
            actividades = ampliado;
        }
        actividades[totalActividades++] = actividad;
        return true;
    }

    // Sobrecarga: busca una Actividad que YA existe en la lista del gestor por su ID (sin crear otra)
    public Actividad agregarActividad(int idActividad) {
        for (int i = 0; i < totalActividades; i++) {
            if (actividades[i].getIdActividad() == idActividad) {
                this.criterioOcasion = actividades[i].getTipoOcasion();
                return actividades[i];
            }
        }
        return null;
    }

    // CRUD DE OUTFITS (CONTROLADO POR CONTADOR totalOutfits)
    public boolean existeOutfit(Outfit outfit) {
        if (outfit == null) return false;
        for (int i = 0; i < totalOutfits; i++) {
            if (outfits[i].equals(outfit)) return true;
        }
        return false;
    }

    public boolean agregarOutfit(Outfit outfit) {
        if (outfit == null || existeOutfit(outfit)) return false;
        if (totalOutfits == outfits.length) {
            Outfit[] ampliado = new Outfit[outfits.length + CAPACIDAD_INICIAL];
            System.arraycopy(outfits, 0, ampliado, 0, totalOutfits);
            outfits = ampliado;
        }
        outfits[totalOutfits++] = outfit;
        return true;
    }

    // Sobrecarga: busca un Outfit que YA existe en la lista del gestor por su ID (sin crear uno nuevo)
    public Outfit agregarOutfit(int idOutfit) {
        for (int i = 0; i < totalOutfits; i++) {
            if (outfits[i].getIdOutfit() == idOutfit) {
                return outfits[i];
            }
        }
        return null;
    }

    // LÓGICA DE RECOMENDACIÓN
    private Prenda[] prendasDelArmario() {
        if (usuario == null || usuario.getPerfil() == null || usuario.getPerfil().getArmario() == null) {
            return new Prenda[0];
        }
        return usuario.getPerfil().getArmario().getPrendas();
    }

    private static String normalizar(String texto) {
        if (texto == null) return "";
        return Normalizer.normalize(texto, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase();
    }

    private static Prenda primeraDeTipo(Prenda[] lista, Class<? extends Prenda> tipo) {
        for (Prenda p : lista) {
            if (p != null && tipo.isInstance(p)) {
                return p;
            }
        }
        return null;
    }

    public Prenda[] prendasPorClima() {
        Prenda[] todas = prendasDelArmario();
        Prenda[] temp = new Prenda[todas.length];
        int encontrados = 0;
        String climaBuscado = normalizar(criterioClima);
        for (Prenda p : todas) {
            if (p != null && p.isDisponibleLimpia() && normalizar(p.getTipoClimaIdeal()).equals(climaBuscado)) {
                temp[encontrados++] = p;
            }
        }
        Prenda[] resultado = new Prenda[encontrados];
        System.arraycopy(temp, 0, resultado, 0, encontrados);
        return resultado;
    }

    public String filtrarPrendasPorClima() {
        Prenda[] filtradas = prendasPorClima();
        if (filtradas.length == 0) {
            return "No hay prendas limpias disponibles para clima " + criterioClima + ".";
        }
        String texto = "Prendas aptas para clima " + criterioClima + " (" + tipoDeClima + "):";
        for (Prenda p : filtradas) {
            texto += "\n- ID " + p.getIdPrenda() + ": " + p.getNombre() + " (" + p.getColor() + ")";
        }
        return texto;
    }

    public Outfit generarOutfit(Actividad actividad) {
        if (actividad == null) return null;
        this.criterioOcasion = actividad.getTipoOcasion();
        Clima ultimoClima = (totalClimas > 0) ? climas[totalClimas - 1] : (usuario != null ? usuario.getClima() : null);
        boolean llueve = false;
        if (ultimoClima != null) {
            this.criterioClima = ultimoClima.getSensacionTermica();
            this.tipoDeClima = ultimoClima.getTipoClima();
            llueve = ultimoClima.verificarLluvia();
        }

        Prenda[] porClima = prendasPorClima();
        Prenda[] candidatas = new Prenda[porClima.length];
        int totalCandidatas = 0;
        String ocasionBuscada = normalizar(criterioOcasion);
        for (Prenda p : porClima) {
            if (normalizar(p.getOcasionUso()).equals(ocasionBuscada)) {
                candidatas[totalCandidatas++] = p;
            }
        }

        if (totalCandidatas == 0) {
            return null;
        }

        Prenda[] exactas = new Prenda[totalCandidatas];
        System.arraycopy(candidatas, 0, exactas, 0, totalCandidatas);

        Outfit outfit = new Outfit(totalOutfits + 1, LocalDate.now(), actividad.getTipoOcasion(), 4);
        Prenda superior = primeraDeTipo(exactas, PrendaSuperior.class);
        Prenda inferior = primeraDeTipo(exactas, PrendaInferior.class);
        if (superior != null) outfit.agregarPrenda(superior);
        if (inferior != null) outfit.agregarPrenda(inferior);

        Prenda calzadoElegido = null;
        if (llueve) {
            for (Prenda p : exactas) {
                if (p instanceof Calzado c && c.esAptoParaLluvia()) {
                    calzadoElegido = c;
                    break;
                }
            }
        }
        if (calzadoElegido == null) {
            calzadoElegido = primeraDeTipo(exactas, Calzado.class);
        }
        if (calzadoElegido != null) {
            outfit.agregarPrenda(calzadoElegido);
        }

        if (outfit.getTotalPrendas() == 0) {
            return null;
        }

        agregarOutfit(outfit);
        actividad.agregarOutfit(outfit);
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
        modificarSugerencia(ultimo, prendaNueva);
    }

    public void modificarSugerencia(Outfit outfit, Prenda prendaNueva) {
        if (outfit == null || prendaNueva == null || !prendaNueva.isDisponibleLimpia()) {
            return;
        }
        outfit.reemplazarPrenda(prendaNueva);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof GestorOutfit that)) return false;
        return Objects.equals(criterioClima, that.criterioClima)
                && Objects.equals(criterioOcasion, that.criterioOcasion)
                && Objects.equals(tipoDeClima, that.tipoDeClima)
                && Objects.equals(usuario, that.usuario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(criterioClima, criterioOcasion, tipoDeClima, usuario);
    }

    @Override
    public String toString() {
        return "GestorOutfit{" +
                "criterioClima='" + criterioClima + '\'' +
                ", tipoDeClima='" + tipoDeClima + '\'' +
                ", criterioOcasion='" + criterioOcasion + '\'' +
                ", totalOutfits=" + totalOutfits +
                '}';
    }
}