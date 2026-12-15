package generics.metodos.exercicioCinco;

import java.util.List;

public class Avaliador {

    public static <T extends Imovel> T maisCaro(List<T> lista) {
        if (lista.isEmpty()) {
            return null;
        }
        T maior = lista.get(0);

        for (T item : lista) {
            if (item.getValor() > maior.getValor()) {
                maior = item;
            }
        }

        return maior;
    }

    public static <T extends Imovel> double somaValores(List<T> lista) {
        double total = 0;

        for (T item : lista) {
            total += item.getValor();
        }

        return total;
    }
}
