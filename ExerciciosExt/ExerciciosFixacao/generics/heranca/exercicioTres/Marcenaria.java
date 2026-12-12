package generics.heranca.exercicioTres;

public class Marcenaria {

    public static void main(String[] args) {
        Bancada<Furadeira> bancadaUm = new Bancada<>();

        bancadaUm.colocar(new Furadeira("Furadeira Bosch", 40));

        System.out.println(bancadaUm.status());

        System.out.println(bancadaUm.pegar().girar());

        Bancada<Serra> bancadaDois = new Bancada<>();

        bancadaDois.colocar(new Serra("Serra Makita", 150));

        System.out.println(bancadaDois.status());

        System.out.println(bancadaDois.pegar().cortar());


    }
}
