package erros.personalizadas.exercicioDez;

public class InspecaoAcabamento implements Inspecao{

    private int notaMinima;

    public InspecaoAcabamento(int notaMinima) {
        this.notaMinima = notaMinima;
    }

    @Override
    public void inspecionar(Peca peca) {
        if (peca.getNotaAcabamento() < notaMinima) {
            throw new AcabamentoRuimException(peca.getCodigo(), peca.getNotaAcabamento());
        }
    }
}
