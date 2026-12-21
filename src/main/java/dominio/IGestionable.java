package dominio;
public interface IGestionable<T> {
    boolean agregar(T elemento);
    T consultar(int indice);
    boolean editar(int indice, T nuevoElemento);
    T eliminar(int indice);
    boolean existe(T elemento);
    T[] listar();
}