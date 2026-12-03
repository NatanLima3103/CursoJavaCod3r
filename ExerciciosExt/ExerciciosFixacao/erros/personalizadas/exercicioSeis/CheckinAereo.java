package erros.personalizadas.exercicioSeis;

import java.util.Arrays;
import java.util.List;

public class CheckinAereo {

    public static void main(String[] args) {
        List<Bagagem> bagagens = Arrays.asList(
                new Bagagem("Ana", 20.0),
                new Bagagem("Bruno", 28.0),
                new Bagagem("Carla", 31.5)
        );

        for (Bagagem b : bagagens) {
            try {
                despachar(b, 23.0);
            } catch (BagagemAcimaDoLimiteException e) {
                System.out.println("Recusada -> " + e.getMessage());
                System.out.println("Passageiro: " + e.getBagagem().getPassageiro());
                System.out.println("Excesso: " + e.getExcesso() + " kg");
                System.out.println("Taxa: R$ " + e.calcularTaxa());
            }
        }
        System.out.println("=== CHECKIN ENCERRADO ===");
    }

    static void despachar(Bagagem bagagem, double limite) {
        if (bagagem.getPeso() > limite) {
            throw new BagagemAcimaDoLimiteException(bagagem, limite);
        }
        System.out.println("Despachada: " + bagagem.getPassageiro() + " - " + bagagem.getPeso() + " kg");
    }
}
