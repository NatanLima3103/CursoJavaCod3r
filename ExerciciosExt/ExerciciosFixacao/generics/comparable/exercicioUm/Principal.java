package generics.comparable.exercicioUm;

public class Principal {

    public static void main(String[] args) {
        Corredor ana = new Corredor("Ana", 620);
        Corredor bruno = new Corredor("Bruno", 580);
        Corredor carla = new Corredor("Carla", 620);

        System.out.println(ana.getNome() + " x " + bruno.getNome() + ": " + ana.compareTo(bruno));
        System.out.println(bruno.getNome() + " x " + ana.getNome() + ": " + bruno.compareTo(ana));
        System.out.println(ana.getNome() + " x " + carla.getNome() + ": " + ana.compareTo(carla));
    }
}
