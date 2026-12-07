package erros.blocoFinally.exercicioCinco;

public class Boleto {

    private String codigo;
    private double valorDevido;
    private double valorPago;
    private int diasAtraso;

    public Boleto(String codigo, double valorDevido, double valorPago, int diasAtraso) {
        this.codigo = codigo;
        this.valorDevido = valorDevido;
        this.valorPago = valorPago;
        this.diasAtraso = diasAtraso;
    }

    public String getCodigo(){
        return codigo;
    }

    public double getValorDevido() {
        return valorDevido;
    }

    public double getValorPago() {
        return valorPago;
    }

    public int getDiasAtraso() {
        return diasAtraso;
    }
}
