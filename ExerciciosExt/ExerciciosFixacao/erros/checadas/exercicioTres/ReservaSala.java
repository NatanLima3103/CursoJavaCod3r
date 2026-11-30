package erros.checadas.exercicioTres;

public class ReservaSala {

    static void reservar(String sala, boolean livre) throws SalaOcupadaException {
        if (!livre) {
            throw new SalaOcupadaException("Sala ocupada: " + sala);
        }
        System.out.println("Sala reservada: " + sala);
    }

    static void reservarSemDeclarar(String sala, boolean livre) {
        if (!livre) {
            throw new SalaOcupadaException("Sala ocupada: " + sala);
        }
        System.out.println("Sala reservada: " + sala);
    }

    public static void main(String[] args) {
        reservar("Auditorio", true);
        reservarSemDeclarar("Sala 2", true);
        try {
            reservar("Sala 3", false);
        } catch (SalaOcupadaException e) {
            System.out.println("Recusado: " + e.getMessage());
        }
        try {
            reservarSemDeclarar("Sala 4", false);
        } catch (SalaOcupadaException e) {
            System.out.println("Recusado: " + e.getMessage());
        }

        System.out.println("=== AGENDA FECHADA ===");
    }
}
