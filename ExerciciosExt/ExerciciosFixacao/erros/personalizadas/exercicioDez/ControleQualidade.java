package erros.personalizadas.exercicioDez;

import java.util.Arrays;
import java.util.List;

public class ControleQualidade {

    public static void main(String[] args) {
        LoteProducao lote = new LoteProducao("LOTE-45");

        List<Inspecao> inspecoes = Arrays.asList(
                new InspecaoMedida(10.0),
                new InspecaoAcabamento(7)
        );

        List<Peca> pecas = Arrays.asList(
                new Peca("P-001", 9.8, 9),
                new Peca("P-002", 10.5, 8),
                new Peca("P-003", 9.9, 5),
                new Peca("P-004", 10.0, 7)
        );

        for (Peca p : pecas) {
            try {
                for (Inspecao i : inspecoes) {
                    i.inspecionar(p);
                }
                lote.registrar(p);
                System.out.println("Aprovada: " + p.getCodigo());
            } catch (MedidaForaDoPadraoException e ) {
                System.out.println("Reprovada -> " + e.getMessage());
                System.out.println("Desvio: " + e.getDesvio() + " mm");
            } catch (PecaReprovadaException e) {
                System.out.println("Reprovada -> " + e.getMessage());
            } finally {
                System.out.println("---");
            }
        }

        System.out.println("Aprovadas no " + lote.getIdentificacao() + ": " +
                lote.getQuantidadeAprovada());
    }

}
