// Classe abstrata SistemaPropulsao
// Define atributos e metodos comuns a todos os tipos de propulsao
public abstract class SistemaPropulsao {

    protected String nome;
    protected boolean ligado;
    protected double empuxoMaximo; // empuxo maximo em Newtons
    protected double potenciaAtual; // porcentagem de 0 a 100

    public SistemaPropulsao(String nome, double empuxoMaximo) {
        this.nome = nome;
        this.ligado = false;
        this.empuxoMaximo = empuxoMaximo;
        this.potenciaAtual = 0;
    }

    // Metodos concretos - iguais para todos os tipos de propulsao
    public void ligar() {
        this.ligado = true;
        System.out.println("[" + nome + "] Sistema de propulsao ligado.");
    }

    public void desligar() {
        this.ligado = false;
        this.potenciaAtual = 0;
        System.out.println("[" + nome + "] Sistema de propulsao desligado.");
    }

    // Calcula o empuxo atual com base na potencia
    public double calcularEmpuxo() {
        return (potenciaAtual / 100.0) * empuxoMaximo;
    }

    // Metodo abstrato: cada tipo de propulsao acelera de um jeito diferente
    public abstract void acelerar(int potencia);

    // Exibe o status do sistema
    public void exibirStatus() {
        System.out.println("--- " + nome + " ---");
        System.out.println("Status:        " + (ligado ? "LIGADO" : "DESLIGADO"));
        System.out.println("Potencia:      " + potenciaAtual + "%");
        System.out.println("Empuxo atual:  " + calcularEmpuxo() + " N");
    }

    // Getters
    public String getNome() { return nome; }
    public boolean isLigado() { return ligado; }
    public double getPotenciaAtual() { return potenciaAtual; }
    public double getEmpuxoMaximo() { return empuxoMaximo; }
}
