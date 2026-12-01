package erros.personalizadas.exercicioUm;

public class LotacaoExcedidaException extends RuntimeException{

    public LotacaoExcedidaException(String sessao, int disponiveis, int solicitados) {
        super("Sessao " + sessao + ": restam " + disponiveis + " lugares, pedido de " + solicitados);
    }
}
