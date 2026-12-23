package dominio;

import util.Validador;
import java.util.Objects;

/*
- Clase PerfilUsuario:
- Guarda las preferencias de vestir de una persona (estilo preferido y talla)
- y mantiene conectado su propio Armario.
 */
public class PerfilUsuario implements IGestionable<Armario> {
    private static int contadorId = 1;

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
        if (idPerfil >= 1) {
            this.idPerfil = idPerfil;
            if (idPerfil >= contadorId) {
                contadorId = idPerfil + 1;
            }
        } else {
            this.idPerfil = contadorId++;
        }
        this.estiloPreferido = (estiloPreferido != null && Validador.validarEstilo(estiloPreferido))
                ? estiloPreferido.trim()
                : "Casual";
        this.talla = (talla != null) ? talla : Talla.M;
        this.armario = new Armario(this.idPerfil, "Mi Armario");
    }

    /* Reinicia el contador a 1 (útil para pruebas unitarias) */
    public static void reiniciarContadorId() {
        contadorId = 1;
    }

    /* Asigna un armario nuevo si no es igual al que ya tiene */
    @Override
    public boolean agregar(Armario nuevoArmario) {
        if (nuevoArmario == null || existe(nuevoArmario)) {
            return false;
        }
        this.armario = nuevoArmario;
        return true;
    }

    /* Sobrecarga: crea un armario nuevo con ID y nombre y lo asigna */
    public boolean agregar(int idArmario, String nombreArmario) {
        return agregar(new Armario(idArmario, nombreArmario));
    }

    /* Devuelve el armario actual si el índice es 0 */
    @Override
    public Armario consultar(int indice) {
        return (indice == 0) ? armario : null;
    }

    /* Sobrecarga: devuelve el armario si coincide con el buscado */
    public Armario consultar(Armario buscado) {
        if (buscado != null && existe(buscado)) {
            return this.armario;
        }
        return null;
    }

    /* Reemplaza el armario actual por otro distinto */
    @Override
    public boolean editar(int indice, Armario nuevoElemento) {
        if (indice != 0 || nuevoElemento == null || existe(nuevoElemento)) {
            return false;
        }
        this.armario = nuevoElemento;
        return true;
    }

    /* Sobrecarga: cambia el nombre del armario actual */
    public boolean editar(String nuevoNombre) {
        if (this.armario == null || nuevoNombre == null || !Validador.validarCaracteres(nuevoNombre)) {
            return false;
        }
        this.armario.setNombreArmario(nuevoNombre);
        return true;
    }

    /* Reinicia el armario del perfil dejándolo vacío y devuelve el anterior */
    @Override
    public Armario eliminar(int indice) {
        if (indice != 0) return null;
        Armario anterior = this.armario;
        this.armario = new Armario(this.idPerfil, "Mi Armario");
        return anterior;
    }

    /* Sobrecarga: reinicia el armario solo si coincide con la referencia enviada */
    public boolean eliminar(Armario referencia) {
        if (referencia != null && existe(referencia)) {
            eliminar(0);
            return true;
        }
        return false;
    }

    /* Comprueba si el armario enviado es el mismo que ya tiene el perfil */
    @Override
    public boolean existe(Armario candidato) {
        return candidato != null && this.armario != null && this.armario.equals(candidato);
    }

    /* Devuelve el armario dentro de un arreglo de 1 posición */
    @Override
    public Armario[] listar() {
        return (armario == null) ? new Armario[0] : new Armario[]{armario};
    }

    /* ================= GETTERS, SETTERS Y LÓGICA ================= */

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