package br.unipar.demo;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Atividade9 extends Application {

    private static final double TARIFA_RESIDENCIAL = 0.60;
    private static final double TARIFA_COMERCIAL = 0.48;
    private static final double TARIFA_INDUSTRIAL = 0.75;

    private TextField campoNomeCliente;
    private TextField campoConsumo;
    private ComboBox<String> comboTipoResidencia;

    private Label labelResultado;

    @Override
    public void start(Stage palcoPrincipal) {
        palcoPrincipal.setTitle("Atividade 9 - Simulador de Conta de Luz");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER_LEFT);
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setPadding(new Insets(25));

        int linha = 0;

        grid.add(new Label("Nome do Cliente:"), 0, linha);
        campoNomeCliente = new TextField();
        campoNomeCliente.setPromptText("Ex: Ana");
        grid.add(campoNomeCliente, 1, linha++);

        grid.add(new Label("Consumo (kWh):"), 0, linha);
        campoConsumo = new TextField();
        campoConsumo.setPromptText("Ex: 350");
        grid.add(campoConsumo, 1, linha++);

        grid.add(new Label("Tipo de Tarifa:"), 0, linha);
        comboTipoResidencia = new ComboBox<>();
        comboTipoResidencia.setPromptText("Selecione o Tipo");
        comboTipoResidencia.getItems().addAll("Residencial", "Comercial", "Industrial");
        comboTipoResidencia.setMaxWidth(Double.MAX_VALUE);
        grid.add(comboTipoResidencia, 1, linha++);

        Button btnCalcular = new Button("Calcular Conta");
        btnCalcular.setMaxWidth(Double.MAX_VALUE);
        grid.add(btnCalcular, 0, linha++, 2, 1);

        labelResultado = new Label("Preencha os dados para calcular a conta.");
        labelResultado.setWrapText(true);
        labelResultado.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        labelResultado.setStyle("-fx-text-fill: #333333; -fx-padding: 10 0 0 0;");
        grid.add(labelResultado, 0, linha++, 2, 1);

        btnCalcular.setOnAction(e -> calcularConta());

        Scene cena = new Scene(grid, 400, 300);
        palcoPrincipal.setScene(cena);
        palcoPrincipal.show();
    }


    private void calcularConta() {
        String nome = campoNomeCliente.getText().trim();
        String tipo = comboTipoResidencia.getSelectionModel().getSelectedItem();

        if (nome.isEmpty()) {
            exibirErro("Erro: O campo Nome do Cliente é obrigatório.");
            return;
        }
        if (tipo == null) {
            exibirErro("Erro: Selecione o Tipo de Residência.");
            return;
        }

        try {
            double consumo = Double.parseDouble(campoConsumo.getText().replace(",", "."));

            if (consumo < 0) {
                exibirErro("Erro: O consumo de kWh não pode ser negativo.");
                return;
            }

            double tarifa;
            switch (tipo) {
                case "Residencial":
                    tarifa = TARIFA_RESIDENCIAL;
                    break;
                case "Comercial":
                    tarifa = TARIFA_COMERCIAL;
                    break;
                case "Industrial":
                    tarifa = TARIFA_INDUSTRIAL;
                    break;
                default:
                    exibirErro("Erro: Tipo de residência inválido.");
                    return;
            }

            double valorTotal = consumo * tarifa;

            String resumo = String.format(
                    "Cliente: %s — Tipo: %s — Consumo: %.0f kWh — Valor: R$%.2f",
                    nome, tipo, consumo, valorTotal
            );

            labelResultado.setText(resumo);
            labelResultado.setStyle("-fx-font-weight: bold; -fx-text-fill: green;");

        } catch (NumberFormatException e) {
            exibirErro("Erro: Insira um valor numérico válido para o consumo (kWh).");
        }
    }


    private void exibirErro(String mensagem) {
        labelResultado.setText(mensagem);
        labelResultado.setStyle("-fx-font-weight: bold; -fx-text-fill: red;");
    }

    public static void main(String[] args) {
        launch(args);
    }
}