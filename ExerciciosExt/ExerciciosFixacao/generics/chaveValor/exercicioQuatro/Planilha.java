package generics.chaveValor.exercicioQuatro;

import arrays.Foreach;

import java.util.ArrayList;
import java.util.List;

public class Planilha<K, V extends Number>  {

    private List<Entrada<K, V>> entradas = new ArrayList<>();

    public void colocar(K chave, V valor) {
        for (Entrada<K, V> entrada : entradas) {
            if (entrada.getChave().equals(chave)) {
                entrada.setValor(valor);
                return;
            }
        }
        entradas.add(new Entrada<>(chave, valor));
    }

    public double somar() {
        double soma = 0;
        for (Entrada<K, V> entrada : entradas) {
            soma += entrada.getValor().doubleValue();
        }
        return soma;
    }

    public K chaveDoMaior() {
        if (entradas.isEmpty()) {
            return null;
        }
        Entrada<K, V> maior = entradas.get(0);
        for (Entrada<K, V> entrada : entradas) {
            if (entrada.getValor().doubleValue() > maior.getValor().doubleValue()) {
                maior = entrada;
            }
        }
        return maior.getChave();
    }

    public void listar() {
        for (Entrada<K, V> entrada : entradas) {
            System.out.println(entrada);
        }
    }
}
