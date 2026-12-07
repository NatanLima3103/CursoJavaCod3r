package erros.blocoFinally.exercicioCinco;

public class ValorIncompativelException extends PagamentoInvalidoException{

    private double diferenca;

    public ValorIncompativelException(String codigo, double devido, double pago) {
        super("Valor divergente no " + codigo);
        this.diferenca = devido - pago;
    }

    public double getDiferenca() {
        return diferenca;
    }
}
