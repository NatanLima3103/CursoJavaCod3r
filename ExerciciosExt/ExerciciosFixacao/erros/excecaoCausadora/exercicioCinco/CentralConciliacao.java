package erros.excecaoCausadora.exercicioCinco;

import java.util.Arrays;
import java.util.List;

public class CentralConciliacao {

    static void processar(Transacao t) {
        try {
            int valor = Integer.parseInt(t.getValorBruto());
            int porParcela = valor / t.getParcelas();
            System.out.println("Transacao " + t.getCodigo() + " conciliada: " + porParcela + " por parcela");
        } catch (NumberFormatException e) {
            throw new ValorIlegivelException(t.getValorBruto(), e);
        } catch (ArithmeticException e) {
            throw new ParcelamentoInvalidoException(t.getCodigo(), e);
        } finally {
            System.out.println("Registro fechado: " + t.getCodigo());
        }
    }

    public static void main(String[] args) {
        List<Transacao> transacoes = Arrays.asList(
            new Transacao("T-01", "1200", 3),
            new Transacao("T-02", "mil", 2),
            new Transacao("T-03", "900", 0)
        );

        int conciliadas = 0;
        int falhas = 0;

        for (Transacao t : transacoes) {
            try {
                processar(t);
                conciliadas++;
            } catch (ValorIlegivelException e) {
                falhas++;
                System.out.println("Falha: " + e.getMessage());
                System.out.println("Valor recebido: " + e.getValorRecebido());
                System.out.println("Causa: " + e.getCause().getClass().getSimpleName());
            } catch (ConciliacaoException e) {
                falhas++;
                System.out.println("Falha: " + e.getMessage());
                System.out.println("Causa: " + e.getCause().getClass().getSimpleName());
            }
        }
        System.out.println("Conciliadas: " + conciliadas + " | Falhas: " + falhas);
    }
}
