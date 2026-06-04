// PropulsaoEletrica herda de SistemaPropulsao
// Usa energia eletrica (como propulsores ionicos de sondas espaciais)
public class PropulsaoEletrica extends SistemaPropulsao {

    // Atributos especificos da propulsao eletrica
    private double nivelEnergia;       // porcentagem de 0 a 100
    private double consumoEnergiaPorUso; // energia consumida por uso em %
    private double eficiencia;         // eficiencia do motor ionico (maior que quimico)

    public PropulsaoEletrica() {
        // Propulsao eletrica tem empuxo menor, mas e mais eficiente
        super("Propulsao Eletrica (Ionica)", 5000.0); // 5.000 Newtons
        this.nivelEnergia = 100.0;
        this.consumoEnergiaPorUso = 2.0; // consome 2% de energia por acionamento
        this.eficiencia = 0.95; // 95% de eficiencia
    }

    @Override
    public void acelerar(int potencia) {
        if (potencia < 0 || potencia > 100) {
            System.out.println("Erro: potencia deve ser entre 0 e 100.");
            return;
        }

        if (!ligado) {
            System.out.println("Erro: o sistema eletrico precisa estar ligado primeiro!");
            return;
        }

        if (nivelEnergia <= 0) {
            System.out.println("*** SEM ENERGIA! Recarregue os paineis solares. ***");
            return;
        }

        this.potenciaAtual = potencia;

        // Propulsao eletrica consome energia proporcional a potencia
        double energiaConsumida = (potencia / 100.0) * consumoEnergiaPorUso;
        nivelEnergia -= energiaConsumida;

        if (nivelEnergia < 0) nivelEnergia = 0;

        // O empuxo eletrico e menor mas constante e eficiente
        double empuxoReal = calcularEmpuxo() * eficiencia;

        System.out.println("[Propulsao Eletrica] Acelerando a " + potencia + "% de potencia.");
        System.out.println("  Empuxo gerado: " + empuxoReal + " N");
        System.out.println("  Energia restante: " + String.format("%.1f", nivelEnergia) + "%");
        System.out.println("  Eficiencia: " + (eficiencia * 100) + "%");
    }

    // Metodo especifico: recarregar pelos paineis solares
    public void recarregarPaineisSolares() {
        double cargaAnterior = nivelEnergia;
        nivelEnergia = Math.min(100.0, nivelEnergia + 15.0); // recarga 15% por vez
        System.out.println("[Propulsao Eletrica] Paineis solares ativados.");
        System.out.println("  Energia: " + String.format("%.1f", cargaAnterior) + "% -> "
                + String.format("%.1f", nivelEnergia) + "%");
    }

    @Override
    public void exibirStatus() {
        super.exibirStatus();
        System.out.println("Energia:       " + String.format("%.1f", nivelEnergia) + "%");
        System.out.println("Eficiencia:    " + (eficiencia * 100) + "%");
    }

    public double getNivelEnergia() { return nivelEnergia; }
}
