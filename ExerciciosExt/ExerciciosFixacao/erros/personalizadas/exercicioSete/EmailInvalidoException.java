package erros.personalizadas.exercicioSete;

public class EmailInvalidoException extends CadastroInvalidoException{

    public EmailInvalidoException(String email) {
        super("Email invalido: " + email);
    }
}
