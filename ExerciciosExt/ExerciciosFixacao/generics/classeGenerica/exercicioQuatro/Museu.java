package generics.classeGenerica.exercicioQuatro;

public class Museu {

    public static void main(String[] args) {
        Acervo<Quadro> acervoQuadros = new Acervo<>();

        acervoQuadros.adicionar(new Quadro("Mar Calmo", "Ana Prado"));
        acervoQuadros.adicionar(new Quadro("Serra Azul", "Joao Reis"));

        System.out.println("Quadros no acervo: " + acervoQuadros.total());

        Quadro primeiro = acervoQuadros.buscar(0);

        System.out.println("Primeiro: " + primeiro.getTitulo() + " - " + primeiro.getAutor());

        System.out.println("Segundo autor: " + acervoQuadros.buscar(1).getAutor());

        Acervo<String> acervoMoedas = new Acervo<>();

        acervoMoedas.adicionar("Moeda de prata");
        acervoMoedas.adicionar("Moeda de bronze");
        acervoMoedas.adicionar("Moeda de ouro");

        System.out.println("Moedas no acervo: " + acervoMoedas.total());

        int totalMoedas = acervoMoedas.total();

        System.out.println("Ultima: " + acervoMoedas.buscar(totalMoedas - 1));

        System.out.println("Museu aberto");
    }
}
