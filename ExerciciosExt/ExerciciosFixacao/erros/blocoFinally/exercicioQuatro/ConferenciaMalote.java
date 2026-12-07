package erros.blocoFinally.exercicioQuatro;

public class ConferenciaMalote {

    static String conferir(String malote, double valor) {
        try {
            System.out.println("Abrindo " + malote);
            if (valor < 0) {
                throw new IllegalArgumentException("Valor negativo no " + malote);
            }
            return "OK";
        } finally {
            System.out.println("Malote selado");
            return "INDEFINIDO";
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Malote 1 ---");

        String resultadoUm = conferir("M-01", 500.0);

        System.out.println("Resultado A: " + resultadoUm);

        System.out.println("--- Malote 2 ---");

        String resultadoDois = conferir("M-02", -50.0);

        System.out.println("Resultado B: " + resultadoDois);

        System.out.println("Conferencia encerrada");
    }
}
