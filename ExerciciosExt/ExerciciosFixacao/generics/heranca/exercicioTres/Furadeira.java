package generics.heranca.exercicioTres;

public class Furadeira extends Ferramenta{

    public Furadeira(String nome, int horasUso) {
        super(nome, horasUso);
    }

    public String girar() {
        return "Furadeira girando";
    }
}
