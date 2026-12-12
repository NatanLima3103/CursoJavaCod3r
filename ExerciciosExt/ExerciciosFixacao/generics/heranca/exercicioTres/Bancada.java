package generics.heranca.exercicioTres;

public class Bancada<T extends Ferramenta> {

    private T ferramenta;

    public void colocar(T ferramenta) {
        this.ferramenta = ferramenta;
    }

    public T pegar() {
        return ferramenta;
    }

    public String status() {
        if (ferramenta.precisaRevisao()) {
            return ferramenta.getNome() + " - REVISAO";
        } else {
            return ferramenta.getNome() + " - OK";
        }
    }
}
