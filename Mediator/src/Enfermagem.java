public class Enfermagem extends Participante {
    public Enfermagem(String nome, Mediator mediator) {
        super(nome, mediator);
    }
    @Override
    public void receber(String de, String evento, String dados) {
        System.out.println("[Enfermagem] Recebido de " + de + " - Evento: " + evento + " - " + dados);

        if (evento.equals("preparar_paciente")) {
            System.out.println("[Enfermagem] Preparando paciente " + dados + " para procedimentos.");
            enviar("paciente_preparado", dados);
        }
    }
}