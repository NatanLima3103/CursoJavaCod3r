package generics.classeGenerica.exercicioOito;

public class AvisoSms implements Aviso{

    private String telefone;

    public AvisoSms(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public String enviar() {
        return "SMS para " + telefone;
    }
}
