package erros.excecaoCausadora.exercicioQuatro;

public class FalhaDeAcessoException extends RuntimeException{

    public FalhaDeAcessoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
