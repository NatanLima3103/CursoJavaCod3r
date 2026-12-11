package generics.heranca.exercicioUm;

public class Agencia {

    public static void main(String[] args) {
        EnvelopeCarta carta = new EnvelopeCarta();

        carta.lacrar("feliz aniversario");

        System.out.println("Carta: " + carta.abrir());

        System.out.println("Previa: " + carta.previa());

        EnvelopeValor valor = new EnvelopeValor();

        valor.lacrar(200.0);

        System.out.println("Valor declarado: R$ " + valor.abrir());

        System.out.println("Com seguro: R$ " + valor.comSeguro());
    }
}
