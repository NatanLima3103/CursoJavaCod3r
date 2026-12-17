package generics.chaveValor.exercicioQuatro;

public class Viagem {

    public static void main(String[] args) {

        Planilha<String, Double> gastos = new Planilha<>();

        gastos.colocar("Hotel", 450.0);
        gastos.colocar("Combustivel", 180.0);
        gastos.colocar("Comida", 220.5);
        gastos.colocar("Combustivel", 260.0);

        gastos.listar();

        System.out.println("Total gasto: " + gastos.somar());
        System.out.println("Maior gasto: " + gastos.chaveDoMaior());

        Planilha<Integer, Integer> km = new Planilha<>();

        km.colocar(1, 320);
        km.colocar(2, 150);
        km.colocar(3, 410);

        System.out.println("Km total: " + km.somar());

        System.out.println("Dia que mais rodou: " + km.chaveDoMaior());

        Planilha<String, Double> vazia = new Planilha<>();

        System.out.println("Maior na vazia: " + vazia.chaveDoMaior());
    }
}
