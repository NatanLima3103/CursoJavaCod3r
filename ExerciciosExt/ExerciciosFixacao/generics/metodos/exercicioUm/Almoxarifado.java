package generics.metodos.exercicioUm;

public class Almoxarifado {

    public static void main(String[] args) {
        Etiquetadora.etiquetar("A1", "Cimento CP-II");
        Etiquetadora.etiquetar("A2", "120");
        Etiquetadora.etiquetar("A3", "3.5");

        String material = Etiquetadora.conferir("Areia media");

        Integer sacos = Etiquetadora.conferir(40);

        System.out.println("Material em maiusculas: " + material.toUpperCase());

        System.out.println("Sacos apos reposicao: " + (sacos + 10));
    }
}
