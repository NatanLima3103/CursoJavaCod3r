package erros.checadas.exercicioOito;

public class BackupNoturno {

    static void compactar(String arquivo) throws ArquivoCorrompidoException{
        if (arquivo.contains(" ")) {
            throw new IllegalArgumentException("Nome invalido: " + arquivo);
        }
        if (arquivo.endsWith(".tmp")) {
            throw new ArquivoCorrompidoException("Arquivo corrompido: " + arquivo);
        }
        System.out.println("Compactado: " + arquivo);
    }

    static void enviarParaANuvem(String arquivo) throws ArquivoCorrompidoException {
        System.out.println("Preparando envio: " + arquivo);
        compactar(arquivo);
        System.out.println("Enviado: " + arquivo);
    }

    public static void main(String[] args) {
        String[] arquivos = {"base.sql", "cache.tmp", "backup final.sql"};

        for (String a : arquivos){
            try {
                enviarParaANuvem(a);
            } catch (ArquivoCorrompidoException e) {
                System.out.println("Falha checada: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Falha nao checada: " + e.getMessage());
            }
            System.out.println("---");
        }

        System.out.println("=== BACKUP FINALIZADO ===");
    }
}