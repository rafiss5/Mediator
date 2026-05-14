public interface Mediator {
    void notificar(Participante participante, String evento, String dados);
}