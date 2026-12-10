package generics.classeGenerica.exercicioTres;

public class Orquestra {

    public static void main(String[] args) {
        Violino violino = new Violino("Eagle", 2018);

        Estojo<Violino> estojoViolino = new Estojo<>(violino);

        Violino retirado = estojoViolino.getItem();

        System.out.println("Violino: " + retirado.getMarca());
        System.out.println("Ano: " + retirado.getAno());

        Estojo<String> estojoPartitura = new Estojo<>("Bolero");

        System.out.println("Partitura: " + estojoPartitura.getItem());

        System.out.println("Idade: " + estojoViolino.getItem().calcularIdade() + " anos");

        System.out.println("Ensaio liberado");
    }
}
