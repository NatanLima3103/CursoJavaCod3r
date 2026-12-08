package erros.excecaoCausadora.exercicioCinco;

public class ConciliacaoException extends RuntimeException{
    public ConciliacaoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
