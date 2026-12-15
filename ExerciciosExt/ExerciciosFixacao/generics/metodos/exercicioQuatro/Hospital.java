package generics.metodos.exercicioQuatro;

import java.util.ArrayList;
import java.util.List;

public class Hospital {

    public static void main(String[] args) {
        List<String> manha = new ArrayList<>();

        manha.add("Dra. Lia");
        manha.add("Dr. Caio");

        List<String> tarde = new ArrayList<>();

        tarde.add("Dr. Caio");
        tarde.add("Dra. Rute");

        List<String> plataoDia = Colecoes.juntar(manha, tarde);

        System.out.println("Plantao do dia: " + plataoDia);

        System.out.println("Turnos do Dr. Caio: " +
                Colecoes.contar(plataoDia, "Dr. Caio"));

        System.out.println("Manha continua com: " + manha.size() + " medicos");

        List<Integer> salasUti = Colecoes.repetir(7, 3);
        System.out.println("Salas da UTI: " + salasUti);

        List<Integer> salasExtra = new ArrayList<>();
        salasExtra.add(9);

        List<Integer> todasSalas = Colecoes.juntar(salasUti, salasExtra);

        System.out.println("Todas as salas: " + todasSalas);

        System.out.println("Vezes da sala 7: " +
                Colecoes.contar(todasSalas, 7));
    }
}
