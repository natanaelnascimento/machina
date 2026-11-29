# Von Neuman Visual Simulator

Simulador educacional da arquitetura de von Neumann em Java Swing. Ele lê programas em assembly e mostra o caminho das instruções pelos componentes da CPU, incluindo a memória, os registradores e a unidade lógica e aritmética (ULA).

O projeto foi desenvolvido por Natanael Santos do Nascimento para a disciplina de Arquitetura de Computadores I da Universidade Federal de Sergipe (UFS), sob orientação do professor Marco Tulio Chella.

![Simulador executando uma soma, com a ULA ativa](docs/simulador.png)

## Compilar e executar

Use um JDK 17 ou superior e o Maven 3.9. Execute os comandos na pasta do projeto.

```sh
mvn clean package
java -jar target/von-newman-visual-simulator.jar
```

Em uma IDE Java com suporte a Maven, importe a pasta pelo `pom.xml` e execute a classe `Simulador`. O Maven baixa a biblioteca `AbsoluteLayout` usada pela interface Swing.

## Testar com um exemplo

1. Na janela principal, abra o [programa de soma](examples/soma.vn).
2. No editor, clique em **Compilar** para carregar o programa na memória.
3. Na janela principal, clique em **Iniciar o processamento** e acompanhe a execução.

O exemplo soma 2 e 3 na ULA. A compilação também grava `soma.vnm` na mesma pasta do código-fonte.

## Formatos de arquivo

- **Código-fonte (`.vn`)** — programa em assembly para editar e compilar.
- **Imagem de memória (`.vnm`)** — código de máquina e dados iniciais produzidos pela compilação. Cada linha contém uma palavra de 16 bits, até 64 palavras. Abra a imagem na janela principal para carregar a memória diretamente.

## Licença

O projeto é distribuído sob a [licença Apache 2.0](LICENSE). A atribuição está no arquivo [NOTICE](NOTICE).
