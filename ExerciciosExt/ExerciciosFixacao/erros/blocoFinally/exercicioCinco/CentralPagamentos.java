package erros.blocoFinally.exercicioCinco;

import java.util.Arrays;
import java.util.List;

public class CentralPagamentos {

    static void processar(Boleto boleto) {
        try {
            System.out.println("Processando " + boleto.getCodigo());
            if (boleto.getDiasAtraso() > 0) {
                throw new BoletoVencidoException(boleto.getCodigo(), boleto.getDiasAtraso());
            }
            if (boleto.getValorPago() < boleto.getValorDevido()) {
                throw new ValorIncompativelException(boleto.getCodigo(), boleto.getValorDevido(), boleto.getValorPago());
            }
            System.out.println("Pago com sucesso");
        } finally {
            System.out.println("Registro fechado");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Lote de pagamentos ===");
        List<Boleto> lote = Arrays.asList(
                new Boleto("B-001", 150.0, 150.0, 0),
                new Boleto("B-002", 200.0, 180.0, 0),
                new Boleto("B-003", 300.0, 300.0, 5)
        );

        int processados = 0;
        int sucessos = 0;
        int falhas = 0;

        for (Boleto boleto : lote) {
            try {
                processar(boleto);
                sucessos++;
            } catch (ValorIncompativelException e) {
                System.out.println("Divergencia -> " + e.getMessage() + " | diferenca: " + e.getDiferenca());
                falhas++;
            } catch (PagamentoInvalidoException e) {
                System.out.println("Recusado -> " + e.getMessage());
                falhas++;
            } finally {
                processados++;
            }
        }
        System.out.println("Processados: " + processados + " | Sucessos: " + sucessos +
                " | Falhas: " + falhas);
    }
}
