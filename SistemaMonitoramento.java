import java.util.Scanner;

// Classe principal com o menu interativo
public class SistemaMonitoramento {

    // Objetos globais do sistema
    static SensorTemperatura sensorTemp   = new SensorTemperatura("ST-001");
    static SensorPressao     sensorPress  = new SensorPressao("SP-001");
    static SensorRadiacao    sensorRad    = new SensorRadiacao("SR-001");

    static PropulsaoQuimica  propQuimica  = new PropulsaoQuimica(10000.0);
    static PropulsaoEletrica propEletrica = new PropulsaoEletrica();

    static DadosMissao dadosMissao = new DadosMissao("Missao Apolo X", "1234");

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Liga todos os sensores ao iniciar
        sensorTemp.ligar();
        sensorPress.ligar();
        sensorRad.ligar();

        // Configura dados iniciais da missao
        dadosMissao.setNumTripulantes(3);
        dadosMissao.setTrajetoria("Terra -> Lua -> Marte");
        dadosMissao.setCoordenadas(12345.67, 89012.34, "1234");

        System.out.println("============================================");
        System.out.println("  PLATAFORMA DE MONITORAMENTO ESPACIAL");
        System.out.println("  Estacao Espacial FIAP - v1.0");
        System.out.println("============================================");
        System.out.println();

        int opcao = -1;

        // Loop principal do programa
        while (opcao != 0) {
            exibirMenu();
            System.out.print("Escolha uma opcao: ");
            opcao = scanner.nextInt();
            System.out.println();

            switch (opcao) {
                case 1:
                    menuSensores();
                    break;
                case 2:
                    menuPropulsao();
                    break;
                case 3:
                    menuDadosMissao();
                    break;
                case 4:
                    simularAlertas();
                    break;
                case 5:
                    exibirStatusCompleto();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema... Boa viagem!");
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }
            System.out.println();
        }

