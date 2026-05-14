public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE ATENDIMENTO CLÍNICA (Mediator) ===\n");

        CentralAtendimentoClinica central = new CentralAtendimentoClinica();

        Recepcao recepcao = new Recepcao("Recepção Central", central);
        Medico medico = new Medico("Dr. João", central);
        Enfermagem enfermagem = new Enfermagem("Equipe Enfermagem", central);
        Laboratorio laboratorio = new Laboratorio("Lab Análises", central);
        Paciente paciente = new Paciente("Maria Silva", central);

        central.registrarParticipante("recepcao", recepcao);
        central.registrarParticipante("medico", medico);
        central.registrarParticipante("enfermagem", enfermagem);
        central.registrarParticipante("laboratorio", laboratorio);
        central.registrarParticipante("paciente", paciente);

        System.out.println("\n--- INÍCIO DO ATENDIMENTO ---");


        recepcao.registrarChegadaPaciente("Maria Silva");

        System.out.println("\n--- FIM DO ATENDIMENTO ---");
        System.out.println("\n[DEMONSTRAÇÃO] Todas as comunicações passaram pela Central (Mediator).");
        System.out.println("Nenhum setor se comunicou diretamente com outro.");
    }
}