package generics.metodos.exercicioTres;

import java.util.List;

public class Listas {

    public static <T> T primeiro(List<T> lista) {
        if (lista.isEmpty()) {
            return null;
        } else {
            return lista.get(0);
        }
    }

    public static <T> T ultimo(List<T> lista) {
        if (lista.isEmpty()) {
            return null;
        } else {
            int ultimaPosicao = lista.size() - 1;
            return lista.get(ultimaPosicao);
        }
    }

    public static <T> void imprimirTodos(String titulo, List<T> lista) {
        System.out.println(titulo + ":");

        for (T item : lista) {
            System.out.println("- " + item);
        }
    }
}
