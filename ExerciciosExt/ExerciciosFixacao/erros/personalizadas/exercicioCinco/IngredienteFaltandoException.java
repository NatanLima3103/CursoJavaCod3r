package erros.personalizadas.exercicioCinco;

public class IngredienteFaltandoException extends PedidoInvalidoException{

    private String ingrediente;

    public IngredienteFaltandoException(String prato, String ingrediente) {
        super("Prato " + prato + " sem " + ingrediente + " no estoque");
        this.ingrediente = ingrediente;
    }

    public String getIngrediente() {
        return ingrediente;
    }
}
