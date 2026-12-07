package erros.excecaoCausadora.exercicioUm;

public class RecargaInvalidaException extends RuntimeException{

    public RecargaInvalidaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
