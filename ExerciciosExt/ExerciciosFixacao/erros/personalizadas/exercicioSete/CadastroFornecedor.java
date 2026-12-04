package erros.personalizadas.exercicioSete;

public class CadastroFornecedor {

    static void cadastrar(String nome, String cpf, String email) throws CadastroInvalidoException {
        if (nome.isEmpty()) {
            throw new DadoObrigatorioException("nome");
        }
        if (cpf.length() != 11) {
            throw new CpfInvalidoException(cpf);
        }
        if (!email.contains("@")){
            throw new EmailInvalidoException(email);
        }

        System.out.println("Cadastrado: " + nome);
    }

    public static void main(String[] args) {

        try {
            cadastrar("Papelaria Central", "12345678901",
                    "contato@papelaria.com");
        } catch (CadastroInvalidoException e) {
            System.out.println("Recusado -> " + e.getMessage());
        }

        try {
            cadastrar("Grafica Sul", "123",
                    "contato@grafica.com");
        } catch (CadastroInvalidoException e) {
            System.out.println("Recusado -> " + e.getMessage());
        }

        try {
            cadastrar("Metalurgica Norte", "98765432100",
                    "contato.metalurgica");
        } catch (CadastroInvalidoException e) {
            System.out.println("Recusado -> " + e.getMessage());
        }

        try {
            cadastrar("", "11122233344",
                    "x@y.com");
        } catch (CadastroInvalidoException e) {
            System.out.println("Recusado -> " + e.getMessage());
        } catch (DadoObrigatorioException e) {
            System.out.println("Bug -> " + e.getMessage());
        }

        System.out.println("=== CADASTRO ENCERRADO ===");
    }
}
