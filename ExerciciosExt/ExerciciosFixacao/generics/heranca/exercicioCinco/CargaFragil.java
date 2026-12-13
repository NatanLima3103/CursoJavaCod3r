package generics.heranca.exercicioCinco;

public class CargaFragil extends Carga{

    public CargaFragil(String descricao, double peso) {
        super(descricao, peso);
    }

    public String aviso() {
        return getDescricao() + " - MANUSEAR COM CUIDADO";
    }
}
