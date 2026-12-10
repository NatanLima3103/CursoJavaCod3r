package generics.classeGenerica.exercicioSeis;

public class Roupa {

    private String tipo;
    private String cor;

    public Roupa(String tipo, String cor) {
        this.tipo = tipo;
        this.cor = cor;
    }

    @Override
    public String toString() {
        return tipo + " " + cor;
    }
}
