package generics.metodos.exercicioCinco;

import java.util.ArrayList;
import java.util.List;

public class Imobiliaria {

    public static void main(String[] args) {
        List<Apartamento> apartamentos = new ArrayList<>();

        apartamentos.add(new Apartamento("Rua A, 100", 350000.0, 3));
        apartamentos.add(new Apartamento("Rua B, 200", 520000.0, 12));
        apartamentos.add(new Apartamento("Rua C, 300", 410000.0, 7));

        List<Casa> casas = new ArrayList<>();

        casas.add(new Casa("Rua D, 10", 600000.0, true));
        casas.add(new Casa("Rua E, 20", 480000.0, false));

        Apartamento aptoTop = Avaliador.maisCaro(apartamentos);

        System.out.println("Apartamento mais caro: " + aptoTop.getEndereco() +
                " (andar " + aptoTop.getAndar() + ")");

        Casa casaTop = Avaliador.maisCaro(casas);

        System.out.println("Casa mais cara: " + casaTop.getEndereco() +
                " - quintal: " + casaTop.temQuintal());

        System.out.println("Total em apartamentos: " +
                Avaliador.somaValores(apartamentos));

        System.out.println("Total em casas: " +
                Avaliador.somaValores(casas));

        List<Casa> semCasas = new ArrayList<>();

        System.out.println("Mais cara sem casas: " +
                Avaliador.maisCaro(semCasas));
    }
}
