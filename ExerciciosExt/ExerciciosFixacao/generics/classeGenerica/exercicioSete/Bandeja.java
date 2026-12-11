package generics.classeGenerica.exercicioSete;

import java.util.ArrayList;
import java.util.List;

public class Bandeja <T> {

    private String nome;
    private List<T> itens = new ArrayList<>();

    public Bandeja(String nome) {
        this.nome = nome;
    }

    public void adicionar(T item) {
        itens.add(item);
    }

    public int total() {
        return itens.size();
    }

    public void listar() {
        System.out.println(nome + ":");

         for (T item : itens) {
             System.out.println("- " + item);
         }
    }

    public void moverPrimeiroPara(Bandeja<T> destino) {
        if (itens.isEmpty()) {
            System.out.println(nome + " vazia");
        } else {
            T item = itens.remove(0);
            destino.adicionar(item);
        }
    }
}
