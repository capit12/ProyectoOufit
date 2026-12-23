package dominio;

public enum TipoClima {
    SOLEADO("Cielo despejado y soleado"),
    NUBLADO("Cielo parcial o totalmente nublado"),
    LLUVIOSO("Presencia de lluvia o precipitaciones");

    private final String descripcion;

    TipoClima(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}