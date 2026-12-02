package erros.personalizadas.exercicioQuatro;

public class LeituraInvalidaException extends RuntimeException{

    private String valorRecebido;

    public LeituraInvalidaException(String item, String valorRecebido, Throwable causa) {
        super("Item " + item + " com quantidade invalida: " + valorRecebido, causa);
        this.valorRecebido = valorRecebido;
    }

    public String getValorRecebido() {
        return valorRecebido;
    }

}
