package generics.heranca.exercicioQuatro;

import java.util.ArrayList;
import java.util.List;

public class Embarque {

    public static double totalTarifas(List<Passageiro> lista) {
        double total = 0.0;

        for (Passageiro p : lista) {
            total += p.getTarifa();
        }
        return total;
    }

    public static void main(String[] args) {
        List<Passageiro> voo = new ArrayList<>();

        voo.add(new Passageiro("Ana", 500.0));
        voo.add(new PassageiroVip("Bruno", 1200.0));

        System.out.println("Total do voo: R$ " + totalTarifas(voo));

        List<PassageiroVip> salaVip = new ArrayList<>();

        salaVip.add(new PassageiroVip("Carla", 1500.0));
        salaVip.add(new PassageiroVip("Diego", 1800.0));

        for (PassageiroVip vip : salaVip) {
            System.out.println(vip.acessoSala());
        }

        List<Passageiro> embarqueVip = new ArrayList<>();

        embarqueVip.addAll(salaVip);

        System.out.println("Total VIP: R$ " + totalTarifas(embarqueVip));
    }
}
