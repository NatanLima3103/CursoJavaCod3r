package erros.trycatch.exercicioNove;

public class OabInvalidaException extends Exception{

    String mensagem;

    public OabInvalidaException(String mensagem) {
        super(mensagem);
    }
}
