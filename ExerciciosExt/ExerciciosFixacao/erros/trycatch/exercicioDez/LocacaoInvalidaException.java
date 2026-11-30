package erros.trycatch.exercicioDez;

public class LocacaoInvalidaException extends Exception{

    String mensagem;

    public LocacaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}
