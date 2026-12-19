package generics.chaveValor.exercicioCinco;

public class ChaveNaoEncontradaException extends Exception{

    public ChaveNaoEncontradaException(Object chave) {
        super("Chave nao encontrada: " + chave);
    }
}
