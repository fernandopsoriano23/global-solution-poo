import java.util.Random;

// SensorRadiacao herda de ComponenteEspacial e implementa a interface Sensor
public class SensorRadiacao extends ComponenteEspacial implements Sensor {

    // Limites de radiacao (em microsieverts por hora - uSv/h)
    private double limiteAtencao = 1.0;
    private double limiteAlerta  = 3.0;
    private double limiteCritico = 10.0;

    private double valorAtual;
    private Random random;

    public SensorRadiacao(String id) {
        super(id, "Sensor de Radiacao");
        this.random = new Random();
        this.valorAtual = 0.3; // nivel de fundo normal no espaco
    }

    @Override
    public double lerValor() {
        // Simula variacao de radiacao (pode ter picos mais altos)
        double variacao = random.nextDouble() * 2;

        // 10% de chance de um pico de radiacao solar
        if (random.nextInt(10) == 0) {
            variacao = variacao * 5;
        }

        valorAtual = 0.3 + variacao;
        return Math.round(valorAtual * 100.0) / 100.0;
    }

    @Override
    public boolean verificarFuncionamento() {
        return isStatus() && valorAtual >= 0;
    }

    @Override
    public String getTipo() {
        return "Radiacao";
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
        return 0;
    }

    @Override
    public void verificarStatus() {
        System.out.println("=== Status: " + getNome() + " ===");
        System.out.println("Valor atual: " + lerValor() + " uSv/h");
        System.out.println("Funcionando: " + (verificarFuncionamento() ? "SIM" : "NAO"));

        int alerta = verificarAlerta();
        if (alerta == Sensor.NIVEL_CRITICO) {
            System.out.println("*** [CRITICO] Radiacao extremamente alta! Perigo a tripulacao! ***");
        } else if (alerta == Sensor.NIVEL_ALERTA) {
            System.out.println("** [ALERTA] Nivel de radiacao perigoso! **");
        } else if (alerta == Sensor.NIVEL_ATENCAO) {
            System.out.println("* [ATENCAO] Radiacao levemente elevada. *");
        } else {
            System.out.println("[NORMAL] Radiacao dentro dos limites seguros.");
        }
    }
}
