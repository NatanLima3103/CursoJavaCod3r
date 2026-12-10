package generics.classeGenerica.exercicioCinco;

public class Radio {

    public static void main(String[] args) {
        Programacao<Musica> manha = new Programacao<>();

        manha.adicionar(new Musica("Vento Sul", "Banda Norte"));
        manha.adicionar(new Musica("Rua Nova", "Lia Costa"));

        System.out.println("PROGRAMACAO DA MANHA");
        manha.listar();

        Musica encerramento = manha.ultimo();

        System.out.println("Encerra com: " + encerramento);

        Programacao<String> avisos = new Programacao<>();

        avisos.adicionar("Transito livre");
        avisos.adicionar("Chuva a tarde");

        System.out.println("AVISOS");
        avisos.listar();

        Programacao<Integer> sorteios = new Programacao<>();
        System.out.println("Sorteio: " + sorteios.ultimo());

        System.out.println("Radio no ar");
    }
}
