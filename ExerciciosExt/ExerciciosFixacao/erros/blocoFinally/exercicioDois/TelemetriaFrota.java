package erros.blocoFinally.exercicioDois;

public class TelemetriaFrota {

    static int lerVelocidade(String leitura) {
        try {
            int velocidade = Integer.parseInt(leitura);
            System.out.println("Leitura valida: " + velocidade);
            return velocidade;
        } catch (NumberFormatException e) {
            System.out.println("Leitura corrompida -> " + leitura);
            return -1;
        } finally {
            System.out.println("Sensor desligado");
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Onibus 1 ---");

        int velocidadeUm = lerVelocidade("80");

        System.out.println("Retorno A: " + velocidadeUm);

        System.out.println("--- Onibus 2 ---");

        int velocidadeDois = lerVelocidade("oitenta");

        System.out.println("Retorno B: " + velocidadeDois);
    }
}
