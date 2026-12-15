package generics.metodos.exercicioCinco;

public class Casa extends Imovel{

    private boolean quintal;

    public Casa(String endereco, double valor, boolean quintal) {
        super(endereco, valor);
        this.quintal = quintal;
    }

    public boolean temQuintal() {
        return quintal;
    }
}
