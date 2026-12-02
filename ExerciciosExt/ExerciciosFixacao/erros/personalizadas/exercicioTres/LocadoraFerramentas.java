package erros.personalizadas.exercicioTres;

public class LocadoraFerramentas {
    static void alugarSimples(String ferramenta, boolean disponivel) {
        if (!disponivel){
            throw new FerramentaIndisponivelException(ferramenta);
        }
        System.out.println("Alugado: " + ferramenta);
    }

    static void alugarDetalhado(String ferramenta, boolean disponivel, String motivo) {
        if (!disponivel) {
            throw new FerramentaIndisponivelException(ferramenta, motivo);
        }
        System.out.println("Alugado: " + ferramenta);
    }

    public static void main(String[] args) {
        alugarSimples("Furadeira", true);

        try {
            alugarSimples("Serra circular", false);
        } catch (FerramentaIndisponivelException e) {
            System.out.println("Recusado -> " + e.getMessage());
            System.out.println("Motivo registrado: " + e.getMotivo());
        }

        try {
            alugarDetalhado("Betoneira", false, "em manutencao");
        } catch (FerramentaIndisponivelException e) {
            System.out.println("Recusado -> " + e.getMessage());
            System.out.println("Motivo registrado: " + e.getMotivo());
        }

        System.out.println("=== LOCACAO ENCERRADA ===");
    }
}
