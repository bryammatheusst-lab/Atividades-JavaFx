package br.unipar.demo;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;


public class Atividade4 extends Application {

    private TextField campoNome;
    private TextField campoNota1;
    private TextField campoNota2;
    private TextField campoNota3;

    private Label labelResultado;

    @Override
    public void start(Stage palcoPrincipal) {
        palcoPrincipal.setTitle("Atividade 4 - Média Escolar");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.TOP_LEFT);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25));

        int linha = 0;

        grid.add(new Label("Nome do Aluno:"), 0, linha);
        campoNome = new TextField();
        campoNome.setPromptText("Ex: Cleiton");
        grid.add(campoNome, 1, linha++);

        grid.add(new Label("Nota 1:"), 0, linha);
        campoNota1 = new TextField();
        campoNota1.setPromptText("Ex: 7.5");
        grid.add(campoNota1, 1, linha++);

        grid.add(new Label("Nota 2:"), 0, linha);
        campoNota2 = new TextField();
        campoNota2.setPromptText("Ex: 8.0");
        grid.add(campoNota2, 1, linha++);

        grid.add(new Label("Nota 3:"), 0, linha);
        campoNota3 = new TextField();
        campoNota3.setPromptText("Ex: 6.5");
        grid.add(campoNota3, 1, linha++);

        Button btnCalcular = new Button("Calcular Média");
        btnCalcular.setMaxWidth(Double.MAX_VALUE);
        grid.add(btnCalcular, 0, linha++, 2, 1);

        labelResultado = new Label("Resultado da Média aparecerá aqui.");
        labelResultado.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        labelResultado.setWrapText(true);
        grid.add(labelResultado, 0, linha++, 2, 1);

        btnCalcular.setOnAction(e -> calcularMedia());

        Scene cena = new Scene(grid, 400, 300);
        palcoPrincipal.setScene(cena);
        palcoPrincipal.show();
    }


    private void calcularMedia() {
        String nome = campoNome.getText().trim();
        if (nome.isEmpty()) {
            labelResultado.setText("Erro: O campo Nome do Aluno é obrigatório.");
            labelResultado.setStyle("-fx-text-fill: red;");
            return;
        }

        try {
            double nota1 = Double.parseDouble(campoNota1.getText().replace(",", "."));
            double nota2 = Double.parseDouble(campoNota2.getText().replace(",", "."));
            double nota3 = Double.parseDouble(campoNota3.getText().replace(",", "."));

            if (nota1 < 0 || nota2 < 0 || nota3 < 0) {
                labelResultado.setText("Erro: As notas não podem ser negativas.");
                labelResultado.setStyle("-fx-text-fill: red;");
                return;
            }

            double media = (nota1 + nota2 + nota3) / 3.0;

            String situacao;
            String corSituacao;

            if (media >= 7.0) {
                situacao = "Aprovado";
                corSituacao = "green";
            } else if (media >= 4.0) {
                situacao = "Recuperação";
                corSituacao = "orange";
            } else { // Média < 4
                situacao = "Reprovado";
                corSituacao = "red";
            }

            String resultadoFinal = String.format(
                    "Aluno %s — média: %.1f — %s.",
                    nome, media, situacao
            );

            labelResultado.setText(resultadoFinal);
            labelResultado.setStyle(String.format("-fx-font-weight: bold; -fx-text-fill: %s;", corSituacao));

        } catch (NumberFormatException e) {
            labelResultado.setText("Erro: Por favor, insira valores numéricos válidos nas notas.");
            labelResultado.setStyle("-fx-text-fill: red;");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}