package dominio;

import util.Validador;
import java.util.Objects;

/*
- Clase PerfilUsuario:
- Guarda las preferencias de vestir de una persona (estilo preferido y talla)
- y mantiene conectado su propio Armario.
 */
public class PerfilUsuario implements IGestionable<Armario> {
    private int idPerfil;
    private String estiloPreferido;
    private Talla talla;
    private Armario armario;

    /* Constructor vacío: crea un perfil Casual talla M */
    public PerfilUsuario() {
        this(0, "Casual", Talla.M);
    }

    /* Constructor con datos: valida estilo, talla y crea su armario personal */
    public PerfilUsuario(int idPerfil, String estiloPreferido, Talla talla) {
        super();
        this.idPerfil = (idPerfil >= 0) ? idPerfil : 0;
        this.estiloPreferido = (estiloPreferido != null && Validador.validarEstilo(estiloPreferido))
                ? estiloPreferido.trim()
                : "Casual";
        this.talla = (talla != null) ? talla : Talla.M;
        this.armario = new Armario(this.idPerfil, "Mi Armario");
    }

    /* Implementación de la interfaz IGestionable<Armario> */
    @Override
    public boolean agregar(Armario elemento) {
        return crearArmario(elemento);
    }

    @Override
    public Armario consultar(int indice) {
        return (indice == 0) ? armario : null;
    }

    @Override
    public boolean editar(int indice, Armario nuevoElemento) {
        return (indice == 0) && editarArmario(nuevoElemento);
    }

    @Override
    public Armario eliminar(int indice) {
        if (indice != 0) return null;
        Armario anterior = this.armario;
        eliminarArmario();
        return anterior;
    }

    @Override
    public boolean existe(Armario elemento) {
        return existeArmario(elemento);
    }

    @Override
    public Armario[] listar() {
        return (armario == null) ? new Armario[0] : new Armario[]{armario};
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

    public Talla getTalla() {
        return talla;
    }

    public void setTalla(Talla talla) {
        if (talla != null) {
            this.talla = talla;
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

    public void actualizarPerfil(String estiloPreferido, Talla talla) {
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
                && talla == that.talla;
    }

    /* Genera el código numérico único coherente con equals */
    @Override
    public int hashCode() {
        return Objects.hash(estiloPreferido != null ? estiloPreferido.toLowerCase() : null, talla);
    }

    /* Muestra un resumen en texto del perfil */
    @Override
    public String toString() {
        return "PerfilUsuario{" +
                "idPerfil=" + idPerfil +
                ", estiloPreferido='" + estiloPreferido + '\'' +
                ", talla=" + talla +
                '}';
    }
}