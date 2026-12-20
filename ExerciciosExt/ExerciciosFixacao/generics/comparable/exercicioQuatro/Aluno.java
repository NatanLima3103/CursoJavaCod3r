package generics.comparable.exercicioQuatro;

public class Aluno implements Comparable<Aluno>{

    private String nome;
    private int nota;

    public Aluno(String nome, int nota) {
        this.nome = nome;
        this.nota = nota;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public int compareTo(Aluno outro) {
        int resultado = Integer.compare(outro.nota, this.nota);

        if (resultado != 0) {
            return resultado;
        }
        return this.nome.compareTo(outro.nome);
    }

}
