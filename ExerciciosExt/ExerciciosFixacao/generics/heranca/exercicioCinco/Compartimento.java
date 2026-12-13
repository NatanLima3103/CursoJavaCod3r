package generics.heranca.exercicioCinco;

import java.util.ArrayList;
import java.util.List;

public class Compartimento<T extends Carga> {

    private List<T> itens = new ArrayList<>();
    private double limitePeso;

    public Compartimento(double limitePeso) {
        this.limitePeso = limitePeso;
    }

    public double pesoTotal() {
        double total = 0.0;

        for (T carga : itens) {
            total += carga.getPeso();
        }

        return total;
    }

    public boolean carregar(T carga) {
        if (pesoTotal() + carga.getPeso() <= limitePeso) {
            itens.add(carga);
            return true;
        } else {
            return false;
        }
    }

    public List<T> getItens() {
        return itens;
    }

}
