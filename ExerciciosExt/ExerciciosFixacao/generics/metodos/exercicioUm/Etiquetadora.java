package generics.metodos.exercicioUm;

public class Etiquetadora {

    public static <T> void etiquetar(String codigo, T conteudo) {
        System.out.println("[" + codigo + "] " + conteudo);
    }

    public static <T> T conferir(T item) {
        System.out.println("Conferido: " + item);
        return item;
    }
}
