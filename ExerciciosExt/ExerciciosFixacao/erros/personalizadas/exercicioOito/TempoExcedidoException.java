package erros.personalizadas.exercicioOito;

public class TempoExcedidoException extends RuntimeException{

    private Musica musica;
    private int tempoDisponivel;

    public TempoExcedidoException(Musica musica, int tempoDisponivel) {
        super("Musica " + musica.getTitulo() + " de " + musica.getDuracaoSegundos() +
                "s nao cabe em " + tempoDisponivel + "s restantes");
        this.musica = musica;
        this.tempoDisponivel = tempoDisponivel;
    }

    public int getFalta(){
        return musica.getDuracaoSegundos() - tempoDisponivel;
    }
}
