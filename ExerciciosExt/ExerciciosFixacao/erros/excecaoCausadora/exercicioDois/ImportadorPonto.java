package erros.excecaoCausadora.exercicioDois;

public class ImportadorPonto {

    static void importar(String linha) throws LinhaInvalidaException {
        System.out.println("Lendo linha: " + linha);
        try {
            String[] partes = linha.split(";");
            String matricula = partes[0];
            String entrada = partes[1];
            String saida = partes[2];
            System.out.println("Matricula " + matricula + " -> " + entrada + " as " + saida);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new LinhaInvalidaException("Linha incompleta no arquivo de ponto", e);
        }
    }

    public static void main(String[] args) {
        try {
            importar("3301;08:00;17:00");
        } catch (LinhaInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            importar("3302;08:00");
        } catch (LinhaInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
            System.out.println("Tipo da causa: " + e.getCause().getClass().getSimpleName());
            System.out.println("Detalhe da causa: " + e.getCause().getMessage());
        }

        System.out.println("Importacao finalizada");
    }

}
