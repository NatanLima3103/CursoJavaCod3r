package generics.classeGenerica.exercicioOito;

public class Academia {

    public static void main(String[] args) {
        FilaEnvio<Aviso> geral = new FilaEnvio<>();

        geral.entrar(new AvisoEmail("ana@fit.com"));
        geral.entrar(new AvisoSms("9999-1111"));
        geral.entrar(new AvisoEmail("leo@fit.com"));

        System.out.println("Na fila: " + geral.total());

        while(geral.temItens()) {
            Aviso aviso = geral.proximo();

            System.out.println(aviso.enviar());
        }

        System.out.println("Na fila: " + geral.total());

        FilaEnvio<AvisoSms> urgentes = new FilaEnvio<>();

        urgentes.entrar(new AvisoSms("9999-2222"));

        System.out.println("Urgente: " + urgentes.proximo().enviar());

        System.out.println("Envios concluidos");
    }
}
