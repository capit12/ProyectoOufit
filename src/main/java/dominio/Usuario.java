package dominio;

import util.Validador;
import java.util.Arrays;

public class Usuario {
    private int idUsuario;
    private String nombre;
    private String correoInstitucional;
    private String contrasenia;
    private PerfilUsuario perfil;
    private Actividad[] actividades = new Actividad[0];
    private Clima[] climas = new Clima[0];

    public Usuario() {
        this.idUsuario = 0;
        this.nombre = "Sin Nombre";
        this.correoInstitucional = "sin@correo.com";
        this.contrasenia = "1234";
        this.perfil = null;
    }

    public Usuario(int idUsuario, String nombre, String correoInstitucional, String contrasenia) {
        this.idUsuario = (idUsuario >= 0) ? idUsuario : 0;
        this.nombre = (nombre != null && Validador.validarCaracteres(nombre)) ? nombre.trim() : "Sin Nombre";
        setCorreoInstitucional(correoInstitucional);
        this.contrasenia = (contrasenia != null && Validador.validarContrasenia(contrasenia)) ? contrasenia : "1234";
        this.perfil = null;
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
        return actividades;
    }

    public void setActividades(Actividad[] actividades) {
        if (actividades != null) {
            this.actividades = Arrays.copyOf(actividades, actividades.length);
        }
    }

    public Clima[] getClimas() {
        return climas;
    }

    public void setClimas(Clima[] climas) {
        if (climas != null) {
            this.climas = Arrays.copyOf(climas, climas.length);
        }
    }

    public void agregarActividad(Actividad actividad) {
        if (actividad != null) {
            actividades = Arrays.copyOf(actividades, actividades.length + 1);
            actividades[actividades.length - 1] = actividad;
        }
    }

    public void agregarClima(Clima clima) {
        if (clima != null) {
            climas = Arrays.copyOf(climas, climas.length + 1);
            climas[climas.length - 1] = clima;
        }
    }

    // MÉTODOS
    public void crearCuenta() {
        System.out.println("[RESULTADO]: Cuenta de usuario guardada.");
    }

    public boolean iniciarSesion() {
        return true;
    }

    public void eliminarCuenta() {
        System.out.println("[RESULTADO]: Cuenta eliminada del sistema.");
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