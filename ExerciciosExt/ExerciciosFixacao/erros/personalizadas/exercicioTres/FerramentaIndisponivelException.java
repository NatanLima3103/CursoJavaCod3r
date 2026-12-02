package erros.personalizadas.exercicioTres;

public class FerramentaIndisponivelException extends RuntimeException{

    private String motivo;

    public FerramentaIndisponivelException(String ferramenta) {
        this(ferramenta, "motivo nao informado");
    }

    public FerramentaIndisponivelException(String ferramenta, String motivo){
        super("Ferramenta " + ferramenta + " indisponivel: " + motivo);
        this.motivo = motivo;
    }

    public String getMotivo(){
        return motivo;
    }
}
