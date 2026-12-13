package generics.heranca.exercicioQuatro;

public class PassageiroVip extends Passageiro{

    public PassageiroVip(String nome, double tarifa) {
        super(nome, tarifa);
    }

    public String acessoSala() {
        return getNome() + " - acesso liberado";
    }
}
