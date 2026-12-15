package generics.metodos.exercicioTres;

import java.util.ArrayList;
import java.util.List;

public class CorridaDeRua {

    public static void main(String[] args) {
        List<String> corredores = new ArrayList<>();

        corredores.add("Ana");
        corredores.add("Bruno");
        corredores.add("Carla");

        List<Double> tempos = new ArrayList<>();
        tempos.add(42.5);
        tempos.add(45.0);
        tempos.add(47.5);

        List<Integer> desistentes = new ArrayList<>();

        Listas.imprimirTodos("Corredores", corredores);

        String campea = Listas.primeiro(corredores);

        System.out.println("Campea: " + campea.toUpperCase());

        double tempoUltimo = Listas.ultimo(tempos);

        System.out.println("Tempo do ultimo: " + tempoUltimo + " min");

        Double diferenca = tempoUltimo - Listas.primeiro(tempos);

        System.out.println("Diferenca: " + diferenca + " min");

        Integer primeiroDesistente = Listas.primeiro(desistentes);

        System.out.println("Primeiro desistente: " + primeiroDesistente);
    }
}
