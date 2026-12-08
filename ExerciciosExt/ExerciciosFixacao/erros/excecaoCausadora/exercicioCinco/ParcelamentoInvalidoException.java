package erros.excecaoCausadora.exercicioCinco;

public class ParcelamentoInvalidoException extends ConciliacaoException{

    public ParcelamentoInvalidoException(String codigo, Throwable causa) {
        super("Parcelamento invalido na transacao " + codigo, causa);
    }
}
