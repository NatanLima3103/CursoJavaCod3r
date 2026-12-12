package generics.heranca.exercicioDois;

public class Mala {

    private String dono;
    private double peso;

    public Mala(String dono, double peso) {
        this.dono = dono;
        this.peso = peso;
    }

    @Override
    public String toString() {
        return "Mala de " + dono + " (" + peso + " kg)";
    }
}
