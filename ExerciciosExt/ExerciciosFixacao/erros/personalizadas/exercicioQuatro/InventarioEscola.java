package erros.personalizadas.exercicioQuatro;

public class InventarioEscola {

    static void registrar(String item, String quantidadeTexto) {
        try {
            int quantidade = Integer.parseInt(quantidadeTexto);
            System.out.println("Registrado: " + item + " - " + quantidade + " unidades");
        } catch (NumberFormatException e) {
            throw new LeituraInvalidaException(item, quantidadeTexto, e);
        }
    }

    public static void main(String[] args) {
        registrar("Caderno", "40");

        try {
            registrar("Caneta", "doze");
        } catch (LeituraInvalidaException e) {
            System.out.println("Falha -> " + e.getMessage());
            System.out.println("Valor recebido: " + e.getValorRecebido());
            System.out.println("Causa original: " + e.getCause().getClass().getSimpleName());
            System.out.println("Detalhe: " + e.getCause().getMessage());
        }

        try {
            registrar("Borracha", "7,5");
        } catch (LeituraInvalidaException e) {
            System.out.println("Falha -> " + e.getMessage());
            System.out.println("Valor recebido: " + e.getValorRecebido());
            System.out.println("Causa original: " + e.getCause().getClass().getSimpleName());
            System.out.println("Detalhe: " + e.getCause().getMessage());
        }

        System.out.println("=== INVENTARIO ENCERRADO ===");
    }
}
