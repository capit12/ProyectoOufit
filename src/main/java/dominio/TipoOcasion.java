package dominio;

public enum TipoOcasion {
    OFICINA("Formal o vestimenta de trabajo/oficina"),
    CASUAL("Informal o uso diario"),
    DEPORTE("Actividad física o deportiva");

    private final String descripcion;

    TipoOcasion(String descripcion) {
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