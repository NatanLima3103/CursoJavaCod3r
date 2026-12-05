package erros.personalizadas.exercicioDez;

import java.util.ArrayList;
import java.util.List;

public class LoteProducao {

    private String identificacao;
    private List<Peca> aprovadas = new ArrayList<>();

    public LoteProducao(String identificaco) {
        this.identificacao = identificaco;
    }

    public void registrar(Peca peca) {
        aprovadas.add(peca);
    }

    public int getQuantidadeAprovada() {
        return aprovadas.size();
    }

    public String getIdentificacao() {
        return identificacao;
    }
}
