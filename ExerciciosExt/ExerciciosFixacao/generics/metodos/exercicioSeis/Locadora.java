package generics.metodos.exercicioSeis;

import java.util.ArrayList;
import java.util.List;

public class Locadora {

    public static void main(String[] args) {
        List<Bicicleta> bicicletas = new ArrayList<>();

        bicicletas.add(new Bicicleta("B1", "Urbana", 30.0));
        bicicletas.add(new Bicicleta("B2", "Mountain", 45.0));

        List<Patinete> patinetes = new ArrayList<>();

        patinetes.add(new Patinete("P1", 80, 25.0));
        patinetes.add(new Patinete("P2", 55, 20.0));

        try {
            Bicicleta bike = Catalogo.buscar(bicicletas, "B2");
            System.out.println("Bicicleta encontrada: " + bike.getModelo());

            Patinete pat = Catalogo.buscar(patinetes, "P1");
            System.out.println("Patinete encontrado: bateria " + pat.getBateria() +
                    "%");

            Patinete fantasma = Catalogo.buscar(patinetes, "P9");
            System.out.println("Nao deveria aparecer");
        } catch (ItemNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
            System.out.println("Codigo procurado: " + e.getCodigo());
        }

        System.out.println("Bicicletas por 3 dias: " + Catalogo.custoTotal(bicicletas, 3));
        System.out.println("Patinetes por 2 dias: " + Catalogo.custoTotal(patinetes, 2));
    }
}
