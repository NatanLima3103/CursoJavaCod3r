package erros.trycatch.exercicioDez;

import java.util.Arrays;
import java.util.List;

public class FechamentoLocacao {

    static void validar(Locacao l) throws LocacaoInvalidaException{
        if (l.getPlaca().length() != 7) {
            throw new LocacaoInvalidaException("Placa invalida: " + l.getPlaca());
        }
        if (l.getDias() < 0){
            throw new LocacaoInvalidaException("Dias negativos: " + l.getDias());
        }
        if (l.getValorDiaria() <= 0){
            throw new LocacaoInvalidaException("Diaria invalida: " + l.getValorDiaria());
        }
    }

    static int mediaPorDia(Locacao l) throws LocacaoInvalidaException{
        validar(l);
        int total = (int) (l.getDias() * l.getValorDiaria());

        return total / l.getDias();
    }

    public static void main(String[] args) {
        List<Locacao> locacoes = Arrays.asList(
                new Locacao("ABC1D23", 3, 120.0),
                new Locacao("XY12", 2, 100.0),
                new Locacao("EFG4H56", 0, 150.0),
                new Locacao("IJK7L89", 5, -50.0)
        );

        for (Locacao l : locacoes){
            try {
                int media = mediaPorDia(l);

                System.out.println("Placa " + l.getPlaca() + " | Media por dia: " + media);
            } catch (LocacaoInvalidaException e) {
                System.out.println("Recusada: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Erro inesperado (" + e.getMessage() + ") na placa " + l.getPlaca());
            } finally {
                System.out.println("---");
            }
        }

        System.out.println("=== FECHAMENTO CONCLUIDO ===");
    }
}
