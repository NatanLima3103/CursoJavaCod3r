package generics.comparable.exercicioDois;

public class Principal {

    public static void main(String[] args) {

        Livro l1 = new Livro("Java");
        Livro l2 = new Livro("Python");
        Livro l3 = new Livro("Java");

        System.out.println(l1.getTitulo() + " x " + l2.getTitulo() + ": " + l1.compareTo(l2));
        System.out.println(l2.getTitulo() + " x " + l1.getTitulo() + ": " + l2.compareTo(l1));
        System.out.println(l1.getTitulo() + " x " + l3.getTitulo() + ": " + l1.compareTo(l3));
    }
}
