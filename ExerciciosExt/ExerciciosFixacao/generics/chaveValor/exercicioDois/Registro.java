package generics.chaveValor.exercicioDois;

public class Registro<K, V> {

    private V valor;
    private K chave;

    public Registro(K chave, V valor) {
        this.chave = chave;
        this.valor = valor;
    }

    public K getChave() {
        return chave;
    }

    public V getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return chave + " = " + valor;
    }
}
