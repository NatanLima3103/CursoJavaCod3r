package erros.personalizadas.exercicioUm;

public class BilheteriaTeatro {

    static void vender(String sessao, int disponiveis, int solicitados) {
        if (solicitados > disponiveis) {
            throw new LotacaoExcedidaException(sessao, disponiveis, solicitados);
        }
        System.out.println("Venda confirmada: " + solicitados + " lugares - sessao " + sessao);
    }

    public static void main(String[] args) {
        vender("19h", 10, 4);

        try {
            vender("21h", 3, 5);
        } catch (LotacaoExcedidaException e) {
            System.out.println("Recusado -> " + e.getMessage());
        }

        try {
            vender("23h", 0, 1);
        } catch (LotacaoExcedidaException e) {
            System.out.println("Recusado -> " + e.getMessage());
        }

        System.out.println("=== BILHETERIA FECHADA ===");
    }
}