        scanner.close();
    }

    // ==================== MENU PRINCIPAL ====================

    static void exibirMenu() {
        System.out.println("========== MENU PRINCIPAL ==========");
        System.out.println("1 - Verificar Sensores");
        System.out.println("2 - Controlar Propulsao");
        System.out.println("3 - Gerenciar Dados da Missao");
        System.out.println("4 - Simular Alertas");
        System.out.println("5 - Exibir Status Completo");
        System.out.println("0 - Sair");
        System.out.println("====================================");
    }

    // ==================== SUBMENU SENSORES ====================

    static void menuSensores() {
        System.out.println("===== CONTROLE DE SENSORES =====");
        System.out.println("1 - Ler todos os sensores");
        System.out.println("2 - Verificar Sensor de Temperatura");
        System.out.println("3 - Verificar Sensor de Pressao");
        System.out.println("4 - Verificar Sensor de Radiacao");
        System.out.println("0 - Voltar");
        System.out.print("Opcao: ");

        int opcao = scanner.nextInt();
        System.out.println();

        switch (opcao) {
            case 1:
                System.out.println("--- Lendo todos os sensores ---");
                sensorTemp.verificarStatus();
                System.out.println();
                sensorPress.verificarStatus();
                System.out.println();
                sensorRad.verificarStatus();
                break;
            case 2:
                sensorTemp.verificarStatus();
                break;
            case 3:
                sensorPress.verificarStatus();
                break;
            case 4:
                sensorRad.verificarStatus();
                break;
            case 0:
                break;
            default:
                System.out.println("Opcao invalida.");
        }
    }

    // ==================== SUBMENU PROPULSAO ====================

    static void menuPropulsao() {
        System.out.println("===== CONTROLE DE PROPULSAO =====");
        System.out.println("1 - Ligar Propulsao Quimica");
        System.out.println("2 - Desligar Propulsao Quimica");
        System.out.println("3 - Acelerar (Propulsao Quimica)");
        System.out.println("4 - Ligar Propulsao Eletrica");
        System.out.println("5 - Desligar Propulsao Eletrica");
        System.out.println("6 - Acelerar (Propulsao Eletrica)");
        System.out.println("7 - Recarregar Paineis Solares");
        System.out.println("8 - Status dos Sistemas de Propulsao");
        System.out.println("0 - Voltar");
        System.out.print("Opcao: ");

        int opcao = scanner.nextInt();
        System.out.println();

        switch (opcao) {
            case 1:
                propQuimica.ligar();
                break;
            case 2:
                propQuimica.desligar();
                break;
            case 3:
                System.out.print("Informe a potencia (0-100): ");
                int pot1 = scanner.nextInt();
                propQuimica.acelerar(pot1);
                break;
            case 4:
                propEletrica.ligar();
                break;
            case 5:
                propEletrica.desligar();
                break;
            case 6:
                System.out.print("Informe a potencia (0-100): ");
                int pot2 = scanner.nextInt();
                propEletrica.acelerar(pot2);
                break;
            case 7:
                propEletrica.recarregarPaineisSolares();
                break;
            case 8:
                System.out.println("--- Propulsao Quimica ---");
                propQuimica.exibirStatus();
                System.out.println();
                System.out.println("--- Propulsao Eletrica ---");
                propEletrica.exibirStatus();
                break;
            case 0:
                break;
            default:
                System.out.println("Opcao invalida.");
        }
    }

    // ==================== SUBMENU DADOS DA MISSAO ====================

    static void menuDadosMissao() {
        System.out.println("===== DADOS DA MISSAO =====");
        System.out.println("1 - Ver dados da missao");
        System.out.println("2 - Ver coordenadas (requer senha)");
        System.out.println("3 - Atualizar nivel de combustivel");
        System.out.println("4 - Atualizar numero de tripulantes");
        System.out.println("0 - Voltar");
        System.out.print("Opcao: ");

        int opcao = scanner.nextInt();
        System.out.println();

        switch (opcao) {
            case 1:
                dadosMissao.exibirDados();
                break;
            case 2:
                System.out.print("Digite o codigo de acesso: ");
                String senha = scanner.next();
                double x = dadosMissao.getCoordenadaX(senha);
                double y = dadosMissao.getCoordenadaY(senha);
                if (x != -1) {
                    System.out.println("Coordenada X: " + x);
                    System.out.println("Coordenada Y: " + y);
                }
                break;
            case 3:
                System.out.print("Novo nivel de combustivel (0-100): ");
                double nivel = scanner.nextDouble();
                dadosMissao.setNivelCombustivel(nivel);
                System.out.println("Nivel atualizado para: " + nivel + "%");
                break;
            case 4:
                System.out.print("Numero de tripulantes: ");
                int trip = scanner.nextInt();
                dadosMissao.setNumTripulantes(trip);
                System.out.println("Tripulantes atualizados: " + trip);
                break;
            case 0:
                break;
            default:
                System.out.println("Opcao invalida.");
        }
    }

    // ==================== SIMULACAO DE ALERTAS ====================

    static void simularAlertas() {
        System.out.println("===== SIMULANDO ALERTAS DO SISTEMA =====");
        System.out.println("Verificando todos os sensores...");
        System.out.println();

        // Array polimórfico - todos sao do tipo Sensor (interface)
        Sensor[] sensores = { sensorTemp, sensorPress, sensorRad };
        String[] nomes = { "Temperatura", "Pressao", "Radiacao" };

        boolean tudoOk = true;

        for (int i = 0; i < sensores.length; i++) {
            double valor = sensores[i].lerValor();
            int alerta = sensores[i].verificarAlerta();

            String prefixo = nomes[i];

            if (alerta == Sensor.NIVEL_CRITICO) {
                System.out.println("*** [CRITICO] " + prefixo + " = " + valor + " - ACAO IMEDIATA NECESSARIA! ***");
                tudoOk = false;
            } else if (alerta == Sensor.NIVEL_ALERTA) {
                System.out.println("** [ALERTA] " + prefixo + " = " + valor + " - Verificar sistema! **");
                tudoOk = false;
            } else if (alerta == Sensor.NIVEL_ATENCAO) {
                System.out.println("* [ATENCAO] " + prefixo + " = " + valor + " - Monitorar. *");
                tudoOk = false;
            } else {
                System.out.println("[OK] " + prefixo + " = " + valor + " - Normal.");
            }
        }

        System.out.println();
        if (tudoOk) {
            System.out.println("Todos os sistemas estao normais. Boa viagem!");
        } else {
            System.out.println("Atencao: alguns sistemas precisam de verificacao!");
        }
    }

    // ==================== STATUS COMPLETO ====================

    static void exibirStatusCompleto() {
        System.out.println("========================================");
        System.out.println("        STATUS COMPLETO DO SISTEMA");
        System.out.println("========================================");

        System.out.println("\n[DADOS DA MISSAO]");
        dadosMissao.exibirDados();

        System.out.println("\n[SENSORES]");
        System.out.println(sensorTemp.toString());
        System.out.println(sensorPress.toString());
        System.out.println(sensorRad.toString());

        System.out.println("\n[PROPULSAO]");
        propQuimica.exibirStatus();
        System.out.println();
        propEletrica.exibirStatus();

        System.out.println("========================================");
    }
}
