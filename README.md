
# Utilizando Stream.flatMap para processar uma lista de pontos de vários polígonos

Este projeto implementa uma aplicação desktop multiplataforma utilizando a biblioteca [OpenJFX](https://openjfx.io) de Java para desenhar e apresentar informações sobre diferentes polígonos.

O principal objetivo do projeto é treinar o uso de `Stream.flatMap` para processar uma lista de pontos pertencentes a vários polígonos, utilizando conceitos de programação funcional em Java.

## 1. Como utilizar o projeto

Para utilizar o projeto, crie uma cópia deste repositório clicando no botão **Fork**, localizado no canto superior direito da página.

**O botão só aparece se você estiver logado no GitHub.**

## 2. Pré-requisitos

Para compilar e executar o projeto, é necessário possuir:

- JDK 17 ou superior;
- Maven, caso não utilize o Maven Wrapper incluído no projeto;
- Uma IDE compatível com Java, como IntelliJ IDEA, ou outro ambiente de desenvolvimento Java.

## 3. Executando o projeto

Para executar a aplicação, abra o projeto no IntelliJ IDEA e utilize a opção Run.

Também é possível executar pelo terminal, na raiz do projeto.

**Windows:**

```bash
mvnw.cmd javafx:run
```

**Linux/macOS:**

```bash
./mvnw javafx:run
```

A aplicação apresenta diferentes polígonos desenhados a partir de listas de pontos, definidos pelas coordenadas X e Y na classe `PoligonosApp`.

## 4. Funcionalidades implementadas

O projeto apresenta as seguintes funcionalidades:

- Desenho de diferentes polígonos utilizando JavaFX;
- Cálculo do perímetro de cada polígono;
- Identificação do tipo de cada polígono de acordo com sua quantidade de lados;
- Exibição da quantidade de lados de cada polígono;
- Apresentação individual do perímetro correspondente a cada polígono.

### Informações individuais

Para cada polígono, a aplicação apresenta:

- Sua identificação;
- Seu tipo, como triângulo, quadrilátero, pentágono ou hexágono;
- Sua quantidade de lados;
- Seu perímetro calculado.

As informações são organizadas individualmente, facilitando a associação entre o desenho e seus respectivos dados.

## 5. Utilização de Stream.flatMap

O principal objetivo técnico do projeto é utilizar `Stream.flatMap` para processar os pontos de vários polígonos.

O cálculo dos perímetros utiliza uma lista de polígonos, em que cada polígono possui sua própria lista de pontos.

Para calcular o perímetro, o programa percorre os pontos de cada polígono, identifica o próximo ponto e calcula a distância entre eles.

O `flatMap` é utilizado para transformar cada índice em um fluxo contendo a distância entre dois pontos consecutivos. Posteriormente, `mapToDouble` e `sum()` são utilizados para obter o perímetro total de cada polígono.

Também é realizado o fechamento do polígono, conectando o último ponto ao primeiro, garantindo que todos os lados sejam considerados no cálculo.

## 6. Testando a implementação

Para confirmar o funcionamento das funcionalidades, execute os testes automatizados por meio da IDE.

No IntelliJ IDEA, por exemplo, é possível clicar com o botão direito no projeto e selecionar **Run All Tests**.

Também é possível executar os testes pelo terminal.

**Windows:**

```bash
mvnw.cmd test
```

**Linux/macOS:**

```bash
./mvnw test
```

Os testes verificam:

- Os valores dos perímetros calculados;
- A identificação dos tipos dos polígonos;
- A imutabilidade das listas retornadas pelos métodos.

## 7. Detalhes sobre a modelagem do projeto

Os pontos de cada polígono são definidos no atributo `listaPontosPoligonos`, na classe `PoligonosApp`.

O desenho dos polígonos é realizado utilizando a classe `Polygon`, pertencente ao pacote `javafx.scene.shape` da biblioteca OpenJFX.

Essa classe não possui implementação própria para calcular perímetros ou identificar o tipo de um polígono. Por isso, essas operações são implementadas na aplicação.

Em um projeto real, seria possível criar uma classe `Poligono` que estendesse `Polygon` e encapsulasse os métodos de cálculo de perímetro e identificação do tipo.

Nesse cenário, cada objeto poderia realizar suas próprias operações, tornando desnecessário o uso de `Stream.flatMap` para processar os pontos de vários polígonos.

Entretanto, como o objetivo deste projeto é praticar o uso de `Stream.flatMap`, optou-se por manter os pontos organizados em listas e realizar o processamento utilizando a API de Streams do Java.
