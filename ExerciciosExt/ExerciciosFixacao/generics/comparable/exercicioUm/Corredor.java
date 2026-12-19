package generics.comparable.exercicioUm;

public class Corredor implements Comparable<Corredor>{

    private String nome;
    private int tempoSegundos;

    public Corredor(String nome, int tempoSegundos) {
        this.nome = nome;
        this.tempoSegundos = tempoSegundos;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public int compareTo(Corredor outro) {
        return Integer.compare(this.tempoSegundos, outro.tempoSegundos);
    }
}
