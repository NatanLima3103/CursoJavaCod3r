package generics.chaveValor.exercicioCinco;

import java.util.ArrayList;
import java.util.List;

public class Caderno <K, V>{
    private List<Par<K, V>> pares = new ArrayList<>();

    public boolean contem(K chave) {
        for (Par<K, V> par : pares) {
            if (par.getChave().equals(chave)) {
                return true;
            }
        }
        return false;
    }

    public void cadastrar(K chave, V valor) {
        if (contem(chave)) {
            throw new ChaveDuplicadaException(chave);
        }
        pares.add(new Par<>(chave, valor));
    }

    public V buscar(K chave) throws ChaveNaoEncontradaException{
        for (Par<K, V> par : pares) {
            if (chave.equals(par.getChave())) {
                return par.getValor();
            }
        }
        throw new ChaveNaoEncontradaException(chave);
    }

    public int total() {
        return pares.size();
    }
}
