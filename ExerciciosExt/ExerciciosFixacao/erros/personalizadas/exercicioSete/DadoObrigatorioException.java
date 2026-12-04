package erros.personalizadas.exercicioSete;

public class DadoObrigatorioException extends RuntimeException{

    public DadoObrigatorioException(String campo) {
        super("Campo obrigatorio ausente: " + campo);
    }

}
