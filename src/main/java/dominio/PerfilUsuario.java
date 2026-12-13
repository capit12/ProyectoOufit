package dominio;

import util.Validador;
import java.util.Objects;

/*
 * Clase PerfilUsuario:
 * Guarda las preferencias de vestir de una persona (estilo preferido y talla)
 * y mantiene conectado su propio Armario.
 */
public class PerfilUsuario {
    private int idPerfil;
    private String estiloPreferido;
    private String talla;
    private Armario armario;

    /* Constructor vacío: crea un perfil Casual talla M */
    public PerfilUsuario() {
        this(0, "Casual", "M");
    }

    /* Constructor con datos: valida estilo, talla y crea su armario personal */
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

    /* Getters y Setters */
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

    /* Comprueba si el armario enviado es el mismo que ya tiene el perfil */
    public boolean existeArmario(Armario candidato) {
        return candidato != null && this.armario != null && this.armario.equals(candidato);
    }

    /* Crea un armario nuevo con ID y nombre y lo asigna al perfil */
    public boolean crearArmario(int idArmario, String nombreArmario) {
        return crearArmario(new Armario(idArmario, nombreArmario));
    }

    /* Asigna un armario nuevo si no es igual al que ya tiene */
    public boolean crearArmario(Armario nuevoArmario) {
        if (nuevoArmario == null || existeArmario(nuevoArmario)) {
            return false;
        }
        this.armario = nuevoArmario;
        return true;
    }

    /* Devuelve el armario actual del perfil */
    public Armario consultarArmario() {
        return this.armario;
    }

    /* Devuelve el armario si coincide con el buscado */
    public Armario consultarArmario(Armario buscado) {
        if (buscado != null && existeArmario(buscado)) {
            return this.armario;
        }
        return null;
    }

    /* Cambia el nombre del armario actual */
    public boolean editarArmario(String nuevoNombre) {
        if (this.armario == null || nuevoNombre == null || !Validador.validarCaracteres(nuevoNombre)) {
            return false;
        }
        this.armario.setNombreArmario(nuevoNombre);
        return true;
    }

    /* Reemplaza el armario actual por otro distinto */
    public boolean editarArmario(Armario referencia) {
        if (referencia == null || existeArmario(referencia)) {
            return false;
        }
        this.armario = referencia;
        return true;
    }

    /* Reinicia el armario del perfil dejándolo vacío */
    public void eliminarArmario() {
        this.armario = new Armario(this.idPerfil, "Mi Armario");
    }

    /* Reinicia el armario solo si coincide con la referencia enviada */
    public boolean eliminarArmario(Armario referencia) {
        if (referencia != null && existeArmario(referencia)) {
            eliminarArmario();
            return true;
        }
        return false;
    }

    /* Actualiza estilo y talla y muestra confirmación */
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

    /* Dos perfiles son iguales si tienen el mismo estilo preferido y la misma talla */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PerfilUsuario that)) return false;
        return Objects.equals(estiloPreferido != null ? estiloPreferido.toLowerCase() : null,
                that.estiloPreferido != null ? that.estiloPreferido.toLowerCase() : null)
                && Objects.equals(talla != null ? talla.toUpperCase() : null,
                that.talla != null ? that.talla.toUpperCase() : null);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                estiloPreferido != null ? estiloPreferido.toLowerCase() : null,
                talla != null ? talla.toUpperCase() : null
        );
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