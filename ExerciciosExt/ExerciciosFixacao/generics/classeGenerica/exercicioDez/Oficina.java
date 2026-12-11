package generics.classeGenerica.exercicioDez;

public class Oficina {

    public static void main(String[] args) {
        Agenda<Servico> agenda = new Agenda<>(3);

        try {
            agenda.agendar(new Lavagem("ABC-1234"));
            agenda.agendar(new Revisao("XYZ-9876"));
            agenda.agendar(new Lavagem("KLM-5555"));
            agenda.agendar(new Revisao("QWE-0001"));
        } catch (AgendaCheiaException e) {
            System.out.println(e.getMessage() + " (limite: " + e.getCapacidade() + ")");
        } finally {
            System.out.println("Agenda conferida");
        }

        System.out.println("Agendados: " + agenda.total());

        double soma = 0;

        for (int i = 0; i < agenda.total(); i++) {
            Servico servico = agenda.buscar(i);
            System.out.println((i + 1) + ". " + servico.descrever());
            soma += servico.getValor();
        }

        System.out.println("Total: R$ " + soma);

        Agenda<Lavagem> lavagens = new Agenda<>(2);

        try {
            lavagens.agendar(new Lavagem("AAA-0001"));
        } catch (AgendaCheiaException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Primeira lavagem: " + lavagens.buscar(0).descrever());

        System.out.println("Fim do expediente");
    }
}
