package dominio;

import util.Validador;
import java.util.Objects;

public class PerfilUsuario {
    private int idPerfil;
    private String estiloPreferido;
    private String talla;
    private Armario armario;

    // CONSTRUCTORES
    public PerfilUsuario() {
        this(0, "Casual", "M");
    }

    public PerfilUsuario(int idPerfil, String estiloPreferido, String talla) {
        super();
        this.idPerfil = (idPerfil >= 0) ? idPerfil : 0;
        this.estiloPreferido = (estiloPreferido != null && Validador.validarEstilo(estiloPreferido))
                ? estiloPreferido.trim()
                : "Casual";
        this.talla = (talla != null && Validador.validarTalla(talla))
                ? talla.trim().toUpperCase()
                : "M";
        this.armario = new Armario(this.idPerfil, "Mi Armario");
    }

    // GETTERS Y SETTERS
    public int getIdPerfil() {
        return idPerfil;
    }

    public void setIdPerfil(int idPerfil) {
        if (idPerfil >= 0) {
            this.idPerfil = idPerfil;
        }
    }

    public String getEstiloPreferido() {
        return estiloPreferido;
    }

    public void setEstiloPreferido(String estiloPreferido) {
        if (estiloPreferido != null && Validador.validarEstilo(estiloPreferido)) {
            this.estiloPreferido = estiloPreferido.trim();
        }
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        if (talla != null && Validador.validarTalla(talla)) {
            this.talla = talla.trim().toUpperCase();
        }
    }

    public Armario getArmario() {
        return armario;
    }

    public void setArmario(Armario armario) {
        if (armario != null) {
            this.armario = armario;
        }
    }

    // CRUD Y RELACIONES (1 A 1 CON ARMARIO)
    public boolean existeArmario(Armario candidato) {
        return candidato != null && this.armario != null && this.armario.equals(candidato);
    }

    // Crear
    public boolean crearArmario(int idArmario, String nombreArmario) {
        return crearArmario(new Armario(idArmario, nombreArmario));
    }

    public boolean crearArmario(Armario nuevoArmario) {
        if (nuevoArmario == null || existeArmario(nuevoArmario)) {
            return false;
        }
        this.armario = nuevoArmario;
        return true;
    }

    // Consultar
    public Armario consultarArmario() {
        return this.armario;
    }

    public Armario consultarArmario(Armario buscado) {
        if (buscado != null && existeArmario(buscado)) {
            return this.armario;
        }
        return null;
    }

    // Editar
    public boolean editarArmario(String nuevoNombre) {
        if (this.armario == null || nuevoNombre == null || !Validador.validarCaracteres(nuevoNombre)) {
            return false;
        }
        this.armario.setNombreArmario(nuevoNombre);
        return true;
    }

    public boolean editarArmario(Armario referencia) {
        if (referencia == null || existeArmario(referencia)) {
            return false;
        }
        this.armario = referencia;
        return true;
    }

    // Eliminar
    public void eliminarArmario() {
        this.armario = new Armario(this.idPerfil, "Mi Armario");
    }

    public boolean eliminarArmario(Armario referencia) {
        if (referencia != null && existeArmario(referencia)) {
            eliminarArmario();
            return true;
        }
        return false;
    }

    // METODOS
    public void actualizarPerfil() {
        System.out.println("[RESULTADO]: Preferencias del perfil actualizadas.");
    }

    public void actualizarPerfil(String estiloPreferido, String talla) {
        setEstiloPreferido(estiloPreferido);
        setTalla(talla);
        actualizarPerfil();
    }

    public void actualizarPerfil(PerfilUsuario referencia) {
        if (referencia != null) {
            setEstiloPreferido(referencia.getEstiloPreferido());
            setTalla(referencia.getTalla());
            actualizarPerfil();
        }
    }

    public void guardarPreferencias() {
        System.out.println("[RESULTADO]: Configuración de perfil guardada.");
    }

    public void guardarPreferencias(PerfilUsuario referencia) {
        if (referencia != null) {
            actualizarPerfil(referencia);
            guardarPreferencias();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PerfilUsuario that)) return false;
        return idPerfil == that.idPerfil && Objects.equals(estiloPreferido, that.estiloPreferido) && Objects.equals(talla, that.talla) && Objects.equals(armario, that.armario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPerfil, estiloPreferido, talla, armario);
    }

    @Override
    public String toString() {
        return "PerfilUsuario{" +
                "idPerfil=" + idPerfil +
                ", estiloPreferido='" + estiloPreferido + '\'' +
                ", talla='" + talla + '\'' +
                '}';
    }
}