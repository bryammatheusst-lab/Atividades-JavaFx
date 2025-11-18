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

public class Atividade1 extends Application {

    private TextField campoNumero1;
    private TextField campoNumero2;
    private Label labelResultado;

    @Override
    public void start(Stage palcoPrincipal) {
        palcoPrincipal.setTitle("Calculadora Básica");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25));

        grid.add(new Label("Número 1:"), 0, 0);
        campoNumero1 = new TextField();
        grid.add(campoNumero1, 1, 0);

        grid.add(new Label("Número 2:"), 0, 1);
        campoNumero2 = new TextField();
        grid.add(campoNumero2, 1, 1);

        Button btnSoma = new Button("+");
        Button btnSubtracao = new Button("-");
        Button btnMultiplicacao = new Button("×");
        Button btnDivisao = new Button("÷");

        String btnStyle = "-fx-min-width: 40px;";
        btnSoma.setStyle(btnStyle);
        btnSubtracao.setStyle(btnStyle);
        btnMultiplicacao.setStyle(btnStyle);
        btnDivisao.setStyle(btnStyle);

        HBox hboxBotoes = new HBox(10);
        hboxBotoes.setAlignment(Pos.CENTER);
        hboxBotoes.getChildren().addAll(btnSoma, btnSubtracao, btnMultiplicacao, btnDivisao);
        grid.add(hboxBotoes, 0, 2, 2, 1);

        labelResultado = new Label("Resultado: ");
        labelResultado.setStyle("-fx-font-weight: bold; -fx-text-fill: #333333;");
        grid.add(labelResultado, 0, 3, 2, 1);

        btnSoma.setOnAction(e -> calcular('+'));
        btnSubtracao.setOnAction(e -> calcular('-'));
        btnMultiplicacao.setOnAction(e -> calcular('*'));
        btnDivisao.setOnAction(e -> calcular('/'));

        Scene cena = new Scene(grid);
        palcoPrincipal.setScene(cena);
        palcoPrincipal.show();
    }

    private void calcular(char operacao) {
        try {
            double num1 = Double.parseDouble(campoNumero1.getText().replace(",", "."));
            double num2 = Double.parseDouble(campoNumero2.getText().replace(",", "."));
            double resultado = 0;

            switch (operacao) {
                case '+': resultado = num1 + num2; break;
                case '-': resultado = num1 - num2; break;
                case '*': resultado = num1 * num2; break;
                case '/':
                    if (num2 == 0) {
                        labelResultado.setText("Resultado: Erro! Divisão por zero.");
                        return;
                    }
                    resultado = num1 / num2;
                    break;
            }

            labelResultado.setText(String.format("Resultado: %.2f", resultado));

        } catch (NumberFormatException e) {
            labelResultado.setText("Resultado: Erro! Insira números válidos.");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}