package erros.trycatch.exercicioOito;

public class ConsultaEstoque {

    public static int consultarEstoque(String codigo) {
        try {
            int qtd = Integer.parseInt(codigo);
            System.out.println("Consulta OK");
            return qtd;
        } catch (NumberFormatException e) {
            System.out.println("Codigo invalido: " + codigo);
            return 0;
        } finally {
            System.out.println("Conexao encerrada");
        }
    }

    public static void main(String[] args) {
        int a = consultarEstoque("42");
        System.out.println("Estoque: " + a);
        int b = consultarEstoque("x9");
        System.out.println("Estoque: " + b);

        System.out.println("=== FIM ===");
    }
}
