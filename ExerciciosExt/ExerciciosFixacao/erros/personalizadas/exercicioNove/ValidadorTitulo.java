package erros.personalizadas.exercicioNove;

public class ValidadorTitulo implements Validador{

    @Override
    public void validar(Anuncio anuncio) {
        if (anuncio.getTitulo().length() < 10) {
            throw new TituloCurtoException(anuncio.getTitulo());
        }
    }
}
