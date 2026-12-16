package generics.chaveValor.exercicioTres;

public class Hortifruti {

    public static void main(String[] args) {
        Tabela<String, Double> precos = new Tabela<>();
        precos.colocar("Tomate", 6.5);
        precos.colocar("Banana", 4.0);
        precos.colocar("Maca", 8.9);

        System.out.println("Produtos: " + precos.total());

        precos.colocar("Banana", 4.5);

        System.out.println("Produtos apos atualizar: " + precos.total());

        System.out.println("Banana agora: " + precos.buscar("Banana"));

        System.out.println("Tem Uva? " + precos.contem("Uva"));

        System.out.println("Removeu Tomate? " + precos.remover("Tomate"));

        System.out.println("Removeu Tomate de novo? " + precos.remover("Tomate"));

        precos.listar();

        Tabela<Integer, String> balanca = new Tabela<>();
        balanca.colocar(1, "Tomate");
        balanca.colocar(2, "Banana");
        balanca.colocar(1, "Cenoura");

        System.out.println("Codigo 1: " + balanca.buscar(1));

        System.out.println("Codigos na balanca: " + balanca.total());
    }
}
