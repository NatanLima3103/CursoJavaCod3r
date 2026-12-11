package generics.classeGenerica.exercicioDez;

import java.util.ArrayList;
import java.util.List;

public class Agenda<T> {

    private List<T> itens = new ArrayList<>();
    private int capacidade;

    public Agenda (int capacidade) {
        this.capacidade = capacidade;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void agendar(T item) throws AgendaCheiaException{
        if (itens.size() == capacidade) {
            throw new AgendaCheiaException("Agenda cheia", capacidade);
        } else {
            itens.add(item);
        }
    }

    public T buscar(int posicao) {
        return itens.get(posicao);
    }

    public int total() {
        return itens.size();
    }
}
