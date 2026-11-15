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
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        setCorreoInstitucional(correoInstitucional); // Usa el setter para validar
        this.contrasenia = contrasenia;
    }

    //GETEERS Y SETTERS
    public int getIdUsuario() {
        return idUsuario;
    }
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if(Validador.validarCaracteres(nombre)) {
            this.nombre = nombre;
        }
    }

    public String getCorreoInstitucional() {
        return correoInstitucional;
    }
    public void setCorreoInstitucional(String correoInstitucional) {
        if(Validador.validarCorreo(correoInstitucional)) {
            this.correoInstitucional = correoInstitucional;
        } else {
            this.correoInstitucional = "correo.invalido@uce.edu.ec";
        }
    }

    public String getContrasenia() {
        return contrasenia;
    }
    public void setContrasenia(String contrasenia) {
        if(Validador.validarContrasenia(contrasenia)) {
            this.contrasenia = contrasenia;
        }
    }

    public PerfilUsuario getPerfil() {
        return perfil;
    }
    public void setPerfil(PerfilUsuario perfil) {
        this.perfil = perfil;
    }

    public Actividad[] getActividades() {
        return actividades;
    }
    public Clima[] getClimas() {
        return climas;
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

    //METODOS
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
