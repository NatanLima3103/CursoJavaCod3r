package generics.classeGenerica.exercicioDois;

public class RecepcaoHotel {

    public static void main(String[] args) {
        Cofre<String> cofreDocumento = new Cofre<>();
        cofreDocumento.guardar("Passaporte");
        String documento = cofreDocumento.abrir();
        System.out.println("Cofre 101: " + documento);
        System.out.println("Letras: " + documento.length());

        Cofre<Double> cofreDinheiro = new Cofre<>();
        cofreDinheiro.guardar(350.0);
        Double valor = cofreDinheiro.abrir();
        System.out.println("Cofre 102: R$ " + valor);
        System.out.println("Com taxa: R$ " + (valor + 15.0));

        Cofre<Integer> cofreChaves = new Cofre<>();
        cofreChaves.guardar(2);
        Integer chaves = cofreChaves.abrir();
        System.out.println("Cofre 103: " + chaves + " chaves");

        System.out.println("Cofres conferidos");
    }
}
