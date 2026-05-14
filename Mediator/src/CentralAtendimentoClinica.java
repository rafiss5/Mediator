
import java.util.HashMap;
import java.util.Map;

public class CentralAtendimentoClinica implements Mediator {
    private Map<String, Participante> participantes = new HashMap<>();

    public void registrarParticipante(String tipo, Participante participante) {
        participantes.put(tipo, participante);
        System.out.println("[Central] " + participante.getNome() + " registrado como " + tipo);
    }

    @Override
    public void notificar(Participante remetente, String evento, String dados) {
        System.out.println("\n[Central] Recebido evento '" + evento + "' de " + remetente.getNome());

        switch (evento) {
            case "paciente_chegou":
                Participante medico = participantes.get("medico");
                medico.receber(remetente.getNome(), evento, dados);
                break;

            case "solicitar_exame":
                Participante laboratorio = participantes.get("laboratorio");
                laboratorio.receber(remetente.getNome(), evento, dados);
                break;

            case "resultado_exame":
                Participante medico2 = participantes.get("medico");
                medico2.receber(remetente.getNome(), evento, dados);
                break;

            case "preparar_paciente":
                Participante enfermagem = participantes.get("enfermagem");
                enfermagem.receber(remetente.getNome(), evento, dados);
                break;

            case "paciente_preparado":
                Participante medico3 = participantes.get("medico");
                medico3.receber(remetente.getNome(), evento, dados);
                break;

            case "atendimento_finalizado":
                Participante recepcao = participantes.get("recepcao");
                Participante paciente = participantes.get("paciente");
                recepcao.receber(remetente.getNome(), evento, dados);
                paciente.receber(remetente.getNome(), evento, dados);
                break;

            default:
                System.out.println("[Central] Evento desconhecido: " + evento);
        }
    }
}