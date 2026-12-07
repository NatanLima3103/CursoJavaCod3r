package erros.blocoFinally.exercicioCinco;

public class BoletoVencidoException extends PagamentoInvalidoException{

    public BoletoVencidoException(String codigo, int dias) {
        super("Boleto " + codigo + " vencido ha " + dias + " dias");
    }
}
