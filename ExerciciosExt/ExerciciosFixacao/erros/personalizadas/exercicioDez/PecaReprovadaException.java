package erros.personalizadas.exercicioDez;

public class PecaReprovadaException extends RuntimeException{

    public PecaReprovadaException(String mensagem) {
        super(mensagem);
    }
}
