package erros.excecaoCausadora.exercicioDois;

public class LinhaInvalidaException extends Exception{

    public LinhaInvalidaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }

}
