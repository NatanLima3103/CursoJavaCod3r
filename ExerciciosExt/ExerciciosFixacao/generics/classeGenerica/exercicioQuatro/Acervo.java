package generics.classeGenerica.exercicioQuatro;

import java.util.ArrayList;
import java.util.List;

public class Acervo<T> {

    private List<T> itens = new ArrayList<>();

    public void adicionar(T item) {
        itens.add(item);
    }

    public T buscar(int posicao) {
        return itens.get(posicao);
    }

    public int total() {
        return itens.size();
    }
}
