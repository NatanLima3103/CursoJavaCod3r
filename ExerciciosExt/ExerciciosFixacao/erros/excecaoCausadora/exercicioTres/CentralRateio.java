package erros.excecaoCausadora.exercicioTres;

public class CentralRateio {

    static void ratear(String despesa, int valorTotal, int unidades) {
        System.out.println("Rateando " + despesa);

        try {
            int porUnidade = valorTotal / unidades;
            System.out.println("Cada unidade paga R$ " + porUnidade);
        } catch (ArithmeticException e) {
            throw new RateioInvalidoException("Rateio de " + despesa + " nao pode ser calculado", e);
        }
    }

    public static void main(String[] args) {
        try {
            ratear("Limpeza", 3600, 12);
        } catch (RateioInvalidoException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            ratear("Jardinagem", 1800, 0);
        } catch (RateioInvalidoException e) {
            System.out.println("Erro: " + e.getMessage());
            System.out.println("--- Stack trace ---");
            e.printStackTrace();
        }
        System.out.println("Rateio encerrado");
    }
}
