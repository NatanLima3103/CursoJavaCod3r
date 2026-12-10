package generics.classeGenerica.exercicioCinco;

import java.util.ArrayList;
import java.util.List;

public class Programacao<T> {

    private List<T> fila = new ArrayList<>();

    public void adicionar(T item) {
        fila.add(item);
    }

    public void listar() {
        for (T f : fila) {
            System.out.println("> " + f);
        }
    }

    public T ultimo() {
        if (fila.isEmpty()) {
            return null;
        }
        int totalFila = fila.size();
        return fila.get(totalFila - 1);
    }
}
