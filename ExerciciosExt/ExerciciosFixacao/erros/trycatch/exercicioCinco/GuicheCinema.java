package erros.trycatch.exercicioCinco;

public class GuicheCinema {

    public static void venderIngresso(String filme, int idade, int quantidade){
        if (idade < 0) {
            throw new IllegalArgumentException("Idade nao pode ser negativa");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero: " + quantidade);
        }
        if (idade < 18){
            throw new IllegalArgumentException("Idade minima 18 para o filme " + filme);
        }

        System.out.println("Venda aprovada: " + quantidade + " ingresso(s) para " + filme);
    }

    public static void tentarVender(String filme, int idade, int quantidade) {
        try {
            venderIngresso(filme, idade, quantidade);
        } catch (IllegalArgumentException e) {
            System.out.println("Venda recusada: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        tentarVender("Duna", 25, 2);
        tentarVender("Duna", -5, 2);
        tentarVender("Duna", 25, 0);
        tentarVender("Duna", 15, 1);

        System.out.println("=== GUICHE FECHADO ===");
    }
}
