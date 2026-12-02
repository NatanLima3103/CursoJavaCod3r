package erros.personalizadas.exercicioDois;

public class FranquiaExcedidaException extends Exception{
    private double excedente;

    public FranquiaExcedidaException(String linha, double franquia, double consumo) {
        super("Linha " + linha + " passou da franquia de " + franquia + " GB");
        this.excedente = consumo - franquia;
    }

    public double getExcedente() {
        return excedente;
    }
}
