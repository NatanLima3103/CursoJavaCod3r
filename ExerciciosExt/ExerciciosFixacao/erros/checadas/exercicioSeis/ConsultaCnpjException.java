package erros.checadas.exercicioSeis;

public class ConsultaCnpjException extends RuntimeException{

    public ConsultaCnpjException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
