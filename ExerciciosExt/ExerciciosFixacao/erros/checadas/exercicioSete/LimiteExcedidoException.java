package erros.checadas.exercicioSete;

public class LimiteExcedidoException extends RuntimeException{
    public LimiteExcedidoException(String mensagem) {
        super(mensagem);
    }
}
