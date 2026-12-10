package generics.classeGenerica.exercicioSeis;

import java.util.ArrayList;
import java.util.List;

public class Cesto<T> {

    private int capacidade;
    private List<T> pecas = new ArrayList<>();

    public Cesto(int capacidade) {
        this.capacidade = capacidade;
    }

    public boolean colocar(T peca) {
        if (pecas.size() < capacidade) {
            pecas.add(peca);
            return true;
        }
        return false;
    }

    public T retirarPrimeira() {
        if (pecas.isEmpty()) {
            return null;
        }
        return pecas.remove(0);
    }

    public int total() {
        return pecas.size();
    }
}
