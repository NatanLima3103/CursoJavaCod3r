package generics.heranca.exercicioTres;

public class Ferramenta {

    private String nome;
    private int horasUso;

    public Ferramenta(String nome, int horasUso) {
        this.nome = nome;
        this.horasUso = horasUso;
    }

    public String getNome() {
        return nome;
    }

    public boolean precisaRevisao() {
        return horasUso > 100;
    }
}
