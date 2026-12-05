package erros.personalizadas.exercicioDez;

public class InspecaoMedida implements Inspecao{

    private double padrao;

    public InspecaoMedida(double padrao) {
        this.padrao = padrao;
    }

    @Override
    public void inspecionar(Peca peca) {
        if (peca.getMedida() > padrao) {
            throw new MedidaForaDoPadraoException(peca, padrao);
        }
    }
}
