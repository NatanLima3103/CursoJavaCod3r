package erros.personalizadas.exercicioDois;

public class ControleFranquia {

    static void auditar(String linha, double franquia, double consumo) throws FranquiaExcedidaException{
        if (consumo > franquia) {
            throw new FranquiaExcedidaException(linha, franquia, consumo);
        }
        System.out.println("Linha " + linha + " dentro da franquia: " + consumo + " GB");
    }

    public static void main(String[] args) {
        try {
            auditar("41 9999-1111", 10.0, 7.5);
        } catch (FranquiaExcedidaException e) {
            System.out.println("Excedeu -> " + e.getMessage());
            if (e.getExcedente() > 5.0) {
                System.out.println("Bloqueio preventivo - excedente de " + e.getExcedente() + " GB");
            } else {
                System.out.println("Cobranca adicional - excedente de " + e.getExcedente() + " GB");
            }
        }

        try {
            auditar("41 9999-2222", 10.0, 12.0);
        } catch (FranquiaExcedidaException e) {
            System.out.println("Excedeu -> " + e.getMessage());
            if (e.getExcedente() > 5.0) {
                System.out.println("Bloqueio preventivo - excedente de " + e.getExcedente() + " GB");
            } else {
                System.out.println("Cobranca adicional - excedente de " + e.getExcedente() + " GB");
            }
        }

        try {
            auditar("41 9999-3333", 20.0, 28.5);
        } catch (FranquiaExcedidaException e) {
            System.out.println("Excedeu -> " + e.getMessage());
            if (e.getExcedente() > 5.0) {
                System.out.println("Bloqueio preventivo - excedente de " + e.getExcedente() + " GB");
            } else {
                System.out.println("Cobranca adicional - excedente de " + e.getExcedente() + " GB");
            }
        }

        System.out.println("=== AUDITORIA ENCERRADA ===");
    }
}
