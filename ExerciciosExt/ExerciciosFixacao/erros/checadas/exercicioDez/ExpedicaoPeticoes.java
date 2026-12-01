package erros.checadas.exercicioDez;

import java.util.Arrays;
import java.util.List;

public class ExpedicaoPeticoes {

    static void protocolar(Peticao p) throws PjeIndisponivelException {
        if (!p.isAssinada()) {
            throw new IllegalArgumentException("Peticao nao assinada: " + p.getNumero());
        }
        if (p.getNumero().startsWith("99")){
            throw new PjeIndisponivelException("PJe indisponivel: " + p.getNumero());
        }

        System.out.println("Protocolado: " + p.getNumero() + " - " + p.getPaginas() + " paginas");
    }

    static void enviar(Peticao p) {
        try {
            protocolar(p);
        } catch (PjeIndisponivelException e) {
            throw new EnvioFalhouException("Envio falhou: " + p.getNumero(), e);
        }
    }

    public static void main(String[] args) {
        List<Peticao> peticoes = Arrays.asList(
                new Peticao("1001", 12, true),
                new Peticao("9902", 8, true),
                new Peticao("1003", 5, false)
        );

        for (Peticao p : peticoes) {
            try {
                enviar(p);
            } catch (EnvioFalhouException e) {
                System.out.println("Erro: " + e.getMessage());
                System.out.println("Causa: " + e.getCause().getMessage());
            } catch (IllegalArgumentException e){
                System.out.println("Recusado: " + e.getMessage());
            } finally {
                System.out.println("---");
            }
        }

        System.out.println("=== EXPEDICAO CONCLUIDA ===");
    }
}
