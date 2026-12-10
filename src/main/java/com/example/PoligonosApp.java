package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.stage.Stage;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class PoligonosApp extends Application {

    private final List<List<Point>> listaPontosPoligonos = List.of(
        // Definição dos polígonos
        List.of(new Point(50, 50), new Point(150, 50), new Point(150, 150), new Point(50, 150)),  // Quadrado
        List.of(new Point(200, 50), new Point(400, 50), new Point(400, 100), new Point(200, 100)), // Retângulo
        List.of(new Point(300, 250), new Point(350, 150), new Point(400, 250)),                    // Triângulo
        List.of(new Point(200, 250), new Point(250, 300), new Point(250, 350), new Point(150, 350), new Point(150, 300)), // Pentágono
        List.of(new Point(320, 270), new Point(370, 320), new Point(370, 370), new Point(320, 420), new Point(270, 370), new Point(270, 320)) // Hexágono
    );

    // Estrutura que reúne as informações de cada polígono.
    private record InformacaoPoligono(
        String tipo,
        int quantidadeLados,
        double perimetro
    ) {}

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        Pane pane = new Pane();
        Scene scene = new Scene(pane, 1000, 600);

        // Desenha os polígonos utilizando Stream API.
        listaPontosPoligonos.stream()
            .map(this::criarPoligono)
            .forEach(pane.getChildren()::add);

        // Adiciona o painel com as informações individuais.
        pane.getChildren().add(criarPainelInformacoes());

        primaryStage.setTitle("Desenho de Polígonos");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private Polygon criarPoligono(List<Point> pontos) {

        Polygon polygon = new Polygon();

        pontos.forEach(p ->
            polygon.getPoints().addAll(p.x(), p.y())
        );

        polygon.setFill(Color.GREEN);
        polygon.setStroke(Color.RED);

        return polygon;
    }

    // Cria o painel que apresenta as informações de cada polígono.
    private VBox criarPainelInformacoes() {

        VBox painel = new VBox(15);

        painel.setLayoutX(450);
        painel.setLayoutY(50);
        painel.setStyle(
            "-fx-padding: 15;" +
            "-fx-background-color: #f4f4f4;" +
            "-fx-border-color: #cccccc;" +
            "-fx-border-radius: 5;" +
            "-fx-background-radius: 5;"
        );

        Label titulo = new Label("Informações dos polígonos");
        titulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        painel.getChildren().add(titulo);

        List<InformacaoPoligono> informacoes = informacoesPoligonos();

        // Cria uma seção de informações para cada polígono.
        IntStream.range(0, informacoes.size())
            .mapToObj(indice -> {

                InformacaoPoligono info = informacoes.get(indice);

                VBox item = new VBox(5);

                Label identificacao = new Label(
                    "Polígono " + (indice + 1) + ": " +
                    info.tipo() + " (" + info.quantidadeLados() + " lados)"
                );

                Label perimetro = new Label(
                    String.format("Perímetro: %.2f", info.perimetro())
                );

                item.getChildren().addAll(identificacao, perimetro);

                return item;
            })
            .forEach(painel.getChildren()::add);

        return painel;
    }

    // Reúne o tipo, a quantidade de lados e o perímetro de cada polígono.
    private List<InformacaoPoligono> informacoesPoligonos() {

        List<Double> perimetrosCalculados = perimetros();
        List<String> tipos = tipoPoligonos();

        return IntStream.range(0, listaPontosPoligonos.size())
            .mapToObj(indice -> new InformacaoPoligono(
                tipos.get(indice),
                listaPontosPoligonos.get(indice).size(),
                perimetrosCalculados.get(indice)
            ))
            .toList();
    }

    // Calcula os perímetros utilizando Stream e flatMap.
    public List<Double> perimetros() {

        return listaPontosPoligonos.stream()
            .map(pontos ->
                IntStream.range(0, pontos.size())
                    .boxed()
                    .flatMap(indice -> {

                        Point atual = pontos.get(indice);

                        // O módulo garante o fechamento do polígono,
                        // conectando o último ponto ao primeiro.
                        Point proximo = pontos.get(
                            (indice + 1) % pontos.size()
                        );

                        return Stream.of(new Point(atual, proximo));
                    })
                    .mapToDouble(Point::distance)
                    .sum()
            )
            .toList();
    }

    // Identifica o tipo de cada polígono pela quantidade de lados.
    public List<String> tipoPoligonos() {

        return listaPontosPoligonos.stream()
            .map(pontos -> switch (pontos.size()) {
                case 3 -> "Triângulo";
                case 4 -> "Quadrilátero";
                case 5 -> "Pentágono";
                case 6 -> "Hexágono";
                case 7 -> "Heptágono";
                case 8 -> "Octógono";
                case 9 -> "Eneágono";
                case 10 -> "Decágono";
                default -> "Polígono";
            })
            .toList();
    }
}
