package erros.checadas.exercicioDois;

public class BombaCombustivel {

    public static void abastecer(double litros, boolean bombaOk) throws BombaInterditadaException {
        if (litros <= 0) {
            throw new LitragemInvalidaException("Litragem invalida: " + litros);
        }
        if (!bombaOk){
            throw new BombaInterditadaException("Bomba interditada pela ANP");
        }

        System.out.println("Abastecido: " + litros + " litros");
    }

    public static void abastecerSemRede(double litros) {
        if (litros <= 0) {
            throw new LitragemInvalidaException("Litragem invalida: " + litros);
        }
        System.out.println("Abastecido sem rede: " + litros + " litros");
    }

    public static void main(String[] args) {
        try {
            abastecer(30, true);
        } catch (BombaInterditadaException e ){
            System.out.println("Interditada: " + e.getMessage());
        } catch (LitragemInvalidaException e) {
            System.out.println("Litragem: " + e.getMessage());
        }

        try {
            abastecer(-5, true);
        } catch (BombaInterditadaException e ){
            System.out.println("Interditada: " + e.getMessage());
        } catch (LitragemInvalidaException e) {
            System.out.println("Litragem: " + e.getMessage());
        }

        try {
            abastecer(20, false);
        } catch (BombaInterditadaException e ){
            System.out.println("Interditada: " + e.getMessage());
        } catch (LitragemInvalidaException e) {
            System.out.println("Litragem: " + e.getMessage());
        }

        abastecerSemRede(50);

        System.out.println("=== TURNO ENCERRADO ===");
    }
}
