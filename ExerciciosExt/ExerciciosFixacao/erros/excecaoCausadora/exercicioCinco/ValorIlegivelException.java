package erros.excecaoCausadora.exercicioCinco;

public class ValorIlegivelException extends ConciliacaoException{

    private String valorRecebido;

    public ValorIlegivelException(String valorRecebido, Throwable causa) {
        super("Valor ilegivel: " + valorRecebido, causa);
        this.valorRecebido = valorRecebido;
    }

    public String getValorRecebido() {
        return valorRecebido;
    }
}
