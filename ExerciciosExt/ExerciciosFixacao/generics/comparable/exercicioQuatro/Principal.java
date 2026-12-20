package generics.comparable.exercicioQuatro;

public class Principal {

    public static void main(String[] args) {
        Aluno marta = new Aluno("Marta", 8);
        Aluno pedro = new Aluno("Pedro", 9);
        Aluno bia = new Aluno("Bia", 8);

        System.out.println(marta.getNome() + " x " + pedro.getNome() + ": " + marta.compareTo(pedro));
        System.out.println(pedro.getNome() + " x " + marta.getNome() + ": " + pedro.compareTo(marta));
        System.out.println(marta.getNome() + " x " + bia.getNome() + ": " + marta.compareTo(bia));
        System.out.println(bia.getNome() + " x " + marta.getNome() + ": " + bia.compareTo(marta));
    }
}
