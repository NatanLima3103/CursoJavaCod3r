package erros.personalizadas.exercicioSeis;

public class BagagemAcimaDoLimiteException extends RuntimeException{

    private Bagagem bagagem;
    private double limite;

    public BagagemAcimaDoLimiteException(Bagagem bagagem, double limite){
        super("Bagagem de " + bagagem.getPassageiro() + " com " + bagagem.getPeso() + " kg acima do limite de " + limite + " kg");
        this.bagagem = bagagem;
        this.limite = limite;
    }

    public Bagagem getBagagem() {
        return bagagem;
    }

    public double getExcesso(){
        return bagagem.getPeso() - limite;
    }

    public double calcularTaxa(){
        return getExcesso() * 25.0;
    }
}
