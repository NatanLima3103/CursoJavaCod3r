package generics.classeGenerica.exercicioNove;

public class Marina {

    public static void main(String[] args) {
        Pier pier = new Pier<>(2);

        try {
            pier.atracar(new Barco("Gaivota"));
            pier.atracar(new Barco("Albatroz"));
            pier.atracar(new Barco("Tubarao"));

            System.out.println("Atracados: " + pier.total());
        } catch (PierLotadoException e) {
            
        }
    }
}
