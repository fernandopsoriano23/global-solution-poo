# Plataforma de Monitoramento Espacial
**Global Solution 2026 - Programação Orientada a Objetos**

## Como Rodar o Projeto

### Requisito: instalar o JDK

Para rodar esse programa, você precisa ter o **JDK (Java Development Kit)** instalado.

1. Acesse: https://www.oracle.com/java/technologies/downloads/#jdk21-windows
2. Em **Windows**, clique em **x64 Installer** (arquivo `.msi`)
3. Instale normalmente (Next → Next → Install)

Para verificar se está instalado corretamente, abra o terminal e digite:
```
javac -version
```
Se aparecer a versão, está pronto.

---

### Compilar e Executar

1. Abra o terminal na pasta `projeto-espacial`
2. Compile todos os arquivos:
```
javac *.java
```
3. Execute o programa:
```
java SistemaMonitoramento
```

---

## Funcionalidades do Sistema

- **Verificar Sensores** — lê temperatura, pressão e radiação em tempo real (simulado)
- **Controlar Propulsão** — liga/desliga e acelera os motores químico e elétrico
- **Dados da Missão** — gerencia informações da missão (coordenadas protegidas por senha: `1234`)
- **Simular Alertas** — verifica automaticamente se algum sensor passou do limite
- **Status Completo** — exibe um resumo geral de todo o sistema

---

## Estrutura dos Arquivos

```
projeto-espacial/
├── ComponenteEspacial.java   (classe abstrata)
├── Sensor.java               (interface)
├── SensorTemperatura.java    (implementa Sensor)
├── SensorPressao.java        (implementa Sensor)
├── SensorRadiacao.java       (implementa Sensor)
├── DadosMissao.java          (encapsulamento)
├── SistemaPropulsao.java     (classe abstrata)
├── PropulsaoQuimica.java     (herda de SistemaPropulsao)
├── PropulsaoEletrica.java    (herda de SistemaPropulsao)
└── SistemaMonitoramento.java (classe principal com menu)
```
