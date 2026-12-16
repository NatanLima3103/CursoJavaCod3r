package generics.chaveValor.exercicioTres;

import java.util.ArrayList;
import java.util.List;

public class Tabela<K, V> {

    private List<Item<K, V>> itens = new ArrayList<>();

    public void colocar(K chave, V valor) {

        for (Item<K, V> item : itens) {
            if (item.getChave().equals(chave)) {
                item.setValor(valor);
                return;
            }
        }
        itens.add(new Item<>(chave, valor));
    }

    public V buscar(K chave) {
        for (Item<K, V> item : itens) {
            if (item.getChave().equals(chave)) {
                return item.getValor();
            }
        }
        return null;
    }

    public boolean contem(K chave) {
        for (Item<K, V> item : itens) {
            if (item.getChave().equals(chave)) {
                return true;
            }
        }
        return false;
    }

    public boolean remover(K chave) {
        for (int i = 0; i < itens.size(); i++) {
            if (itens.get(i).getChave().equals(chave)) {
                itens.remove(i);
                return true;
            }
        }
        return false;
    }

    public int total() {
        return itens.size();
    }

    public void listar() {
        for (Item<K, V> item : itens) {
            System.out.println(item);
        }
    }
}
