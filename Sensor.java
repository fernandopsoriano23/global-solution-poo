// Interface Sensor - define o "contrato" que todo sensor deve seguir
// Qualquer classe que implementar essa interface PRECISA ter esses metodos
public interface Sensor {

    // Constantes de nivel de alerta (public static final por padrao em interfaces)
    int NIVEL_ATENCAO  = 1;
    int NIVEL_ALERTA   = 2;
    int NIVEL_CRITICO  = 3;

    // Todo sensor deve conseguir ler um valor
    double lerValor();

    // Todo sensor deve conseguir verificar se esta funcionando
    boolean verificarFuncionamento();

    // Todo sensor deve informar qual e o seu tipo
    String getTipo();

    // Todo sensor deve conseguir verificar se o valor esta dentro do limite
    // e retornar o nivel de alerta (0 = normal, 1 = atencao, 2 = alerta, 3 = critico)
    int verificarAlerta();
}
