package dominio;

public enum SensacionTermica {
    FRIO("Frío"),
    TEMPLADO("Templado"),
    CALIDO("Cálido");

    private final String descripcion;

    SensacionTermica(String descripcion) {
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