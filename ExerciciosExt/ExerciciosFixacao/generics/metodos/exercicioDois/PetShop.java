package generics.metodos.exercicioDois;

public class PetShop {

    public static void main(String[] args) {
        String apelido = null;
        Integer idade = null;
        Double peso = 8.4;

        String apelidoFinal = Preenchedor.valorOuPadrao(apelido, "Sem apelido");

        Integer idadeFinal = Preenchedor.valorOuPadrao(idade, 0);

        Double pesoFinal = Preenchedor.valorOuPadrao(peso, 0.0);

        System.out.println("Apelido: " + apelidoFinal);
        System.out.println("Idade: " + idadeFinal + " anos");
        System.out.println("Peso: " + pesoFinal + " kg");

        System.out.println("Idade no proximo ano: " + (idadeFinal + 1));

        String especieA = "Gato";

        String especieB = "gato";

        System.out.println("Mesma especie? " + Preenchedor.saoIguais(especieA, especieB));

        Integer racaoA = 500;

        Integer racaoB = 500;

        System.out.println("Mesma racao? " + Preenchedor.saoIguais(racaoA, racaoB));
    }
}
