package erros.personalizadas.exercicioSete;

public class CpfInvalidoException extends CadastroInvalidoException{

    public CpfInvalidoException(String cpf) {
        super("CPF invalido: " + cpf);
    }
}