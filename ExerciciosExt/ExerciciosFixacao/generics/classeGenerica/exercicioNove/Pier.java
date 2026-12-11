package generics.classeGenerica.exercicioNove;

import java.util.ArrayList;
import java.util.List;

public class Pier<T> {

    private List<T> atracados = new ArrayList<>();
    private int vagas;

    public Pier(int vagas) {
        this.vagas = vagas;
    }

    public void atracar(T item) throws PierLotadoException{
        if (atracados.size() == vagas) {
            throw new PierLotadoException("Pier lotado", vagas);
        } else {
            atracados.add(item);
        }
    }

    public T liberar() {
        if (atracados.isEmpty()) {
            throw new PierVazioException("Pier vazio");
        } else {
            return atracados.remove(0);
        }
    }

    public int total() {
        return atracados.size();
    }


}
