package dominio;

public enum Talla {
    XS("Extra Pequeña"),
    S("Pequeña"),
    M("Mediana"),
    L("Grande"),
    XL("Extra Grande");

    private final String descripcion;

    Talla(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return name() + " (" + descripcion + ")";
    }
}