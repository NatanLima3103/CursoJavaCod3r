package generics.comparable.exercicioTres;

public class Principal {

    public static void main(String[] args) {

        Jogador lia = new Jogador("Lia", 900);
        Jogador davi = new Jogador("Davi", 1200);
        Jogador rui = new Jogador("Rui", 900);

        System.out.println(lia.getNome() + " x " + davi.getNome() + ": " + lia.compareTo(davi));
        System.out.println(davi.getNome() + " x " + lia.getNome() + ": " + davi.compareTo(lia));
        System.out.println(lia.getNome() + " x " + rui.getNome() + ": " + lia.compareTo(rui));
    }
}
