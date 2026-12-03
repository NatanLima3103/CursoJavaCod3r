package erros.personalizadas.exercicioCinco;

public class ForaDoHorarioException extends PedidoInvalidoException{

    public ForaDoHorarioException(String prato, int hora){
        super("Prato " + prato + " indisponivel as " + hora + "h");
    }
}
