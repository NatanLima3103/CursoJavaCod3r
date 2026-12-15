package generics.metodos.exercicioSeis;

import java.util.List;

public class Catalogo {

    public static <T extends Alugavel> T buscar(List<T> lista, String codigo) throws ItemNaoEncontradoException {
        for (T item : lista) {
            if (item.getCodigo().equals(codigo)) {
                return item;
            }
        }

        throw new ItemNaoEncontradoException(codigo);
    }

    public static <T extends Alugavel> double custoTotal(List<T> lista, int dias) {
        double total = 0;

        for (T item : lista) {
            total += item.getDiaria() * dias;
        }

        return total;
    }
}
