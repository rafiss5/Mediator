public class Laboratorio extends Participante {
    public Laboratorio(String nome, Mediator mediator) {
        super(nome, mediator);
    }

    @Override
    public void receber(String de, String evento, String dados) {
        System.out.println("[Laboratório] Recebido de " + de + " - Evento: " + evento + " - " + dados);

        if (evento.equals("solicitar_exame")) {
            System.out.println("[Laboratório] Realizando exame para o paciente: " + dados);
            System.out.println("[Laboratório] Exame concluído.");
            enviar("resultado_exame", dados);
        }
    }
}