package generics.classeGenerica.exercicioSeis;

public class Lavanderia {

    public static void main(String[] args) {
        Cesto<Roupa> cestoClaras = new Cesto<>(2);

        System.out.println("Camisa: " + cestoClaras.colocar(new Roupa("Camisa", "branca")));
        System.out.println("Toalha: " + cestoClaras.colocar(new Roupa("Toalha", "bege")));
        System.out.println("Meia: " + cestoClaras.colocar(new Roupa("Meia", "branca")));

        System.out.println("No cesto: " + cestoClaras.total());

        Roupa lavando = cestoClaras.retirarPrimeira();

        System.out.println("Lavando: " + lavando);

        System.out.println("No cesto: " + cestoClaras.total());

        Cesto<String> produtos = new Cesto<>(1);

        produtos.colocar("Sabao");

        System.out.println("Usando: " + produtos.retirarPrimeira());
        System.out.println("Usando: " + produtos.retirarPrimeira());

        System.out.println("Lavanderia fechada");
    }

}
