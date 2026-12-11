package generics.classeGenerica.exercicioNove;

public class Marina {

    public static void main(String[] args) {
        Pier<Barco> pier = new Pier<>(2);

        try {
            pier.atracar(new Barco("Gaivota"));
            System.out.println("Atracados: " + pier.total());
            pier.atracar(new Barco("Albatroz"));
            System.out.println("Atracados: " + pier.total());
            pier.atracar(new Barco("Tubarao"));
            System.out.println("Atracados: " + pier.total());
        } catch (PierLotadoException e) {
            System.out.println(e.getMessage() + " (vagas: " + e.getVagas() + ")");
        } finally {
            System.out.println("Conferencia feita");
        }

        System.out.println("Saiu: " + pier.liberar());
        System.out.println("Saiu: " + pier.liberar());

        try {
            pier.liberar();
        } catch (PierVazioException e) {
            System.out.println("Aviso: " + e.getMessage());
        }

        System.out.println("Marina fechada");
    }
}
