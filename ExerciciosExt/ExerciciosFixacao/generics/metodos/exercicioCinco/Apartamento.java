package generics.metodos.exercicioCinco;

public class Apartamento extends Imovel{

    private int andar;

    public Apartamento(String endereco, double valor, int andar) {
        super(endereco, valor);
        this.andar = andar;
    }

    public int getAndar() {
        return andar;
    }
}
