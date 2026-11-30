package erros.trycatch.exercicioNove;

public class CadastroAdvogado {
    public static void validarOab(String oab) throws OabInvalidaException{
        try {
            int numero = Integer.parseInt(oab);
            if (numero <= 0){
                throw new OabInvalidaException("OAB deve ser positiva: " + oab);
            }
                System.out.println("OAB validada: " + numero);
        } catch (NumberFormatException e ) {
            throw new OabInvalidaException("OAB nao numerica: " + oab);
        }
    }

    public static void main(String[] args) {
        String[] oabs = {"12345", "abc", "-7"};

        for (String oab : oabs){
            try {
                validarOab(oab);
            } catch (OabInvalidaException e) {
                System.out.println("Cadastro recusado: " + e.getMessage());
            }
        }

        System.out.println("=== CADASTRO ENCERRADO ===");
    }
}
