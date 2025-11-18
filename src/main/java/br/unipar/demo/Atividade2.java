package br.unipar.demo;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class Atividade2 extends Application {

    private TextField campoTemperatura;
    private Label labelResultado;

    @Override
    public void start(Stage palcoPrincipal) {
        palcoPrincipal.setTitle("Atividade 2 - Conversor de Temperatura");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25));

        grid.add(new Label("Temperatura:"), 0, 0);
        campoTemperatura = new TextField();
        campoTemperatura.setPromptText("Ex: 30");
        grid.add(campoTemperatura, 1, 0, 2, 1);

        Button btnParaFahrenheit = new Button("Converter para °F");
        Button btnParaCelsius = new Button("Converter para °C");

        btnParaFahrenheit.setMaxWidth(Double.MAX_VALUE);
        btnParaCelsius.setMaxWidth(Double.MAX_VALUE);

        HBox hboxBotoes = new HBox(10);
        hboxBotoes.getChildren().addAll(btnParaFahrenheit, btnParaCelsius);
        grid.add(hboxBotoes, 0, 1, 3, 1);

        labelResultado = new Label("Resultado: ");
        labelResultado.setStyle("-fx-font-weight: bold; -fx-padding: 10 0 0 0;");
        grid.add(labelResultado, 0, 2, 3, 1);

        btnParaFahrenheit.setOnAction(e -> converterPara("F"));
        btnParaCelsius.setOnAction(e -> converterPara("C"));

        Scene cena = new Scene(grid);
        palcoPrincipal.setScene(cena);
        palcoPrincipal.show();
    }


    private void converterPara(String escalaDestino) {
        try {
            String textoEntrada = campoTemperatura.getText().replace(",", ".");
            double valorEntrada = Double.parseDouble(textoEntrada);
            double resultado = 0;
            String unidadeSaida = "";

            if (escalaDestino.equals("F")) {
                resultado = valorEntrada * 1.8 + 32;
                unidadeSaida = "°F";

            } else if (escalaDestino.equals("C")) {
                resultado = (valorEntrada - 32) / 1.8;
                unidadeSaida = "°C";
            }

            labelResultado.setText(String.format("Resultado: %.2f%s", resultado, unidadeSaida));

        } catch (NumberFormatException e) {
            labelResultado.setText("Resultado: Erro! Insira um valor numérico válido.");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}