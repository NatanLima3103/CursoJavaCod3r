package generics.classeGenerica.exercicioDois;

public class Cofre<T> {

    private T conteudo;

    public void guardar(T conteudo) {
        this.conteudo = conteudo;
    }

    public T abrir() {
        return conteudo;
    }

}
