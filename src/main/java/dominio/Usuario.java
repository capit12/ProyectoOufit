package dominio;

import util.Validador;
import java.util.Objects;

/*
- Clase Usuario:
- Representa a la persona dueña de la cuenta en la aplicación.
- Guarda sus datos de acceso, su perfil, el clima actual y su lista de actividades.
 */
public class Usuario {
    /* Espacios iniciales para las actividades del usuario */
    private static final int CAPACIDAD_INICIAL = 3;
    private static int contadorId = 1;

    private int idUsuario;
    private String nombre;
    private String correoInstitucional;
    private String contrasenia;
    private PerfilUsuario perfil;
    private Clima clima; /* El usuario maneja un único clima actual */
    private Actividad[] actividades;
    private int totalActividades; /* Cuenta cuántas actividades reales hay guardadas */

    /* Constructor vacío: crea un usuario genérico */
    public Usuario() {
        this(0, "Usuario", "correo.invalido@uce.edu.ec", "1234");
    }

    /* Constructor con datos: valida nombre, correo institucional y contraseña */
    public Usuario(int idUsuario, String nombre, String correoInstitucional, String contrasenia) {
        if (idUsuario >= 1) {
            this.idUsuario = idUsuario;
            if (idUsuario >= contadorId) {
                contadorId = idUsuario + 1;
            }
        } else {
            this.idUsuario = contadorId++;
        }
        this.nombre = (nombre != null && Validador.validarCaracteres(nombre)) ? nombre.trim() : "Usuario";
        setCorreoInstitucional(correoInstitucional);
        this.contrasenia = (contrasenia != null && Validador.validarContrasenia(contrasenia)) ? contrasenia : "1234";
        this.actividades = new Actividad[CAPACIDAD_INICIAL];
        this.totalActividades = 0;
    }

    /* Reinicia el contador a 1 (útil para pruebas unitarias) */
    public static void reiniciarContadorId() {
        contadorId = 1;
    }

    /* Getters y Setters de datos de cuenta */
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

    /* Métodos para gestionar el único clima asignado al usuario */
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

    /* Busca un clima existente en la lista del gestor por ID y se lo asigna al usuario */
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

    /* Métodos para gestionar las actividades del usuario */
    public int getTotalActividades() {
        return totalActividades;
    }

    /* Devuelve solo las actividades reales guardadas */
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

    /* Comprueba si una actividad ya está registrada en la agenda del usuario */
    public boolean existeActividad(Actividad actividad) {
        if (actividad == null) return false;
        for (int i = 0; i < totalActividades; i++) {
            if (actividades[i].equals(actividad)) {
                return true;
            }
        }
        return false;
    }

    /* Agrega una actividad nueva a la lista del usuario */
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

    /* Busca una actividad ya existente en la lista del gestor por ID y la asocia al usuario */
    public boolean agregarActividad(Actividad[] listaGestor, int idActividad) {
        if (listaGestor == null) return false;
        for (Actividad existente : listaGestor) {
            if (existente != null && existente.getIdActividad() == idActividad) {
                return agregarActividad(existente);
            }
        }
        return false;
    }

    /* Obtiene una actividad por su posición */
    public Actividad consultarActividad(int indice) {
        if (indice >= 0 && indice < totalActividades) {
            return actividades[indice];
        }
        return null;
    }

    /* Reemplaza una actividad de una posición por otra nueva */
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

    /* Elimina una actividad por su índice y reorganiza las restantes */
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

    /* Verifica que existan correo y contraseña guardados */
    public boolean iniciarSesion() {
        return correoInstitucional != null && contrasenia != null;
    }

    /* Comprueba si el correo y la clave escritos coinciden con los del usuario */
    public boolean iniciarSesion(String correo, String clave) {
        if (correo == null || clave == null) return false;
        return correoInstitucional.equalsIgnoreCase(correo.trim()) && contrasenia.equals(clave);
    }

    /* Valida el inicio de sesión usando los datos de otro objeto Usuario */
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

    /* Dos usuarios son iguales si tienen el mismo correo institucional */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Usuario usuario)) return false;
        return Objects.equals(
                correoInstitucional != null ? correoInstitucional.toLowerCase() : null,
                usuario.correoInstitucional != null ? usuario.correoInstitucional.toLowerCase() : null
        );
    }

    /* Genera el código numérico único coherente con equals */
    @Override
    public int hashCode() {
        return Objects.hash(correoInstitucional != null ? correoInstitucional.toLowerCase() : null);
    }

    /* Muestra un resumen en texto del usuario */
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