package erros.personalizadas.exercicioSeis;

public class Bagagem {

    private String passageiro;
    private double peso;

    public Bagagem(String passageiro, double peso) {
        this.passageiro = passageiro;
        this.peso = peso;
    }

    public String getPassageiro(){
        return passageiro;
    }

    public double getPeso() {
        return peso;
    }
}
