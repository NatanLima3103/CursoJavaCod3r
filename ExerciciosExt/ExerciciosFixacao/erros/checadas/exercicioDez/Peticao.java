package erros.checadas.exercicioDez;

public class Peticao {

    private String numero;
    private int paginas;
    private boolean assinada;

    public Peticao(String numero, int paginas, boolean assinada) {
        this.numero = numero;
        this.paginas = paginas;
        this.assinada = assinada;
    }

    public String getNumero() {
        return numero;
    }

    public int getPaginas(){
        return paginas;
    }

    public boolean isAssinada() {
        return assinada;
    }
}
