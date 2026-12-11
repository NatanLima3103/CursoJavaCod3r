package generics.classeGenerica.exercicioDez;

public class AgendaCheiaException extends Exception {

    private int capacidade;

    public AgendaCheiaException(String mensagem, int capacidade) {
        super(mensagem);
        this.capacidade = capacidade;
    }

    public int getCapacidade() {
        return capacidade;
    }
}
