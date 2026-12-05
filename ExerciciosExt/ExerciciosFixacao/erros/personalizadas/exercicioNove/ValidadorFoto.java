package erros.personalizadas.exercicioNove;

public class ValidadorFoto implements Validador{

    @Override
    public void validar(Anuncio anuncio) {
        if (anuncio.getFotos() == 0) {
            throw new SemFotoException();
        }
    }
}
