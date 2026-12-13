package generics.heranca.exercicioQuatro;

public class Passageiro {

    private String nome;
    private double tarifa;

    public Passageiro(String nome, double tarifa) {
        this.nome = nome;
        this.tarifa = tarifa;
    }

    public String getNome() {
        return nome;
    }

    public double getTarifa() {
        return tarifa;
    }
}
