package generics.comparable.exercicioCinco;

import java.util.Comparator;
import java.util.stream.Stream;

public class Principal {

    public static void main(String[] args) {
        Produto arroz = new Produto("Arroz", 25.0);
        Produto cafe = new Produto("Cafe", 18.0);
        Produto leite = new Produto("Leite", 6.0);

        Comparator<Produto> ordemNatural = (a, b) -> a.compareTo(b);
        Comparator<Produto> ordemInvertida = (a, b) -> b.compareTo(a);

        Stream.of(arroz, cafe, leite).min(ordemNatural)
                .ifPresent(p -> System.out.println("Mais barato: " + p.getNome()));

        Stream.of(arroz, cafe, leite).max(ordemNatural)
                .ifPresent(p -> System.out.println("Mais caro: " + p.getNome()));

        Stream.of(arroz, cafe, leite).min(ordemInvertida)
                .ifPresent(p -> System.out.println("Min com ordem invertida: " + p.getNome()));
    }
}
