package generics.classeGenerica.exercicioNove;

public class PierLotadoException extends Exception {

    private int vagas;

    public PierLotadoException(String mensagem, int vagas) {
        super(mensagem);
        this.vagas = vagas;
    }

    public int getVagas() {
        return vagas;
    }
}
