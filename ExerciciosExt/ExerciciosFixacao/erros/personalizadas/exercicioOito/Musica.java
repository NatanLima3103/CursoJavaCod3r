package erros.personalizadas.exercicioOito;

public class Musica {

    private String titulo;
    private int duracaoSegundos;

    public Musica(String titulo, int duracaoSegundos) {
        this.titulo = titulo;
        this.duracaoSegundos = duracaoSegundos;
    }

    public String getTitulo(){
        return titulo;
    }

    public int getDuracaoSegundos(){
        return duracaoSegundos;
    }
}
