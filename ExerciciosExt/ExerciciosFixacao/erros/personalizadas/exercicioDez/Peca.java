package erros.personalizadas.exercicioDez;

public class Peca {

    private String codigo;
    private double medida;
    private int notaAcabamento;

    public Peca(String codigo, double medida, int notaAcabamento){
        this.codigo = codigo;
        this.medida = medida;
        this.notaAcabamento = notaAcabamento;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getMedida() {
        return medida;
    }

    public int getNotaAcabamento() {
        return notaAcabamento;
    }
}
