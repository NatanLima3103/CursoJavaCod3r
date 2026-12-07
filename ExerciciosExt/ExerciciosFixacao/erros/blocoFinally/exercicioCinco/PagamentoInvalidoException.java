package erros.blocoFinally.exercicioCinco;

public class PagamentoInvalidoException extends RuntimeException{

    public PagamentoInvalidoException(String mensagem) {
        super(mensagem);
    }
}
