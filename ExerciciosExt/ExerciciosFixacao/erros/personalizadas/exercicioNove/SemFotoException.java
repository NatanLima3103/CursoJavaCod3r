package erros.personalizadas.exercicioNove;

public class SemFotoException extends AnuncioRecusadoException{

    public SemFotoException() {
        super("Anuncio sem foto");
    }
}
