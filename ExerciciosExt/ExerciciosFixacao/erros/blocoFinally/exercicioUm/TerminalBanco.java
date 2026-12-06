package erros.blocoFinally.exercicioUm;

public class TerminalBanco {

    static void sacar(String cliente, double saldo, double valor){
        System.out.println("Lendo cartao de " + cliente);

        if (valor > saldo) {
            throw new IllegalArgumentException(
                    "Saldo insuficiente para " +
                    cliente);
        }
        System.out.println("Entregando " + valor + " reais");
    }

    public static void main(String[] args) {
        System.out.println("=== Operacao 1 ===");

        try {
            sacar("Ana", 1000.0, 300.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Recusado -> " + e.getMessage());
        } finally {
            System.out.println("Cartao devolvido");
        }

        System.out.println("=== Operacao 2 ===");
        try {
            sacar("Bruno", 200.0, 500.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Recusado -> " + e.getMessage());
        } finally {
            System.out.println("Cartao devolvido");
        }

        System.out.println("Terminal liberado");
    }
}
