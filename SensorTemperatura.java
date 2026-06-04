import java.util.Random;

// SensorTemperatura herda de ComponenteEspacial e implementa a interface Sensor
public class SensorTemperatura extends ComponenteEspacial implements Sensor {

    // Limites de temperatura (em graus Celsius)
    private double limiteAtencao = 60.0;
    private double limiteAlerta  = 80.0;
    private double limiteCritico = 100.0;

    private double valorAtual;
    private Random random;

    public SensorTemperatura(String id) {
        super(id, "Sensor de Temperatura");
        this.random = new Random();
        this.valorAtual = 25.0; // valor inicial
    }

    // Implementacao da interface Sensor
    @Override
    public double lerValor() {
        // Simula uma leitura com variacao aleatoria de -5 a +10
        valorAtual = valorAtual + (random.nextDouble() * 15) - 5;

        // Garante que o valor nao fique negativo (temperatura absoluta)
        if (valorAtual < -273) {
            valorAtual = -273;
        }

        return Math.round(valorAtual * 10.0) / 10.0;
    }

    @Override
    public boolean verificarFuncionamento() {
        // Sensor funciona se estiver ligado e a temperatura nao for absurda
        return isStatus() && valorAtual > -274 && valorAtual < 200;
    }

    @Override
    public String getTipo() {
        return "Temperatura";
    }

    @Override
    public int verificarAlerta() {
        if (valorAtual >= limiteCritico) {
            return Sensor.NIVEL_CRITICO;
        } else if (valorAtual >= limiteAlerta) {
            return Sensor.NIVEL_ALERTA;
        } else if (valorAtual >= limiteAtencao) {
            return Sensor.NIVEL_ATENCAO;
        }
        return 0; // normal
    }

    // Implementacao do metodo abstrato de ComponenteEspacial
    @Override
    public void verificarStatus() {
        System.out.println("=== Status: " + getNome() + " ===");
        System.out.println("Valor atual: " + lerValor() + " °C");
        System.out.println("Funcionando: " + (verificarFuncionamento() ? "SIM" : "NAO"));

        int alerta = verificarAlerta();
        if (alerta == Sensor.NIVEL_CRITICO) {
            System.out.println("*** [CRITICO] Temperatura muito alta! ***");
        } else if (alerta == Sensor.NIVEL_ALERTA) {
            System.out.println("** [ALERTA] Temperatura elevada! **");
        } else if (alerta == Sensor.NIVEL_ATENCAO) {
            System.out.println("* [ATENCAO] Temperatura acima do normal. *");
        } else {
            System.out.println("[NORMAL] Temperatura dentro dos limites.");
        }
    }

    // Getters para os limites
    public double getLimiteAtencao() { return limiteAtencao; }
    public double getLimiteAlerta()  { return limiteAlerta; }
    public double getLimiteCritico() { return limiteCritico; }

    // Setters para os limites (com validacao)
    public void setLimiteAtencao(double limite) {
        if (limite > 0) this.limiteAtencao = limite;
    }

    public void setLimiteAlerta(double limite) {
        if (limite > limiteAtencao) this.limiteAlerta = limite;
    }

    public void setLimiteCritico(double limite) {
        if (limite > limiteAlerta) this.limiteCritico = limite;
    }
}
