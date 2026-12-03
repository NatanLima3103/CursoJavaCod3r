package erros.personalizadas.exercicioCinco;

public class CozinhaRestaurante {

    public static void main(String[] args) {
        prepararOk("Risoto");

        try {
            prepararComFalta("Lasanha", "queijo");
        } catch (IngredienteFaltandoException e) {
            System.out.println("Especifico -> " + e.getMessage());
            System.out.println("Ingrediente: " + e.getIngrediente());
        }

        try {
            prepararForaHora("Feijoada", 22);
        } catch (PedidoInvalidoException e) {
            System.out.println("Generico -> " + e.getMessage());
        }

        try {
            prepararComFalta("Nhoque", "batata");
        } catch (PedidoInvalidoException e) {
            System.out.println("Generico -> " + e.getMessage());
        }

        System.out.println("=== COZINHA FECHADA ===");
    }

    static void prepararOk(String prato) {
        System.out.println("Preparando: " + prato);
    }

    static void prepararComFalta(String prato, String ingrediente) {
        throw new IngredienteFaltandoException(prato, ingrediente);
    }

    static void prepararForaHora(String prato, int hora) {
        throw new ForaDoHorarioException(prato, hora);
    }
}
