package generics.heranca.exercicioUm;

public class Envelope<T> {
    private T conteudo;

    public void lacrar(T conteudo) {
        this.conteudo = conteudo;
    }

    public T abrir() {
        return conteudo;
    }
}
