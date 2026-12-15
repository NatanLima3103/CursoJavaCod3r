package generics.metodos.exercicioQuatro;

import java.util.ArrayList;
import java.util.List;

public class Colecoes {

    public static <T> List<T> juntar(List<T> primeira, List<T> segunda) {
        List<T> resultado = new ArrayList<>();

        resultado.addAll(primeira);
        resultado.addAll(segunda);

        return resultado;
    }

    public static <T> List<T> repetir(T item, int vezes) {
        List<T> resultado = new ArrayList<>();

        for (int i = 0; i < vezes; i++) {
            resultado.add(item);
        }

        return resultado;
    }

    public static <T> int contar(List<T> lista, T procurado) {
        int total = 0;

        for (T item : lista) {
            if (item.equals(procurado)) {
                total++;
            }
        }

        return total;
    }
}
