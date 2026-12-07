package erros.excecaoCausadora.exercicioQuatro;

public class ConsultaSaldoException extends RuntimeException{

    public ConsultaSaldoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
