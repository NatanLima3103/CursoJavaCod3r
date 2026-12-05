package erros.personalizadas.exercicioNove;

public class Anuncio {

    private String titulo;
    private double preco;
    private int fotos;

    public Anuncio(String titulo, double preco, int fotos) {
        this.titulo = titulo;
        this.preco = preco;
        this.fotos = fotos;
    }

    public String getTitulo() {
        return titulo;
    }

    public double getPreco() {
        return preco;
    }

    public int getFotos() {
        return fotos;
    }
}
