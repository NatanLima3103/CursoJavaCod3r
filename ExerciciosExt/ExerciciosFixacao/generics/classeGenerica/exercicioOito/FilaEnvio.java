package generics.classeGenerica.exercicioOito;

import java.util.ArrayList;
import java.util.List;

public class FilaEnvio<T> {

    private List<T> fila = new ArrayList<>();

    public void entrar(T item) {
        fila.add(item);
    }

    public int total() {
        return fila.size();
    }

    public boolean temItens() {
        if (fila.isEmpty()) {
            return false;
        } else {
            return true;
        }
    }

    public T proximo() {
        if (fila.isEmpty()) {
            return null;
        } else {
            return fila.remove(0);
        }
    }
}
