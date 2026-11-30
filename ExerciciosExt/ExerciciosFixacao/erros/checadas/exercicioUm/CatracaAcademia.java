package erros.checadas.exercicioUm;

public class CatracaAcademia {

    static void liberarPorPlano(String plano){
        if (!plano.equals("MENSAL") && !plano.equals("ANUAL")){
            throw new IllegalArgumentException("Plano nao reconhecido: " + plano);
        }
        System.out.println("Catraca liberada - plano " + plano);
    }

    static void liberarPorDigital(boolean leitorOk) throws Exception{
        if (!leitorOk){
            throw new Exception("Leitor de digital fora do ar");
        }
        System.out.println("Catraca liberada - digital");
    }

    public static void main(String[] args) {
        liberarPorPlano("ANUAL");

        try {
            liberarPorPlano("DIARIA");
        } catch (IllegalArgumentException e) {
            System.out.println("Recusado: " + e.getMessage());
        }

        try {
            liberarPorDigital(true);
        } catch (Exception e) {
            System.out.println("Falha: " + e.getMessage());
        }

        try {
            liberarPorDigital(false);
        } catch (Exception e) {
            System.out.println("Falha: " + e.getMessage());
        }

        System.out.println("=== FIM DO TURNO ===");
    }
}
