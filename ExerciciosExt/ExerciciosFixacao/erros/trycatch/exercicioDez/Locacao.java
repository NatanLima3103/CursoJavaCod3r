package erros.trycatch.exercicioDez;

public class Locacao {

    private String placa;
    private int dias;
    private double valorDiaria;

    public Locacao(String placa, int dias, double valorDiaria){
        this.placa = placa;
        this.dias = dias;
        this.valorDiaria = valorDiaria;
    }

    public String getPlaca(){
        return placa;
    }

    public int getDias(){
        return dias;
    }

    public double getValorDiaria(){
        return valorDiaria;
    }
}
