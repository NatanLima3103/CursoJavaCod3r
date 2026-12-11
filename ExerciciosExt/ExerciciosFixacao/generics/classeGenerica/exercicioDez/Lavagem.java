package generics.classeGenerica.exercicioDez;

public class Lavagem implements Servico{

    private String placa;

    public Lavagem(String placa) {
        this.placa = placa;
    }

    @Override
    public String descrever() {
        return "Lavagem do " + placa;
    }

    @Override
    public double getValor() {
        return 30.0;
    }
}
