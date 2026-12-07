package erros.excecaoCausadora.exercicioUm;

public class TotemRecarga {

    static void recarregar(String telefone, String valorDigitado) {
        System.out.println("Processando recarga de " + telefone);
        try {
            int valor = Integer.parseInt(valorDigitado);
            System.out.println("Recarga de R$ " + valor + " aprovada");
        } catch (NumberFormatException e) {
            throw new RecargaInvalidaException("Recarga nao autorizada para " + telefone, e);
        }
    }

    public static void main(String[] args) {
        try {
            recarregar("41999990000", "30");
        } catch (RecargaInvalidaException e) {
            System.out.println("Falha: " + e.getMessage());
        }
        try {
            recarregar("41988887777", "trinta");
        } catch (RecargaInvalidaException e) {
            System.out.println("Falha: " + e.getMessage());
            System.out.println("Causa tecnica: " + e.getCause());
            System.out.println("Detalhe da causa: " + e.getCause().getMessage());
        }
        System.out.println("Totem liberado");
    }
}
