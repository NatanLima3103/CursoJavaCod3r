package generics.heranca.exercicioDois;

public class Aeroporto {

    public static void main(String[] args) {
        GuardaVolumeSeguro<Mala> armarioUm = new GuardaVolumeSeguro<>("1234");

        armarioUm.depositar(new Mala("Ana", 23.0));

        System.out.println("Senha errada: " + armarioUm.retirarComSenha("0000"));

        System.out.println("Senha certa: " + armarioUm.retirarComSenha("1234"));

        GuardaVolumeSeguro<String> armarioDois = new GuardaVolumeSeguro<>("abc");

        armarioDois.depositar("Guarda-chuva preto");

        String item = armarioDois.retirarComSenha("abc");

        System.out.println("Item: " + item.toUpperCase());
    }
}
