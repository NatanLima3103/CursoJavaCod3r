package generics.metodos.exercicioDois;

public class Preenchedor {

    public static <T> T valorOuPadrao(T valor, T padrao) {
        if (valor == null) {
            return padrao;
        } else {
            return valor;
        }
    }

    public static <T> boolean saoIguais(T a, T b) {
        return a.equals(b);
    }
}
