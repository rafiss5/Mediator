public class Medico extends Participante {
    public Medico(String nome, Mediator mediator) {
        super(nome, mediator);
    }

    @Override
    public void receber(String de, String evento, String dados) {
        System.out.println("[Médico] Recebido de " + de + " - Evento: " + evento + " - " + dados);

        if (evento.equals("paciente_chegou")) {
            System.out.println("[Médico] Iniciando atendimento do paciente: " + dados);
            enviar("solicitar_exame", dados);
        } else if (evento.equals("resultado_exame")) {
            System.out.println("[Médico] Exame do paciente " + dados + " recebido. Analisando...");
            enviar("preparar_paciente", dados);
        } else if (evento.equals("paciente_preparado")) {
            System.out.println("[Médico] Paciente " + dados + " preparado pela enfermagem. Finalizando consulta.");
            enviar("atendimento_finalizado", dados);
        }
    }
}