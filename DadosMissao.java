// Classe DadosMissao - demonstra encapsulamento
// Todos os atributos sao privados e acessados apenas por getters/setters
public class DadosMissao {

    // Dados gerais (acesso livre)
    private String nomeMissao;
    private String trajetoria;
    private int numTripulantes;
    private double nivelCombustivel; // porcentagem de 0 a 100

    // Dados sensiveis (precisam de senha para acessar)
    private double coordenadaX;
    private double coordenadaY;
    private String codigoAcesso; // a propria senha

    // Construtor
    public DadosMissao(String nomeMissao, String codigoAcesso) {
        this.nomeMissao = nomeMissao;
        this.codigoAcesso = codigoAcesso;
        this.trajetoria = "Nao definida";
        this.numTripulantes = 0;
        this.nivelCombustivel = 100.0;
        this.coordenadaX = 0.0;
        this.coordenadaY = 0.0;
    }

    // ==================== GETTERS E SETTERS COMUNS ====================

    public String getNomeMissao() {
        return nomeMissao;
    }

    public void setNomeMissao(String nomeMissao) {
        if (nomeMissao != null && !nomeMissao.isEmpty()) {
            this.nomeMissao = nomeMissao;
        } else {
            System.out.println("Erro: nome da missao nao pode ser vazio.");
        }
    }

    public String getTrajetoria() {
        return trajetoria;
    }

    public void setTrajetoria(String trajetoria) {
        if (trajetoria != null && !trajetoria.isEmpty()) {
            this.trajetoria = trajetoria;
        } else {
            System.out.println("Erro: trajetoria invalida.");
        }
    }

    public int getNumTripulantes() {
        return numTripulantes;
    }

    // Validacao: nao pode ter numero negativo de tripulantes
    public void setNumTripulantes(int numTripulantes) {
        if (numTripulantes >= 0) {
            this.numTripulantes = numTripulantes;
        } else {
            System.out.println("Erro: numero de tripulantes nao pode ser negativo.");
        }
    }

    public double getNivelCombustivel() {
        return nivelCombustivel;
    }

    // Validacao: combustivel deve ser entre 0 e 100
    public void setNivelCombustivel(double nivel) {
        if (nivel >= 0 && nivel <= 100) {
            this.nivelCombustivel = nivel;

            // Alerta automatico quando combustivel esta baixo
            if (nivelCombustivel < 20) {
                System.out.println("*** [ALERTA CRITICO] Combustivel abaixo de 20%! Nivel atual: "
                        + nivelCombustivel + "% ***");
            }
        } else {
            System.out.println("Erro: nivel de combustivel deve estar entre 0 e 100.");
        }
    }

    // ==================== DADOS SENSIVEIS (precisam de senha) ====================

    // Para ler as coordenadas, precisa informar o codigo de acesso
    public double getCoordenadaX(String senha) {
        if (senha.equals(this.codigoAcesso)) {
            return coordenadaX;
        } else {
            System.out.println("Acesso negado! Codigo incorreto.");
            return -1; // valor invalido para indicar erro
        }
    }

    public double getCoordenadaY(String senha) {
        if (senha.equals(this.codigoAcesso)) {
            return coordenadaY;
        } else {
            System.out.println("Acesso negado! Codigo incorreto.");
            return -1;
        }
    }

    // Para alterar as coordenadas, tambem precisa da senha
    public void setCoordenadas(double x, double y, String senha) {
        if (senha.equals(this.codigoAcesso)) {
            this.coordenadaX = x;
            this.coordenadaY = y;
            System.out.println("Coordenadas atualizadas com sucesso.");
        } else {
            System.out.println("Acesso negado! Nao foi possivel atualizar as coordenadas.");
        }
    }

    // Exibe os dados da missao (sem mostrar coordenadas nem a senha)
    public void exibirDados() {
        System.out.println("========== DADOS DA MISSAO ==========");
        System.out.println("Missao:        " + nomeMissao);
        System.out.println("Trajetoria:    " + trajetoria);
        System.out.println("Tripulantes:   " + numTripulantes);
        System.out.println("Combustivel:   " + nivelCombustivel + "%");
        System.out.println("Coordenadas:   [PROTEGIDAS - requer senha]");
        System.out.println("=====================================");
    }
}
