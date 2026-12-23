package dominio;

public enum NivelAbrigo {
    LIGERO("Abrigo ligero, ideal para clima cálido o templado"),
    MEDIO("Abrigo intermedio para clima fresco"),
    ALTO("Abrigo grueso, ideal para clima frío");

    private final String descripcion;

    NivelAbrigo(String descripcion) {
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