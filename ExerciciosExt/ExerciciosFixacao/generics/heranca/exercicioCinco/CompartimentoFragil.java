package generics.heranca.exercicioCinco;

public class CompartimentoFragil extends Compartimento<CargaFragil>{

    public CompartimentoFragil(double limitePeso) {
        super(limitePeso);
    }

    public void listarAvisos() {
        for (CargaFragil carga : getItens()) {
            System.out.println(carga.aviso());
        }
    }
}
