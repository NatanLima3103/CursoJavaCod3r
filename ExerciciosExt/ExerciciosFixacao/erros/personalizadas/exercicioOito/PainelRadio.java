package erros.personalizadas.exercicioOito;

import java.util.Arrays;
import java.util.List;

public class PainelRadio {

    public static void main(String[] args) {
        ProgramaRadio programa = new ProgramaRadio("Manha Brasileira", 600);
        List<Musica> candidatas = Arrays.asList(
                new Musica("Samba de Roda", 240),
                new Musica("Choro Antigo", 300),
                new Musica("Frevo Novo", 180),
                new Musica("Baiao Curto", 55),
                new Musica("Maracatu Final", 120)
        );

        for (Musica m : candidatas) {
            try {
                programa.adicionar(m);
            } catch (TempoExcedidoException e) {
                System.out.println("Recusada -> " + e.getMessage());
                System.out.println("Faltam: " + e.getFalta() + "s");
            }
        }

        System.out.println("Total no ar: " + programa.tempoUsado() + "s em " +
                programa.getQuantidade() + " musicas");
    }
}
