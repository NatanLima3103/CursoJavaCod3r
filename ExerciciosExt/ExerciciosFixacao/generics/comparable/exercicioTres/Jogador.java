package generics.comparable.exercicioTres;

public class Jogador implements Comparable<Jogador>{

    private String nome;
    private int pontos;

    public Jogador(String nome, int pontos) {
        this.nome = nome;
        this.pontos = pontos;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public int compareTo(Jogador outro) {
        return Integer.compare(outro.pontos, this.pontos);
    }
}
