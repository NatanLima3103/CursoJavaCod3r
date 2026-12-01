package erros.checadas.exercicioNove;

public class ValidadorDependencias {
    static void validar(String pacote) throws DependenciaInvalidaException{
        if (pacote.isEmpty()) {
            throw new DependenciaInvalidaException("Nome do pacote vazio");
        }
        System.out.println("Pacote validado: " + pacote);
    }

    static int expandir(int nivel) {
        return expandir(nivel + 1);
    }

    public static void main(String[] args) {
        try {
            validar("spring-core");
        } catch (Exception e) {
            System.out.println("Falha: " + e.getMessage());
        }

        try {
            validar("");
        } catch (Exception e) {
            System.out.println("Falha: " + e.getMessage());
        }

        try {
            expandir(1);
        } catch (StackOverflowError e) {
            System.out.println("Estouro de pilha: dependencia circular");
        }

        try {
            validar("");
        } catch (Throwable e) {
            System.out.println("Pego por Throwable: " + e.getMessage());
        }

        System.out.println("=== VALIDACAO ENCERRADA ===");
    }
}
