package dominio;

public enum FormatoImagen {
    JPG("Imagen JPG estándar"),
    PNG("Imagen PNG con transparencia"),
    WEBP("Imagen WebP optimizada para web");

    private final String descripcion;

    FormatoImagen(String descripcion) {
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