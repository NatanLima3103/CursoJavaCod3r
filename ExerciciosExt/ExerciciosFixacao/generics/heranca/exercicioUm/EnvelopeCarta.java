package generics.heranca.exercicioUm;

public class EnvelopeCarta extends Envelope<String>{

    public String previa() {
        return abrir().toUpperCase();
    }

}
