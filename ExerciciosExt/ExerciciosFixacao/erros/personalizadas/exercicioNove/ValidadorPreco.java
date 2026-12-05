package erros.personalizadas.exercicioNove;

public class ValidadorPreco implements Validador{

    @Override
    public void validar(Anuncio anuncio) {
        if (anuncio.getPreco() <= 0.0) {
            throw new PrecoInvalidoException(anuncio.getPreco());
        }
    }
}
