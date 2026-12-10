package generics.classeGenerica.exercicioTres;

public class Estojo<T> {

    private T item;

    public Estojo(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }
}
