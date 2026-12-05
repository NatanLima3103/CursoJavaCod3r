package erros.personalizadas.exercicioDez;

public class AcabamentoRuimException extends PecaReprovadaException{

    public AcabamentoRuimException(String codigo, int nota) {
        super("Peca " + codigo + " com acabamento nota " + nota);
    }
}
