package dominio;

import util.Validador;
import java.util.Arrays;
import java.util.Objects;

public class Usuario {
    private int idUsuario;
    private String nombre;
    private String correoInstitucional;
    private String contrasenia;
    private PerfilUsuario perfil;
    private Actividad[] actividades;
    private Clima[] climas;

    // CONSTRUCTORES
    public Usuario() {
        this(0, "Sin Nombre", "sin@correo.com", "1234");
    }

    public Usuario(int idUsuario, String nombre, String correoInstitucional, String contrasenia) {
        super();
        this.idUsuario = (idUsuario >= 0) ? idUsuario : 0;
        this.nombre = (nombre != null && Validador.validarCaracteres(nombre)) ? nombre.trim() : "Sin Nombre";
        setCorreoInstitucional(correoInstitucional);
        this.contrasenia = (contrasenia != null && Validador.validarContrasenia(contrasenia)) ? contrasenia : "1234";
        this.perfil = null;
        this.actividades = new Actividad[0];
        this.climas = new Clima[0];
    }

    // GETTERS Y SETTERS
    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        if (idUsuario >= 0) {
            this.idUsuario = idUsuario;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && Validador.validarCaracteres(nombre)) {
            this.nombre = nombre.trim();
        }
    }

    public String getCorreoInstitucional() {
        return correoInstitucional;
    }

    public void setCorreoInstitucional(String correoInstitucional) {
        if (correoInstitucional != null && Validador.validarCorreo(correoInstitucional)) {
            this.correoInstitucional = correoInstitucional.trim();
        } else {
            this.correoInstitucional = "correo.invalido@uce.edu.ec";
        }
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        if (contrasenia != null && Validador.validarContrasenia(contrasenia)) {
            this.contrasenia = contrasenia;
        }
    }

    public PerfilUsuario getPerfil() {
        return perfil;
    }

    public void setPerfil(PerfilUsuario perfil) {
        if (perfil != null) {
            this.perfil = perfil;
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

    public Clima[] getClimas() {
        return Arrays.copyOf(climas, climas.length);
    }

    public void setClimas(Clima[] climas) {
        if (climas != null) {
            this.climas = Arrays.copyOf(climas, climas.length);
        }
    }

    // CRUD Y RELACIONES (1 A 1 CON PERFILUSUARIO)
    public boolean crearPerfil(PerfilUsuario nuevoPerfil) {
        if (nuevoPerfil == null || (this.perfil != null && this.perfil.equals(nuevoPerfil))) {
            return false;
        }
        this.perfil = nuevoPerfil;
        return true;
    }

    public boolean crearPerfil(int idPerfil, String estiloPreferido, String talla) {
        return crearPerfil(new PerfilUsuario(idPerfil, estiloPreferido, talla));
    }

    public PerfilUsuario consultarPerfil() {
        return this.perfil;
    }

    public PerfilUsuario consultarPerfil(PerfilUsuario buscado) {
        if (buscado != null && this.perfil != null && this.perfil.equals(buscado)) {
            return this.perfil;
        }
        return null;
    }

    public boolean editarPerfil(PerfilUsuario nuevoPerfil) {
        if (nuevoPerfil == null || (this.perfil != null && this.perfil.equals(nuevoPerfil))) {
            return false;
        }
        this.perfil = nuevoPerfil;
        return true;
    }

    public boolean eliminarPerfil(PerfilUsuario referencia) {
        if (referencia != null && this.perfil != null && this.perfil.equals(referencia)) {
            this.perfil = null;
            return true;
        }
        return false;
    }

    // CRUD Y RELACIONES (1 A MUCHOS CON ACTIVIDAD Y CLIMA)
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

    public boolean existeClima(Clima clima) {
        if (clima == null) return false;
        for (Clima c : climas) {
            if (c != null && c.equals(clima)) return true;
        }
        return false;
    }

    // Crear Clima
    public void agregarClima(Clima clima) {
        if (clima != null && !existeClima(clima)) {
            climas = Arrays.copyOf(climas, climas.length + 1);
            climas[climas.length - 1] = clima;
        }
    }

    public void agregarClima(int idClima, double temperatura, double probabilidadLluvia, String tipoClima) {
        agregarClima(new Clima(idClima, temperatura, probabilidadLluvia, tipoClima));
    }

    // Consultar Clima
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

    // Editar Clima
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

    // Eliminar Clima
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

    // METODOS
    public void crearCuenta() {
        System.out.println("[RESULTADO]: Cuenta de usuario guardada.");
    }

    public boolean iniciarSesion() {
        return true;
    }

    public boolean iniciarSesion(String correo, String clave) {
        return correo != null && clave != null
                && this.correoInstitucional.equalsIgnoreCase(correo.trim())
                && this.contrasenia.equals(clave);
    }

    public boolean iniciarSesion(Usuario referencia) {
        if (referencia == null) return false;
        return iniciarSesion(referencia.getCorreoInstitucional(), referencia.getContrasenia());
    }

    public void actualizarUsuario(Usuario referencia) {
        if (referencia != null) {
            setNombre(referencia.getNombre());
            setCorreoInstitucional(referencia.getCorreoInstitucional());
            setContrasenia(referencia.getContrasenia());
            if (referencia.getPerfil() != null) {
                setPerfil(referencia.getPerfil());
            }
        }
    }

    public void eliminarCuenta() {
        System.out.println("[RESULTADO]: Cuenta eliminada del sistema.");
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Usuario usuario)) return false;
        return idUsuario == usuario.idUsuario && Objects.equals(nombre, usuario.nombre) && Objects.equals(correoInstitucional, usuario.correoInstitucional) && Objects.equals(contrasenia, usuario.contrasenia) && Objects.equals(perfil, usuario.perfil) && Objects.deepEquals(actividades, usuario.actividades) && Objects.deepEquals(climas, usuario.climas);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUsuario, nombre, correoInstitucional, contrasenia, perfil, Arrays.hashCode(actividades), Arrays.hashCode(climas));
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", nombre='" + nombre + '\'' +
                ", correoInstitucional='" + correoInstitucional + '\'' +
                ", contrasenia='" + contrasenia + '\'' +
                ", perfil=" + perfil +
                '}';
    }
}