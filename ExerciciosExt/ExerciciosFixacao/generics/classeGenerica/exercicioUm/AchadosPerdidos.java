package generics.exercicioUm;

import stream.minmax.exercicioTres.Guitarra;

import java.io.OutputStream;

public class AchadosPerdidos {

    public static void main(String[] args) {

        Gaveta gavetaUm = new Gaveta();
        gavetaUm.guardar("Guarda-chuva");

        String objeto = (String) gavetaUm.retirar();
        System.out.println("Item da gaveta 1: " + objeto);
        System.out.println("Em maiusculas: " + objeto.toUpperCase());

        Gaveta gavetaDois = new Gaveta();
        gavetaDois.guardar(5);

        Integer quantidade = (Integer) gavetaDois.retirar();
        System.out.println("Chaves apos nova entrega: " + (quantidade + 1));

        Gaveta gavetaTres = new Gaveta();
        gavetaTres.guardar(10);

        try {
            String documento = (String) gavetaTres.retirar();
            System.out.println("Documento: " + documento);
        } catch (ClassCastException e) {
            System.out.println("Erro: o item da gaveta 3 nao e um texto");
        }

        System.out.println("Conferencia encerrada");
    }
}
