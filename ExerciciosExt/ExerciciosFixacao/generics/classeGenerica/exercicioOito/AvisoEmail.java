package generics.classeGenerica.exercicioOito;

public class AvisoEmail implements Aviso{

    private String email;

    public AvisoEmail(String email) {
        this.email = email;
    }

    @Override
    public String enviar() {
        return "Email para " + email;
    }
}
