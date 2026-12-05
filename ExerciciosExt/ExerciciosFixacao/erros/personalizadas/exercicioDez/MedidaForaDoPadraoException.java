package erros.personalizadas.exercicioDez;

public class MedidaForaDoPadraoException extends PecaReprovadaException{

    private Peca peca;
    private double padrao;

    public MedidaForaDoPadraoException(Peca peca, double padrao) {
        super("Peca " + peca.getCodigo() + " com medida " + peca.getMedida() + " fora do padrao " + padrao);
        this.peca = peca;
        this.padrao = padrao;
    }

    public double getDesvio() {
        return peca.getMedida() - padrao;
    }
}
