package generics.heranca.exercicioDois;

public class GuardaVolume<T> {

    private T volume;

    public void depositar(T volume) {
        this.volume = volume;
    }

    public T retirar() {
        return volume;
    }
}
