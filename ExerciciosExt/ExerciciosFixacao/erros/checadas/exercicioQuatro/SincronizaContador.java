package erros.checadas.exercicioQuatro;

public class SincronizaContador {

    static void validarCertificado(boolean valido) throws CertificadoExpiradoException {
        if (!valido) {
            throw new CertificadoExpiradoException("Certificado A1 expirado");
        }
        System.out.println("Certificado validado");
    }

    static void enviarLote(int notas, boolean portalOk) throws PortalForaException {
        if (!portalOk) {
            throw new PortalForaException("Portal do contador fora do ar");
        }
        System.out.println("Lote enviado: " + notas + " notas");
    }

    static void sincronizar(int notas, boolean certOk, boolean portalOk) throws CertificadoExpiradoException, PortalForaException{
        validarCertificado(certOk);
        enviarLote(notas, portalOk);
    }

    public static void main(String[] args) {
        try {
            sincronizar(12, true, true);
        } catch (CertificadoExpiradoException e) {
            System.out.println("Falha cert: " + e.getMessage());
        } catch (PortalForaException e) {
            System.out.println("Falha portal: " + e.getMessage());
        }

        try {
            sincronizar(5, true, false);
        } catch (CertificadoExpiradoException e) {
            System.out.println("Falha cert: " + e.getMessage());
        } catch (PortalForaException e) {
            System.out.println("Falha portal: " + e.getMessage());
        }

        try {
            validarCertificado(false);
        } catch (CertificadoExpiradoException e) {
            System.out.println("Falha cert: " + e.getMessage());
        }

        System.out.println("=== SINCRONIZACAO FINALIZADA ===");
    }
}