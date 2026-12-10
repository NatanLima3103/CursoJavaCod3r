package generics.classeGenerica.exercicioTres;

public class Violino {

    private String marca;
    private int ano;
    private final Integer anoAtual = 2026;

    public Violino(String marca, int ano) {
        this.marca = marca;
        this.ano = ano;
    }

    public String getMarca() {
        return marca;
    }

    public int getAno() {
        return ano;
    }

    public int calcularIdade() {
        return anoAtual - ano;
    }
}
