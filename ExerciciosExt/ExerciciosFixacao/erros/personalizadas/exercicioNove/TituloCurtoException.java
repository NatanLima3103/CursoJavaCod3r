package erros.personalizadas.exercicioNove;

public class TituloCurtoException extends AnuncioRecusadoException{

    public TituloCurtoException(String titulo) {
        super("Titulo curto: " + titulo);
    }
}
