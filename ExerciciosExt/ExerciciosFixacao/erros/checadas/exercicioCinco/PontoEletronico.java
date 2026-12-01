package erros.checadas.exercicioCinco;

public class PontoEletronico {

    static void registrar(String matricula, String hora) throws RelogioDessincronizadoException{
        int h = Integer.parseInt(hora);

        if (h < 0 || h > 23) {
            throw new RelogioDessincronizadoException("Hora fora da faixa: " + h);
        }

        System.out.println("Ponto registrado: " + matricula + " as " + h + "h");
    }

    static void registrarSemRelogio(String matricula, String hora) {
        int h = Integer.parseInt(hora);

        System.out.println("Ponto registrado sem relogio: " + matricula + " as " + h + "h");
    }

    public static void main(String[] args) {
        try {
            registrar("M100", "8");
        } catch (Exception e) {
            System.out.println("Falha: " + e.getMessage());
        }

        try {
            registrar("M200", "abc");
        } catch (Exception e) {
            System.out.println("Falha: " + e.getMessage());
        }

        try {
            registrar("M300", "99");
        } catch (Exception e) {
            System.out.println("Falha: " + e.getMessage());
        }

        try {
            registrarSemRelogio("M400", "xyz");
        } catch (Exception e) {
            System.out.println("Falha: " + e.getMessage());
        }

        System.out.println("=== FECHAMENTO DO DIA ===");
    }
}
