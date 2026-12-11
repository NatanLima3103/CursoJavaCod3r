package generics.heranca.exercicioUm;

public class EnvelopeValor extends Envelope<Double> {

    public double comSeguro() {
        return abrir() + 15.0;
    }

}
