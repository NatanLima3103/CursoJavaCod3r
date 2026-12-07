package erros.excecaoCausadora.exercicioQuatro;

public class CentralBeneficio {

    static int lerDoBanco(String registro) {
        return Integer.parseInt(registro);
    }

    static int buscarSaldo(String registro) {
        try {
            return lerDoBanco(registro);
        } catch (NumberFormatException e) {
            throw new FalhaDeAcessoException("Registro corrompido na base", e);
        }
    }

    static void consultar(String nome, String registro) {
        System.out.println("Consultando saldo de " + nome);
        try {
            int saldo = buscarSaldo(registro);
            System.out.println("Saldo de " + nome + ": R$ " + saldo);
        } catch (FalhaDeAcessoException e) {
            throw new ConsultaSaldoException("Nao foi possivel consultar o saldo de " + nome, e);
        }
    }

    public static void main(String[] args) {
        try {
            consultar("Ana", "250");
        } catch (ConsultaSaldoException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            consultar("Bruno", "duzentos");
        } catch (ConsultaSaldoException e) {
            System.out.println("Erro: " + e.getMessage());
            System.out.println("Nivel 1: " + e.getCause().getMessage());
            System.out.println("Nivel 2: " + e.getCause().getCause().getMessage());
            System.out.println("Tipo do nivel 2: " + e.getCause().getCause().getClass().getSimpleName());
        }

        System.out.println("Consulta encerrada");
    }

}
