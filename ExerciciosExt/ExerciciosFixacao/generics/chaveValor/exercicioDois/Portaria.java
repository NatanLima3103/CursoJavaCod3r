package generics.chaveValor.exercicioDois;

public class Portaria {

    public static void main(String[] args) {

        Cadastro<Integer, String> moradores = new Cadastro<>();

        moradores.adicionar(101, "Carla");
        moradores.adicionar(102, "Joao");
        moradores.adicionar(203, "Marcos");

        Cadastro<String, Integer> vagas = new Cadastro<>();

        vagas.adicionar("ABC1D23", 7);
        vagas.adicionar("XYZ9K87", 12);

        System.out.println("Moradores cadastrados: " + moradores.total());

        moradores.listar();

        System.out.println("Apto 102: " + moradores.buscar(102));
        System.out.println("Apto 305: " + moradores.buscar(305));

        System.out.println("Vaga do ABC1D23: " + vagas.buscar("ABC1D23"));

        int vagaAoLado = vagas.buscar("XYZ9K87") + 1;

        System.out.println("Vaga ao lado: " + vagaAoLado);
    }
}
