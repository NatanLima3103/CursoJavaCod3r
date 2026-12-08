package erros.excecaoCausadora.exercicioCinco;

public class Transacao {

    private String codigo;
    private String valorBruto;
    private int parcelas;

    public Transacao(String codigo, String valorBruto, int parcelas) {
        this.codigo = codigo;
        this.valorBruto = valorBruto;
        this.parcelas = parcelas;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getValorBruto() {
        return valorBruto;
    }

    public int getParcelas() {
        return parcelas;
    }
}
