package erros.trycatch.exercicioSete;

public class EmissaoLote {

    public static String baixarCertidao(String cpf) throws Exception{
        if (cpf.length() != 11){
            throw new Exception("CPF invalido: " + cpf);
        }
        if (cpf.startsWith("000")){
            throw new Exception("Portal fora do ar para o CPF " + cpf);
        }

        return "certidao-" + cpf + ".pdf";
    }

    public static void processarCpf(String cpf) throws Exception{
        String arquivo = baixarCertidao(cpf);

        System.out.println("Arquivo gerado: " + arquivo);
    }

    public static void main(String[] args) {
        String[] cpfs = {"12345678901", "00011122233", "999", "98765432100"};

        for (String cpf : cpfs){
            try {
                processarCpf(cpf);
            } catch (Exception e) {
                System.out.println("Falha: " + e.getMessage());
            }
        }

        System.out.println("=== LOTE FINALIZADO ===");
    }
}
