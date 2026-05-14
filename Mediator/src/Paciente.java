public class Paciente extends Participante {
    public Paciente(String nome, Mediator mediator) {
        super(nome, mediator);
    }

    @Override
    public void receber(String de, String evento, String dados) {
        if (evento.equals("atendimento_finalizado")) {
            System.out.println("[Paciente] Recebido aviso: Seu atendimento foi finalizado. Obrigado pela visita!");
        } else {
            System.out.println("[Paciente] Notificado sobre: " + evento + " - " + dados);
        }
    }
}