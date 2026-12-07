package erros.excecaoCausadora.exercicioTres;

public class RateioInvalidoException extends RuntimeException{

    public RateioInvalidoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }

    public RateioInvalidoException(String mensagem) {
        super(mensagem);
    }
}
