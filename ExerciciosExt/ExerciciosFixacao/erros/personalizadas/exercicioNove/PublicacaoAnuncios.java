package erros.personalizadas.exercicioNove;

import java.util.Arrays;
import java.util.List;

public class PublicacaoAnuncios {

    public static void main(String[] args) {
        List<Validador> regras = Arrays.asList(
                new ValidadorTitulo(),
                new ValidadorPreco(),
                new ValidadorFoto()
        );

        List<Anuncio> anuncios = Arrays.asList(
                new Anuncio("Bicicleta aro 29 seminova", 850.0, 3),
                new Anuncio("Mesa", 200.0, 2),
                new Anuncio("Notebook usado i5", 0.0, 4),
                new Anuncio("Geladeira frost free", 1200.0, 0)
        );

        for (Anuncio a : anuncios) {
            try {
                for (Validador r : regras) {
                    r.validar(a);
                }
                System.out.println("Publicado: " + a.getTitulo());
            } catch (AnuncioRecusadoException e) {
                System.out.println("Recusado -> " + e.getMessage());
            }
        }

        System.out.println("=== PUBLICACAO ENCERRADA ===");
    }
}
