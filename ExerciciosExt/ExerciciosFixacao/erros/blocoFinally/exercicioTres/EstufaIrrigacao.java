package erros.blocoFinally.exercicioTres;

public class EstufaIrrigacao {

    static void irrigar(String setor, double litros, int minutos) throws VazaoInvalidaException {
        try {
            System.out.println("Bomba ligada no setor " + setor);

            if (minutos <= 0) {
                throw new VazaoInvalidaException("Tempo invalido no setor " + setor);
            }

            double vazao = litros / minutos;

            System.out.println("Vazao: " + vazao + " L/min");
        } finally {
            System.out.println("Bomba desligada");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Setor Norte ===");

        try {
            irrigar("Norte", 100.0, 5);
        } catch (VazaoInvalidaException e) {
            System.out.println("Falha -> " + e.getMessage());
        }

        System.out.println("=== Setor Sul ===");
        try {
            irrigar("Sul", 80.0, 0);
        } catch (VazaoInvalidaException e) {
            System.out.println("Falha -> " + e.getMessage());
        }

        System.out.println("Ciclo encerrado");
    }
}
