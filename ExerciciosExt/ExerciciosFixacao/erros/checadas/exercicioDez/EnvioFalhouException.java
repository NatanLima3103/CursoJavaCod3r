package erros.checadas.exercicioDez;

public class EnvioFalhouException extends RuntimeException{

    public EnvioFalhouException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
