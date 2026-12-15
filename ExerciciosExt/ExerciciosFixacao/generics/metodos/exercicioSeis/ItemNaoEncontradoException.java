package generics.metodos.exercicioSeis;

public class ItemNaoEncontradoException extends Exception{

    private String codigo;

    public ItemNaoEncontradoException(String codigo) {
        super("Item nao encontrado: " + codigo);
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }
}
