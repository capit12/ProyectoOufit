package test;

import dominio.Outfit;
import dominio.Actividad;
import dominio.TipoOcasion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestActividad {

    private Actividad actividad;

    @BeforeEach
    public void setUp() {
        actividad = new Actividad(5, "Clases", "07:00", TipoOcasion.OFICINA);
    }

    @Test
    public void testConstructorDefecto() {
        Actividad aDefecto = new Actividad();

        assertEquals(0, aDefecto.getIdActividad());
        assertEquals("Evento General", aDefecto.getNombreActividad());
        assertEquals("00:00", aDefecto.getFechaHora());
        assertEquals(TipoOcasion.CASUAL, aDefecto.getTipoOcasion());
    }

    @Test
    public void testConstructorParametrizado() {
        assertEquals(5, actividad.getIdActividad());
        assertEquals("Clases", actividad.getNombreActividad());
        assertEquals("07:00", actividad.getFechaHora());
        assertEquals(TipoOcasion.OFICINA, actividad.getTipoOcasion());
    }

    @Test
    public void testSetIdActividad() {
        actividad.setIdActividad(12);
        assertEquals(12, actividad.getIdActividad());
    }

    @Test
    public void testSetNombreActividadValido() {
        actividad.setNombreActividad("Reunion Universidad");
        assertEquals("Reunion Universidad", actividad.getNombreActividad());
    }

    @Test
    public void testSetFechaHoraValida() {
        actividad.setFechaHora("25/11/2026 14:30");
        assertEquals("25/11/2026 14:30", actividad.getFechaHora());
    }

    @Test
    public void testSetTipoOcasionValida() {
        actividad.setTipoOcasion(TipoOcasion.DEPORTE);
        assertEquals(TipoOcasion.DEPORTE, actividad.getTipoOcasion());
    }

    @Test
    public void testSetNombreActividadInvalido() {
        String nombreAntes = actividad.getNombreActividad();
        actividad.setNombreActividad("Clase 101");
        assertEquals(nombreAntes, actividad.getNombreActividad(), "El nombre no debió cambiar porque tiene números");
    }

    @Test
    public void testSetFechaHoraInvalida() {
        String fechaAntes = actividad.getFechaHora();
        actividad.setFechaHora("25:99");
        assertEquals(fechaAntes, actividad.getFechaHora(), "La fecha/hora no debió cambiar si el formato es irreal");
    }

    @Test
    public void testSetTipoOcasionInvalida() {
        TipoOcasion ocasionAntes = actividad.getTipoOcasion();
        actividad.setTipoOcasion(null);
        assertEquals(ocasionAntes, actividad.getTipoOcasion(), "La ocasión no debió cambiar si es nula");
    }

    @Test
    public void testMetodosConsolaNoFallan() {
        assertDoesNotThrow(() -> actividad.registrarActividad(), "registrarActividad no debe fallar");
        assertDoesNotThrow(() -> actividad.modificarActividad(), "modificarActividad no debe fallar");
        assertDoesNotThrow(() -> actividad.eliminarActividad(), "eliminarActividad no debe fallar");
    }

    @Test
    public void testAgregarOutfit() {
        assertEquals(0, actividad.getOutfits().length);
        actividad.agregarOutfit(new Outfit());
        actividad.agregarOutfit(null);
        assertEquals(1, actividad.getOutfits().length);
    }
}