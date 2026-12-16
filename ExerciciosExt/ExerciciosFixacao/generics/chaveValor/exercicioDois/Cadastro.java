package generics.chaveValor.exercicioDois;

import java.util.ArrayList;
import java.util.List;

public class Cadastro<K, V> {

    private List<Registro<K, V>> registros = new ArrayList<>();

    public void adicionar(K chave, V valor) {
        registros.add(new Registro<>(chave, valor));
    }

    public V buscar(K chave) {
        for (Registro<K, V> registro : registros) {
            if (registro.getChave().equals(chave)) {
                return registro.getValor();
            }
        }
        return null;
    }

    public int total() {
        return registros.size();
    }

    public void listar() {
        for (Registro<K, V> registro : registros) {
            System.out.println(registro);
        }
    }

}
