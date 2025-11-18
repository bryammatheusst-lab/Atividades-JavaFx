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
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.Random;

public class Atividade8 extends Application {

    private int numeroSorteado;
    private Random random = new Random();

    private TextField campoTentativa;
    private Label labelResultado;
    private Button btnVerificar;
    private Button btnTentarNovamente;

    @Override
    public void start(Stage palcoPrincipal) {
        palcoPrincipal.setTitle("Atividade 8 - Jogo de Adivinhação");

        sortearNovoNumero();

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(15);
        grid.setPadding(new Insets(25));

        int linha = 0;

        Label labelInstrucao = new Label("Adivinhe um número entre 1 e 10:");
        labelInstrucao.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        grid.add(labelInstrucao, 0, linha++, 2, 1);

        campoTentativa = new TextField();
        campoTentativa.setPromptText("Seu palpite (1-10)");
        campoTentativa.setMaxWidth(150);
        grid.add(campoTentativa, 0, linha, 1, 1);

        btnVerificar = new Button("Verificar");
        btnTentarNovamente = new Button("Novo Jogo");
        btnTentarNovamente.setDisable(true);

        HBox hboxBotoes = new HBox(10, btnVerificar, btnTentarNovamente);
        hboxBotoes.setAlignment(Pos.CENTER_LEFT);
        grid.add(hboxBotoes, 1, linha++, 1, 1);

        labelResultado = new Label("Faça sua primeira tentativa.");
        labelResultado.setWrapText(true);
        grid.add(labelResultado, 0, linha++, 2, 1);

        btnVerificar.setOnAction(e -> verificarTentativa());
        btnTentarNovamente.setOnAction(e -> {
            sortearNovoNumero();
            resetUI();
        });

        Scene cena = new Scene(grid, 400, 250);
        palcoPrincipal.setScene(cena);
        palcoPrincipal.show();
    }


    private void sortearNovoNumero() {
        numeroSorteado = random.nextInt(10) + 1;
        System.out.println("DEBUG: Novo número sorteado é " + numeroSorteado);
    }


    private void resetUI() {
        campoTentativa.clear();
        campoTentativa.setDisable(false);
        btnVerificar.setDisable(false);
        btnTentarNovamente.setDisable(true);
        labelResultado.setText("Novo jogo iniciado! Adivinhe...");
        labelResultado.setStyle("-fx-text-fill: black;");
    }


    private void verificarTentativa() {
        try {
            int tentativa = Integer.parseInt(campoTentativa.getText());

            if (tentativa < 1 || tentativa > 10) {
                labelResultado.setText("Erro! Digite um número válido entre 1 e 10.");
                labelResultado.setStyle("-fx-text-fill: orange;");
                return;
            }

            if (tentativa == numeroSorteado) {
                labelResultado.setText("🎉 Acertou! O número secreto era " + numeroSorteado + ".");
                labelResultado.setStyle("-fx-font-weight: bold; -fx-text-fill: green;");

                finalizarRodada(true);

            } else {
                String mensagem;
                if (tentativa < numeroSorteado) {
                    mensagem = "Errou! O número é MAIOR que " + tentativa + ". Tente de novo.";
                } else {
                    mensagem = "Errou! O número é MENOR que " + tentativa + ". Tente de novo.";
                }

                labelResultado.setText(mensagem);
                labelResultado.setStyle("-fx-font-weight: normal; -fx-text-fill: blue;");
            }

        } catch (NumberFormatException e) {
            labelResultado.setText("Erro! Digite um número válido.");
            labelResultado.setStyle("-fx-text-fill: red;");
        }
    }


    private void finalizarRodada(boolean acertou) {
        if (acertou) {
            campoTentativa.setDisable(true);
            btnVerificar.setDisable(true);
            btnTentarNovamente.setDisable(false);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}