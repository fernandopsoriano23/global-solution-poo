// PropulsaoQuimica herda de SistemaPropulsao
// Usa combustivel quimico (como os foguetes tradicionais)
public class PropulsaoQuimica extends SistemaPropulsao {

    // Atributos especificos da propulsao quimica
    private double combustivelRestante; // em litros
    private double consumoPorSegundo;   // litros consumidos por segundo em potencia maxima
    private String tipoCombustivel;

    public PropulsaoQuimica(double combustivelTotal) {
        // Chama o construtor da classe mae com super()
        super("Propulsao Quimica", 500000.0); // 500.000 Newtons de empuxo maximo
        this.combustivelRestante = combustivelTotal;
        this.consumoPorSegundo = 50.0; // consome 50L/s em potencia maxima
        this.tipoCombustivel = "Hidrogeno Liquido + Oxigenio";
    }

    // Override do metodo abstrato acelerar()
    @Override
    public void acelerar(int potencia) {
        // Validacao: potencia deve ser entre 0 e 100
        if (potencia < 0 || potencia > 100) {
            System.out.println("Erro: potencia deve ser entre 0 e 100.");
            return;
        }

        if (!ligado) {
            System.out.println("Erro: o sistema de propulsao precisa estar ligado primeiro!");
            return;
        }

        if (combustivelRestante <= 0) {
            System.out.println("*** SEM COMBUSTIVEL! Nao e possivel acelerar. ***");
            return;
        }

        // Chama o metodo da classe mae (super) para exibir mensagem generica
        this.potenciaAtual = potencia;

        // Calcula o combustivel consumido (simulando 1 segundo de queima)
        double combustivelConsumido = (potencia / 100.0) * consumoPorSegundo;
        combustivelRestante -= combustivelConsumido;

        if (combustivelRestante < 0) combustivelRestante = 0;

        System.out.println("[Propulsao Quimica] Acelerando a " + potencia + "% de potencia.");
        System.out.println("  Empuxo gerado: " + calcularEmpuxo() + " N");
        System.out.println("  Combustivel restante: " + String.format("%.1f", combustivelRestante) + " L");
        System.out.println("  Combustivel: " + tipoCombustivel);
    }

    // Metodo especifico da propulsao quimica: reabastecer
    public void reabastecer(double litros) {
        if (litros <= 0) {
            System.out.println("Erro: quantidade de combustivel invalida.");
            return;
        }
        combustivelRestante += litros;
        System.out.println("[Propulsao Quimica] Abastecido com " + litros + " L. Total: " + combustivelRestante + " L");
    }

    @Override
    public void exibirStatus() {
        // Chama o exibirStatus da classe mae primeiro
        super.exibirStatus();
        // Depois adiciona as informacoes especificas
        System.out.println("Combustivel:   " + String.format("%.1f", combustivelRestante) + " L");
        System.out.println("Tipo:          " + tipoCombustivel);
    }

    public double getCombustivelRestante() { return combustivelRestante; }
}
