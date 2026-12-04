package erros.personalizadas.exercicioOito;

import java.util.ArrayList;
import java.util.List;

public class ProgramaRadio {

    private String nome;
    private int limiteSegundos;

    private List<Musica> alinhamento = new ArrayList<>();

    public ProgramaRadio(String nome, int limiteSegundos){
        this.nome = nome;
        this.limiteSegundos = limiteSegundos;
    }

    public int tempoUsado() {
        int total = 0;

        for (Musica m : alinhamento) {
            total += m.getDuracaoSegundos();
        }

        return total;
    }

    public int getQuantidade() {
        return alinhamento.size();
    }

    public void adicionar(Musica musica) {
        int usado = tempoUsado();

        if (usado + musica.getDuracaoSegundos() > limiteSegundos){
            throw new TempoExcedidoException(musica, limiteSegundos - usado);
        }

        alinhamento.add(musica);
        System.out.println("Adicionada: " + musica.getTitulo() + " (" +
                musica.getDuracaoSegundos() + "s)");
    }
}
