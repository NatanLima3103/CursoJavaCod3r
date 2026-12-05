package erros.personalizadas.exercicioNove;

public class PrecoInvalidoException extends AnuncioRecusadoException{

    public PrecoInvalidoException(double preco) {
        super("Preco invalido: " + preco);
    }
}
