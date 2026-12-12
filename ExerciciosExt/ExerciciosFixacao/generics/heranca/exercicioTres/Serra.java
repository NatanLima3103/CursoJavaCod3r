package generics.heranca.exercicioTres;

public class Serra extends Ferramenta{

    public Serra(String nome, int horasUso) {
        super(nome, horasUso);
    }

    public String cortar() {
        return "Serra cortando";
    }
}
