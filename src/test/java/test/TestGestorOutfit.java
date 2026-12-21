package test;

import dominio.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestGestorOutfit {

    private GestorOutfit gestor;
    private Usuario usuario;
    private Armario armario;
    private Actividad reunion;

    @BeforeEach
    public void setUp() {
        usuario = new Usuario(1, "Pablo", "pablo@uce.edu.ec", "1234");
        usuario.setPerfil(new PerfilUsuario(1, "Formal", Talla.M));
        armario = usuario.getPerfil().getArmario();

        armario.agregarPrenda(new PrendaSuperior(1, "Camisa", "Blanco", true, TipoOcasion.OFICINA, SensacionTermica.TEMPLADO, "Larga", NivelAbrigo.LIGERO));
        armario.agregarPrenda(new PrendaInferior(2, "Pantalon", "Negro", true, TipoOcasion.OFICINA, SensacionTermica.TEMPLADO, "Recto", "Largo"));
        armario.agregarPrenda(new Calzado(3, "Zapato", "Negro", true, TipoOcasion.OFICINA, SensacionTermica.TEMPLADO, "Cuero", false));
        armario.agregarPrenda(new Calzado(4, "Bota", "Cafe", true, TipoOcasion.OFICINA, SensacionTermica.TEMPLADO, "Goma", true));
        armario.agregarPrenda(new PrendaSuperior(5, "Buso", "Gris", true, TipoOcasion.CASUAL, SensacionTermica.FRIO, "Larga", NivelAbrigo.ALTO));

        gestor = new GestorOutfit(usuario);
        reunion = new Actividad(1, "Reunion", "09:00", TipoOcasion.OFICINA);
    }

    // Constructores y criterios
    @Test
    public void testConstructorDefecto() {
        GestorOutfit g = new GestorOutfit();
        assertEquals(SensacionTermica.TEMPLADO, g.getCriterioClima());
        assertEquals(TipoOcasion.CASUAL, g.getCriterioOcasion());
        assertEquals(TipoClima.NUBLADO, g.getTipoDeClima());
        assertNull(g.getUsuario());
        assertNull(g.getUltimoOutfit());
        assertEquals(0, g.getOutfits().length);
    }

    @Test
    public void testSetCriteriosValidos() {
        gestor.setCriterioClima(SensacionTermica.FRIO);
        gestor.setCriterioOcasion(TipoOcasion.DEPORTE);
        gestor.setTipoDeClima(TipoClima.LLUVIOSO);
        assertEquals(SensacionTermica.FRIO, gestor.getCriterioClima());
        assertEquals(TipoOcasion.DEPORTE, gestor.getCriterioOcasion());
        assertEquals(TipoClima.LLUVIOSO, gestor.getTipoDeClima());
    }

    @Test
    public void testSetCriteriosNulos() {
        gestor.setCriterioClima(null);
        gestor.setCriterioOcasion(null);
        gestor.setTipoDeClima(null);

        assertEquals(SensacionTermica.TEMPLADO, gestor.getCriterioClima());
        assertEquals(TipoOcasion.CASUAL, gestor.getCriterioOcasion());
        assertEquals(TipoClima.NUBLADO, gestor.getTipoDeClima());

        gestor.setUsuario(null);
        assertNull(gestor.getUsuario());
    }

    // Relaciones con Clima y Actividad
    @Test
    public void testAgregarClimaActualizaElCriterio() {
        Clima frio = new Clima(1, 5.0, 10.0, TipoClima.NUBLADO);
        assertTrue(gestor.agregarClima(frio));
        assertFalse(gestor.agregarClima(null));

        assertEquals(1, gestor.getClimas().length);
        assertEquals(SensacionTermica.FRIO, gestor.getCriterioClima());
        assertSame(frio, gestor.getClimas()[0]);
    }

    @Test
    public void testAgregarActividad() {
        assertTrue(gestor.agregarActividad(reunion));
        assertFalse(gestor.agregarActividad(null));
        assertEquals(1, gestor.getActividades().length);
    }

    // filtrarPrendasPorClima
    @Test
    public void testFiltrarPrendasPorClima() {
        String templado = gestor.filtrarPrendasPorClima();
        assertTrue(templado.contains("Camisa"));
        assertFalse(templado.contains("Buso"), "El buso es para clima frío");

        gestor.setCriterioClima(SensacionTermica.FRIO);
        String frio = gestor.filtrarPrendasPorClima();
        assertTrue(frio.contains("Buso"));
        assertFalse(frio.contains("Camisa"));
    }

    @Test
    public void testFiltrarPrendasPorClimaIgnoraPrendasSucias() {
        armario.buscarPrendaPorId(1).setDisponibleLimpia(false);
        assertFalse(gestor.filtrarPrendasPorClima().contains("Camisa"));
    }

    @Test
    public void testFiltrarPrendasPorClimaSinResultados() {
        gestor.setCriterioClima(SensacionTermica.CALIDO);
        assertTrue(gestor.filtrarPrendasPorClima().startsWith("No hay prendas"));
    }

    @Test
    public void testFiltrarSinUsuarioNoFalla() {
        GestorOutfit sinUsuario = new GestorOutfit();
        assertDoesNotThrow(() -> sinUsuario.filtrarPrendasPorClima());
    }

    // generarOutfit
    @Test
    public void testGenerarOutfit() {
        Outfit outfit = gestor.generarOutfit(reunion);

        assertNotNull(outfit);
        assertEquals(TipoOcasion.OFICINA, outfit.getOcasionEvento());
        assertEquals(3, outfit.getPrendas().length, "Una superior, una inferior y un calzado");
        assertEquals(1, gestor.getOutfits().length);
        assertEquals(1, reunion.getOutfits().length, "El outfit queda asociado a la actividad");
        assertSame(outfit, gestor.getUltimoOutfit());
    }

    @Test
    public void testGenerarOutfitSinLluviaUsaElPrimerCalzado() {
        gestor.agregarClima(new Clima(1, 15.0, 10.0, TipoClima.SOLEADO));
        Outfit outfit = gestor.generarOutfit(reunion);
        assertEquals("Zapato", nombreDelCalzado(outfit));
    }

    @Test
    public void testGenerarOutfitConLluviaPrefiereCalzadoImpermeable() {
        gestor.agregarClima(new Clima(1, 15.0, 90.0, TipoClima.LLUVIOSO));
        Outfit outfit = gestor.generarOutfit(reunion);
        assertEquals("Bota", nombreDelCalzado(outfit));
    }

    @Test
    public void testGenerarOutfitSinPrendasAdecuadas() {
        Actividad gimnasio = new Actividad(2, "Gimnasio", "18:00", TipoOcasion.DEPORTE);
        assertNull(gestor.generarOutfit(gimnasio));
        assertNull(gestor.getUltimoOutfit());
        assertEquals(0, gestor.getOutfits().length);
    }

    @Test
    public void testGenerarOutfitSinActividad() {
        assertNull(gestor.generarOutfit(null));
        assertNull(gestor.getUltimoOutfit());
    }

    @Test
    public void testGenerarOutfitIgnoraPrendasSucias() {
        armario.buscarPrendaPorId(1).setDisponibleLimpia(false);
        Outfit outfit = gestor.generarOutfit(reunion);
        for (Prenda p : outfit.getPrendas()) {
            assertNotEquals("Camisa", p.getNombre());
        }
    }

    // modificarSugerencia
    @Test
    public void testModificarSugerenciaReemplazaPrendaDelMismoTipo() {
        gestor.generarOutfit(reunion);
        Prenda botaNueva = armario.buscarPrendaPorId(4);

        gestor.modificarSugerencia(botaNueva);

        assertTrue(contiene(gestor.getUltimoOutfit().getPrendas(), botaNueva));
        assertEquals(3, gestor.getUltimoOutfit().getPrendas().length);
    }

    @Test
    public void testModificarSugerenciaSinOutfitPrevio() {
        assertDoesNotThrow(() -> gestor.modificarSugerencia(armario.buscarPrendaPorId(1)));
        assertNull(gestor.getUltimoOutfit());
    }

    @Test
    public void testModificarSugerenciaConPrendaSucia() {
        gestor.generarOutfit(reunion);
        Prenda sucia = armario.buscarPrendaPorId(4);
        sucia.setDisponibleLimpia(false);

        gestor.modificarSugerencia(sucia);

        assertFalse(contiene(gestor.getUltimoOutfit().getPrendas(), sucia));
    }

    private boolean contiene(Prenda[] prendas, Prenda buscada) {
        for (Prenda p : prendas) {
            if (p == buscada) return true;
        }
        return false;
    }

    private String nombreDelCalzado(Outfit outfit) {
        for (Prenda p : outfit.getPrendas()) {
            if (p instanceof Calzado) return p.getNombre();
        }
        return null;
    }
}