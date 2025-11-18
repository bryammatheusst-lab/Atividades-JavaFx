package br.unipar.demo;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Atividade7 extends Application {

    private Circle luzVermelha;
    private Circle luzAmarela;
    private Circle luzVerde;

    private Timeline timeline;
    private int estadoAtual = 0;

    private Button btnIniciar;
    private Button btnParar;

    private static final double RAIO = 30;
    private static final Color COR_APAGADA = Color.LIGHTGREY;
    private static final double TEMPO_SEGUNDOS = 2.0;

    @Override
    public void start(Stage palcoPrincipal) {
        palcoPrincipal.setTitle("Atividade 7 - Simulador de Semáforo");

        luzVermelha = new Circle(RAIO, Color.RED);
        luzAmarela = new Circle(RAIO, COR_APAGADA);
        luzVerde = new Circle(RAIO, COR_APAGADA);

        configurarLuzes(true, false, false);

        VBox semaforoBox = new VBox(10, luzVermelha, luzAmarela, luzVerde);
        semaforoBox.setAlignment(Pos.CENTER);
        semaforoBox.setPadding(new Insets(20));
        semaforoBox.setStyle("-fx-border-color: black; -fx-border-width: 2; -fx-background-color: #333333;");

        btnIniciar = new Button("Iniciar");
        btnParar = new Button("Parar");
        btnParar.setDisable(true);

        HBox buttonBox = new HBox(15, btnIniciar, btnParar);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(10));

        timeline = new Timeline(
                new KeyFrame(Duration.seconds(TEMPO_SEGUNDOS), e -> mudarEstado())
        );
        timeline.setCycleCount(Timeline.INDEFINITE);

        btnIniciar.setOnAction(e -> {
            timeline.play();
            btnIniciar.setDisable(true);
            btnParar.setDisable(false);
        });

        btnParar.setOnAction(e -> {
            timeline.stop();
            btnIniciar.setDisable(false);
            btnParar.setDisable(true);
        });

        VBox layoutPrincipal = new VBox(20, semaforoBox, buttonBox);
        layoutPrincipal.setAlignment(Pos.CENTER);

        Scene cena = new Scene(layoutPrincipal, 200, 450);
        palcoPrincipal.setScene(cena);
        palcoPrincipal.show();
    }


    private void mudarEstado() {
        if (estadoAtual == 0) {
            configurarLuzes(false, false, true);
            estadoAtual = 1;
        } else if (estadoAtual == 1) {
            configurarLuzes(false, true, false);
            estadoAtual = 2;
        } else {
            configurarLuzes(true, false, false);
            estadoAtual = 0;
        }
    }


    private void configurarLuzes(boolean vermelha, boolean amarela, boolean verde) {
        luzVermelha.setFill(vermelha ? Color.RED : COR_APAGADA);
        luzAmarela.setFill(amarela ? Color.YELLOW : COR_APAGADA);
        luzVerde.setFill(verde ? Color.GREEN : COR_APAGADA);
    }

    public static void main(String[] args) {
        launch(args);
    }
}