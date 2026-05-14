public class Recepcao extends Participante {
    public Recepcao(String nome, Mediator mediator) {
        super(nome, mediator);
    }

    @Override
    public void receber(String de, String evento, String dados) {
        System.out.println("[Recepção] Recebido de " + de + " - Evento: " + evento + " - " + dados);
        if (evento.equals("atendimento_finalizado")) {
            System.out.println("[Recepção] Atendimento do paciente " + dados + " foi finalizado. Arquivo encerrado.");
        }
    }
    public void registrarChegadaPaciente(String pacienteNome) {
        System.out.println("\n[Recepção] Paciente " + pacienteNome + " chegou à clínica.");
        enviar("paciente_chegou", pacienteNome);
    }
}