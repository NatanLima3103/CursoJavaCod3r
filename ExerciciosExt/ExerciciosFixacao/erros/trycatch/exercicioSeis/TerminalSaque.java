package erros.trycatch.exercicioSeis;

public class TerminalSaque {

    static void sacar(double saldo, double valor) throws Exception{
        if (valor <= 0){
            throw new Exception("Valor invalido: " + valor);
        }
        if (valor > saldo) {
            throw new Exception("Saldo insuficiente. Saldo: " + saldo + " | Pedido: " + valor);
        }
        System.out.println("Saque autorizado: " + valor);
    }

    public static void main(String[] args) {
        System.out.println("=== SAQUE 1 ===");
        try {
            sacar(500.0, 200.0);
        } catch (Exception e) {
            System.out.println("Negado: " + e.getMessage());
        }

        System.out.println("=== SAQUE 2 ===");
        try {
            sacar(500.0, 800.0);
        } catch (Exception e) {
            System.out.println("Negado: " + e.getMessage());
        }

        System.out.println("=== SAQUE 3 ===");
        try {
            sacar(500.0, -50.0);
        } catch (Exception e) {
            System.out.println("Negado: " + e.getMessage());
        }

        System.out.println("=== TERMINAL LIVRE ===");
    }
}
