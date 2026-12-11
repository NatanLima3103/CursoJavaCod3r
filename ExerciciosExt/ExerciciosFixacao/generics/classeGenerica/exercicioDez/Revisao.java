package generics.classeGenerica.exercicioDez;

public class Revisao implements Servico{

    private String placa;

    public Revisao(String placa) {
        this.placa = placa;
    }

    @Override
    public String descrever() {
        return "Revisao do " + placa;
    }

    @Override
    public double getValor() {
        return 150.0;
    }
}
