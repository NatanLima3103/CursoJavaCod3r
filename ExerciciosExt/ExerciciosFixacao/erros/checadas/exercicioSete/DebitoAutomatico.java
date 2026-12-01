package erros.checadas.exercicioSete;

public class DebitoAutomatico {

    static void debitarComChecada(String cliente, double saldo, double valor) throws SaldoInsuficienteException {
        if (valor > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente de " + cliente);
        }

        System.out.println("Debitado de " + cliente + ": " + valor);
    }

    static void debitarComNaoChecada(String cliente, double limite, double valor) {
        if (valor > limite) {
            throw new LimiteExcedidoException("Limite excedido de " + cliente);
        }
        System.out.println("Debitado de " + cliente + ": " + valor);
    }

    public static void main(String[] args) {
        try {
            debitarComChecada("Ana", 500, 150);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Recusado: " + e.getMessage());
        }

        try {
            debitarComChecada("Bruno", 80, 150);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Recusado: " + e.getMessage());
        }

        debitarComNaoChecada("Carla", 500, 150);

        try {
            debitarComNaoChecada("Davi", 80, 150);
        } catch (LimiteExcedidoException e) {
            System.out.println("Recusado: " + e.getMessage());
        }

        System.out.println("=== LOTE PROCESSADO ===");
    }
}
