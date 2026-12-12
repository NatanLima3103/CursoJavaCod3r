package generics.heranca.exercicioDois;

public class GuardaVolumeSeguro<T> extends GuardaVolume<T>{

    private String senha;

    public GuardaVolumeSeguro(String senha) {
        this.senha = senha;
    }

    public T retirarComSenha(String tentativa) {
        if (tentativa.equals(senha)) {
            return retirar();
        } else {
            return null;
        }
    }
}
