package generics.chaveValor.exercicioCinco;

public class Restaurante {

    public static void main(String[] args) {
        Caderno<Integer, String> mesas = new Caderno<>();

        mesas.cadastrar(4, "Ana");
        mesas.cadastrar(7, "Bruno");
        mesas.cadastrar(12, "Carla");

        System.out.println("Reservas: " + mesas.total());

        try {
            mesas.cadastrar(7, "Diego");
            System.out.println("Nao deveria aparecer");
        } catch (ChaveDuplicadaException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("Mesa 12: " + mesas.buscar(12));
            System.out.println("Mesa 9: " + mesas.buscar(9));
            System.out.println("Nao deveria aparecer");
        } catch (ChaveNaoEncontradaException e) {
            System.out.println(e.getMessage());
        }

        Caderno<String, Double> cupons = new Caderno<>();
        cupons.cadastrar("NATAL10", 10.0);
        cupons.cadastrar("VIP25", 25.0);

        try {
            double desconto = cupons.buscar("VIP25");
            System.out.println("Desconto VIP25: " + desconto + "%");
            cupons.buscar("FAKE5");
        } catch (ChaveNaoEncontradaException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Reservas no final: " + mesas.total());
    }
}
