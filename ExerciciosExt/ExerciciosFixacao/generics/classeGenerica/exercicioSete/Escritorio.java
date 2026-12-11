package generics.classeGenerica.exercicioSete;

public class Escritorio {

    public static void main(String[] args) {
        Bandeja<Documento> entrada = new Bandeja<>("Entrada");
        Bandeja<Documento> assinados = new Bandeja<>("Assinados");

        entrada.adicionar(new Documento("D-01", "Contrato"));
        entrada.adicionar(new Documento("D-02", "Procuracao"));

        entrada.moverPrimeiroPara(assinados);
        entrada.listar();
        assinados.listar();

        entrada.moverPrimeiroPara(assinados);
        entrada.moverPrimeiroPara(assinados);

        System.out.println("Total assinados: " + assinados.total());

        Bandeja<String> recados = new Bandeja<>("Recados");
        recados.adicionar("Ligar para o banco");
        recados.listar();

        System.out.println("Expediente encerrado");
    }
}
