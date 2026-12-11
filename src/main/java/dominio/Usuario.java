package dominio;

import util.Validador;
import java.util.Objects;

public class Usuario {
    private static final int CAPACIDAD_INICIAL = 3;

    private int idUsuario;
    private String nombre;
    private String correoInstitucional;
    private String contrasenia;
    private PerfilUsuario perfil;
    private Clima clima; // Solo 1 clima y no varios
    private Actividad[] actividades;
    private int totalActividades;

    // CONSTRUCTORES
    public Usuario() {
        this(0, "Usuario", "correo.invalido@uce.edu.ec", "1234");
    }

    public Usuario(int idUsuario, String nombre, String correoInstitucional, String contrasenia) {
        this.idUsuario = (idUsuario >= 0) ? idUsuario : 0;
        this.nombre = (nombre != null && Validador.validarCaracteres(nombre)) ? nombre.trim() : "Usuario";
        setCorreoInstitucional(correoInstitucional);
        this.contrasenia = (contrasenia != null && Validador.validarContrasenia(contrasenia)) ? contrasenia : "1234";
        this.actividades = new Actividad[CAPACIDAD_INICIAL];
        this.totalActividades = 0;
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
        this.perfil = perfil;
    }

    // RELACIÓN 1 A 1 CON CLIMA (solo 1 y no varios)
    public Clima getClima() {
        return clima;
    }

    public void setClima(Clima clima) {
        this.clima = clima;
    }

    public boolean agregarClima(Clima clima) {
        if (clima == null) return false;
        this.clima = clima;
        return true;
    }

    // Sobrecarga: toma un Clima que YA existe en la lista del gestor por su ID (sin crear uno nuevo)
    public boolean agregarClima(Clima[] listaGestor, int idClima) {
        if (listaGestor == null) return false;
        for (Clima existente : listaGestor) {
            if (existente != null && existente.getIdClima() == idClima) {
                return agregarClima(existente);
            }
        }
        return false;
    }

    public Clima consultarClima() {
        return clima;
    }

    public boolean editarClima(Clima nuevoClima) {
        if (nuevoClima == null) return false;
        this.clima = nuevoClima;
        return true;
    }

    public Clima eliminarClima() {
        Clima anterior = this.clima;
        this.clima = null;
        return anterior;
    }

    // RELACIÓN 1 A MUCHOS CON ACTIVIDAD (CONTROLADO POR CONTADOR totalActividades)
    public int getTotalActividades() {
        return totalActividades;
    }

    public Actividad[] getActividades() {
        Actividad[] copia = new Actividad[totalActividades];
        System.arraycopy(actividades, 0, copia, 0, totalActividades);
        return copia;
    }

    public void setActividades(Actividad[] nuevasActividades) {
        if (nuevasActividades != null) {
            int capacidad = Math.max(CAPACIDAD_INICIAL, nuevasActividades.length);
            this.actividades = new Actividad[capacidad];
            this.totalActividades = 0;
            for (Actividad a : nuevasActividades) {
                if (a != null) {
                    this.actividades[totalActividades++] = a;
                }
            }
        }
    }

    public boolean existeActividad(Actividad actividad) {
        if (actividad == null) return false;
        for (int i = 0; i < totalActividades; i++) {
            if (actividades[i].equals(actividad)) {
                return true;
            }
        }
        return false;
    }

    public boolean agregarActividad(Actividad actividad) {
        if (actividad == null || existeActividad(actividad)) {
            return false;
        }
        if (totalActividades == actividades.length) {
            Actividad[] ampliado = new Actividad[actividades.length + CAPACIDAD_INICIAL];
            System.arraycopy(actividades, 0, ampliado, 0, totalActividades);
            actividades = ampliado;
        }
        actividades[totalActividades] = actividad;
        totalActividades++;
        return true;
    }

    // Sobrecarga: toma una Actividad que YA existe en la lista del gestor por su ID (sin crear otra)
    public boolean agregarActividad(Actividad[] listaGestor, int idActividad) {
        if (listaGestor == null) return false;
        for (Actividad existente : listaGestor) {
            if (existente != null && existente.getIdActividad() == idActividad) {
                return agregarActividad(existente);
            }
        }
        return false;
    }

    public Actividad consultarActividad(int indice) {
        if (indice >= 0 && indice < totalActividades) {
            return actividades[indice];
        }
        return null;
    }

    public boolean editarActividad(int indice, Actividad nueva) {
        if (indice < 0 || indice >= totalActividades || nueva == null) {
            return false;
        }
        if (!actividades[indice].equals(nueva) && existeActividad(nueva)) {
            return false;
        }
        actividades[indice] = nueva;
        return true;
    }

    public Actividad eliminarActividad(int indice) {
        if (indice < 0 || indice >= totalActividades) {
            return null;
        }
        Actividad eliminada = actividades[indice];
        int elementosAMover = totalActividades - indice - 1;
        if (elementosAMover > 0) {
            System.arraycopy(actividades, indice + 1, actividades, indice, elementosAMover);
        }
        actividades[totalActividades - 1] = null;
        totalActividades--;
        return eliminada;
    }

    // METODOS DE CUENTA
    public boolean iniciarSesion() {
        return correoInstitucional != null && contrasenia != null;
    }

    public boolean iniciarSesion(String correo, String clave) {
        if (correo == null || clave == null) return false;
        return correoInstitucional.equalsIgnoreCase(correo.trim()) && contrasenia.equals(clave);
    }

    public boolean iniciarSesion(Usuario referencia) {
        if (referencia == null) return false;
        return iniciarSesion(referencia.getCorreoInstitucional(), referencia.getContrasenia());
    }

    public void crearCuenta() {
        System.out.println("[RESULTADO]: Cuenta creada para " + nombre + " (" + correoInstitucional + ").");
    }

    public void actualizarUsuario(Usuario referencia) {
        if (referencia != null) {
            setNombre(referencia.getNombre());
            setCorreoInstitucional(referencia.getCorreoInstitucional());
            setContrasenia(referencia.getContrasenia());
        }
    }

    public void eliminarCuenta() {
        System.out.println("[RESULTADO]: Cuenta de " + nombre + " eliminada.");
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Usuario usuario)) return false;
        return idUsuario == usuario.idUsuario && Objects.equals(correoInstitucional, usuario.correoInstitucional);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUsuario, correoInstitucional);
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", nombre='" + nombre + '\'' +
                ", correoInstitucional='" + correoInstitucional + '\'' +
                ", totalActividades=" + totalActividades +
                '}';
    }
}