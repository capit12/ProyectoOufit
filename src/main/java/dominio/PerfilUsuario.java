package dominio;

import util.Validador;

public class PerfilUsuario {
    private int idPerfil;
    private String estiloPreferido;
    private String talla;
    private String ciudadUbicacion;
    private Armario armario; // composición: el armario nace y muere con el perfil

    public PerfilUsuario() {
        this.idPerfil = 0;
        this.estiloPreferido = "Casual";
        this.talla = "M";
        this.ciudadUbicacion = "Quito";
        this.armario = new Armario();
    }

    public PerfilUsuario(int idPerfil, String estiloPreferido, String talla, String ciudadUbicacion) {
        this.idPerfil = idPerfil;
        this.estiloPreferido = estiloPreferido;
        this.talla = talla;
        this.ciudadUbicacion = ciudadUbicacion;
        this.armario = new Armario(idPerfil, "Mi Armario");
    }

    //GETEERS Y SETTERS
    public int getIdPerfil() {
        return idPerfil;
    }
    public void setIdPerfil(int idPerfil) {
        this.idPerfil = idPerfil;
    }

    public String getEstiloPreferido() {
        return estiloPreferido;
    }
    public void setEstiloPreferido(String estiloPreferido) {
        if(Validador.validarEstilo(estiloPreferido)) {
            this.estiloPreferido = estiloPreferido;
        }
    }

    public String getTalla() {
        return talla;
    }
    public void setTalla(String talla) {
        if(Validador.validarTalla(talla)) {
            this.talla = talla.toUpperCase();
        }
    }

    public String getCiudadUbicacion() {
        return ciudadUbicacion;
    }
    public void setCiudadUbicacion(String ciudadUbicacion) {
        if(Validador.validarCaracteres(ciudadUbicacion)) {
            this.ciudadUbicacion = ciudadUbicacion;
        }
    }

    public Armario getArmario() {
        return armario;
    }

    //METODOS
    public void actualizarPerfil() {
        System.out.println("[RESULTADO]: Preferencias del perfil actualizadas.");
    }
    public void guardarPreferencias() {
        System.out.println("[RESULTADO]: Configuración de perfil guardada.");
    }

    @Override
    public String toString() {
        return "PerfilUsuario{" +
                "idPerfil=" + idPerfil +
                ", estiloPreferido='" + estiloPreferido + '\'' +
                ", talla='" + talla + '\'' +
                ", ciudadUbicacion='" + ciudadUbicacion + '\'' +
                '}';
    }
}