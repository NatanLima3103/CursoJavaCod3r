package generics.heranca.exercicioCinco;

import java.util.ArrayList;
import java.util.List;

public class Transportadora {

    public static double pesoDaFrota(List<Carga> cargas) {
        double peso = 0.0;

        for (Carga carga : cargas) {
            peso += carga.getPeso();
        }

        return peso;
    }

    public static void main(String[] args) {
        Compartimento<Carga> geral = new Compartimento<>(1000.0);

        System.out.println("Geral recebeu caixa: " + geral.carregar(new Carga("Caixa de livros", 300.0)));

        System.out.println("Geral recebeu vidro: " + geral.carregar(new CargaFragil("Vidro temperado", 500.0)));

        System.out.println("Geral recebeu sofa: " + geral.carregar(new Carga("Sofa", 400.0)));

        CompartimentoFragil fragil = new CompartimentoFragil(100.0);

        fragil.carregar(new CargaFragil("Tacas de cristal", 40.0));
        fragil.carregar(new CargaFragil("Espelho", 50.0));

        fragil.listarAvisos();

        List<Carga> frota = new ArrayList<>();

        frota.addAll(geral.getItens());
        frota.addAll(fragil.getItens());

        System.out.println("Peso da frota: " + pesoDaFrota(frota) + " kg");


    }
}
