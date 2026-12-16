package generics.chaveValor.exercicioUm;

public class GuardaVolumes {

    public static void main(String[] args) {
        Etiqueta<Integer, String> fichaMochila = new Etiqueta<>(15, "Mochila azul");

        Etiqueta<String, Double> armarioMala = new Etiqueta<>("A12", 23.5);

        System.out.println("Ficha " + fichaMochila.getChave() + ": " +
                fichaMochila.getValor());

        int proximaFicha = fichaMochila.getChave() + 1;

        System.out.println("Proxima ficha: " + proximaFicha);

        System.out.println(armarioMala);

        if (armarioMala.getValor() > 20) {
            System.out.println("Taxa de excesso: sim");
        } else {
            System.out.println("Taxa de excesso: nao");
        }
    }
}
