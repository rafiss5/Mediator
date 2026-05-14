public abstract class Participante {
    protected String nome;
    protected Mediator mediator;

    public Participante(String nome, Mediator mediator) {
        this.nome = nome;
        this.mediator = mediator;
    }

    public String getNome() {
        return nome;
    }

    public void enviar(String evento, String dados) {
        System.out.println("[" + this.nome + "] enviando evento: " + evento + " - " + dados);
        mediator.notificar(this, evento, dados);
    }

    public abstract void receber(String de, String evento, String dados);
}