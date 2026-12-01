package erros.checadas.exercicioSeis;

public class ConsultaCnpj {

    static String conectarReceita(String cnpj) throws ConexaoReceitaException{
        if (cnpj.startsWith("00")) {
            throw new ConexaoReceitaException("Timeout no webservice da Receita");
        }
        return "Empresa " + cnpj + " ativa";
    }

    static String consultar(String cnpj) {
        try {
            return conectarReceita(cnpj);
        } catch (ConexaoReceitaException e) {
            throw new ConsultaCnpjException("Falha ao consultar CNPJ " + cnpj, e);
        }
    }

    public static void main(String[] args) {
        String r1 = consultar("11222333");
        System.out.println("Direto: " + r1);

        String[] cnpjs = {"11222333", "00999888"};

        for (String c : cnpjs) {
            try {
                String r = consultar(c);
                System.out.println("OK: " + r);
            } catch (ConsultaCnpjException e) {
                System.out.println("Erro: " + e.getMessage());
                System.out.println("Causa: " + e.getCause().getMessage());
            }
        }

        System.out.println("=== CONSULTAS ENCERRADAS ===");
    }
}
