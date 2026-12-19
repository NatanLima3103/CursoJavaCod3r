package generics.chaveValor.exercicioCinco;

public class ChaveDuplicadaException extends RuntimeException{

    public ChaveDuplicadaException(Object chave) {
        super("Chave ja cadastrada: " + chave);
    }
}
