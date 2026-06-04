// Classe abstrata ComponenteEspacial
// Nao pode ser instanciada diretamente - serve como "molde" para outros componentes
public abstract class ComponenteEspacial {

    // Atributos comuns a todos os componentes espaciais
    private String id;
    private String nome;
    private boolean status;      // true = ligado, false = desligado
    private double temperatura;  // temperatura em graus Celsius

    // Construtor
    public ComponenteEspacial(String id, String nome) {
        this.id = id;
        this.nome = nome;
        this.status = false;
        this.temperatura = 20.0;
    }

    // Metodo concreto: todos os componentes ligam da mesma forma
    public void ligar() {
        this.status = true;
        System.out.println("[" + nome + "] Componente ligado com sucesso.");
    }

    // Metodo concreto: todos os componentes desligam da mesma forma
    public void desligar() {
        this.status = false;
        System.out.println("[" + nome + "] Componente desligado.");
    }

    // Metodo abstrato: cada componente verifica seu status do seu jeito
    // As subclasses OBRIGATORIAS implementar esse metodo
    public abstract void verificarStatus();

    // Getters e Setters
    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    // Metodo para mostrar informacoes basicas do componente
    public String toString() {
        String situacao = status ? "LIGADO" : "DESLIGADO";
        return "ID: " + id + " | Nome: " + nome + " | Status: " + situacao
                + " | Temp: " + temperatura + "°C";
    }
}
