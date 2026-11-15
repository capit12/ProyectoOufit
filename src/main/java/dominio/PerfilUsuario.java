package dominio;

import util.Validador;

public class PerfilUsuario {
    private int idPerfil;
    private String estiloPreferido;
    private String talla;
    private Armario armario;

    public PerfilUsuario() {
        this(0, "Casual", "M");
    }

    public PerfilUsuario(int idPerfil, String estiloPreferido, String talla) {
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

    // MÉTODOS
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
                '}';
    }
}