import java.util.Random;

// SensorPressao herda de ComponenteEspacial e implementa a interface Sensor
public class SensorPressao extends ComponenteEspacial implements Sensor {

    // Limites de pressao (em kPa - quilopascal)
    private double limiteAtencao = 110.0;
    private double limiteAlerta  = 130.0;
    private double limiteCritico = 150.0;
    private double limiteMinimo  = 70.0; // pressao muito baixa tambem e perigosa

    private double valorAtual;
    private Random random;

    public SensorPressao(String id) {
        super(id, "Sensor de Pressao");
        this.random = new Random();
        this.valorAtual = 101.325; // pressao atmosferica normal em kPa
    }

    @Override
    public double lerValor() {
        // Simula variacao de pressao de -3 a +3 kPa
        valorAtual = valorAtual + (random.nextDouble() * 6) - 3;

        // Garante que a pressao nao fica negativa
        if (valorAtual < 0) {
            valorAtual = 0;
        }

        return Math.round(valorAtual * 100.0) / 100.0;
    }

    @Override
    public boolean verificarFuncionamento() {
        return isStatus() && valorAtual >= 0;
    }

    @Override
    public String getTipo() {
        return "Pressao";
    }

    @Override
    public int verificarAlerta() {
        // Pressao muito baixa tambem e critica
        if (valorAtual < limiteMinimo) {
            return Sensor.NIVEL_CRITICO;
        }

        if (valorAtual >= limiteCritico) {
            return Sensor.NIVEL_CRITICO;
        } else if (valorAtual >= limiteAlerta) {
            return Sensor.NIVEL_ALERTA;
        } else if (valorAtual >= limiteAtencao) {
            return Sensor.NIVEL_ATENCAO;
        }
        return 0; // normal
    }

    @Override
    public void verificarStatus() {
        System.out.println("=== Status: " + getNome() + " ===");
        System.out.println("Valor atual: " + lerValor() + " kPa");
        System.out.println("Funcionando: " + (verificarFuncionamento() ? "SIM" : "NAO"));

        int alerta = verificarAlerta();
        if (alerta == Sensor.NIVEL_CRITICO) {
            System.out.println("*** [CRITICO] Pressao em nivel perigoso! ***");
        } else if (alerta == Sensor.NIVEL_ALERTA) {
            System.out.println("** [ALERTA] Pressao fora do normal! **");
        } else if (alerta == Sensor.NIVEL_ATENCAO) {
            System.out.println("* [ATENCAO] Pressao levemente elevada. *");
        } else {
            System.out.println("[NORMAL] Pressao dentro dos limites.");
        }
    }
}
