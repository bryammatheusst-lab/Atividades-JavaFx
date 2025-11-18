package br.unipar.demo;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Atividade6 extends Application {

    private TextField txtNomeCliente;
    private ComboBox<String> cbPao;
    private RadioButton rbBovina;
    private RadioButton rbFrango;
    private RadioButton rbSoja;
    private CheckBox chkQueijo;
    private CheckBox chkBacon;
    private CheckBox chkSalada;
    private CheckBox chkMolho;

    private Label lblResumoPedido;

    @Override
    public void start(Stage primaryStage) {
        GridPane formGrid = new GridPane();
        formGrid.setHgap(15);
        formGrid.setVgap(15);
        formGrid.setPadding(new Insets(25));


        txtNomeCliente = new TextField();
        txtNomeCliente.setPromptText("Nome do Cliente");
        formGrid.add(new Label("👤 Cliente:"), 0, 0);
        formGrid.add(txtNomeCliente, 1, 0, 2, 1);

        cbPao = new ComboBox<>();
        cbPao.getItems().addAll("francês", "integral", "australiano");
        cbPao.setPromptText("Selecione o Pão");
        cbPao.getSelectionModel().selectFirst();
        formGrid.add(new Label("🥖 Tipo de Pão:"), 0, 1);
        formGrid.add(cbPao, 1, 1, 2, 1);

        rbBovina = new RadioButton("Bovina");
        rbFrango = new RadioButton("Frango");
        rbSoja = new RadioButton("Soja");

        ToggleGroup tgCarne = new ToggleGroup();
        rbBovina.setToggleGroup(tgCarne);
        rbFrango.setToggleGroup(tgCarne);
        rbSoja.setToggleGroup(tgCarne);
        rbBovina.setSelected(true);
        HBox hbCarne = new HBox(10, rbBovina, rbFrango, rbSoja);
        formGrid.add(new Label("🥩 Tipo de Carne:"), 0, 2);
        formGrid.add(hbCarne, 1, 2, 2, 1);

        chkQueijo = new CheckBox("Queijo");
        chkBacon = new CheckBox("Bacon");
        chkSalada = new CheckBox("Salada");
        chkMolho = new CheckBox("Molho");

        HBox hbAdicionais = new HBox(10, chkQueijo, chkBacon, chkSalada, chkMolho);
        formGrid.add(new Label("➕ Adicionais:"), 0, 3);
        formGrid.add(hbAdicionais, 1, 3, 2, 1);

        Button btnGerarPedido = new Button("Gerar Pedido");
        btnGerarPedido.setMaxWidth(Double.MAX_VALUE);
        formGrid.add(btnGerarPedido, 1, 4, 2, 1);

        lblResumoPedido = new Label("Detalhes do pedido aparecerão aqui.");
        lblResumoPedido.setWrapText(true);
        lblResumoPedido.setStyle("-fx-font-weight: bold; -fx-font-size: 13pt; -fx-padding: 10px;");

        VBox resultadoBox = new VBox(lblResumoPedido);
        resultadoBox.setAlignment(Pos.CENTER_LEFT);

        VBox root = new VBox(10);
        root.getChildren().addAll(formGrid, new Separator(), resultadoBox);

        btnGerarPedido.setOnAction(e -> gerarPedido());

        Scene scene = new Scene(root, 550, 450);
        primaryStage.setTitle("Montagem de Lanche");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void gerarPedido() {
        String nome = txtNomeCliente.getText().trim();
        String pao = cbPao.getValue();
        if (nome.isEmpty()) {
            lblResumoPedido.setText("ERRO: Por favor, digite o nome do cliente.");
            return;
        }

        String carne = "carne não selecionada";
        if (rbBovina.isSelected()) {
            carne = "bovina";
        } else if (rbFrango.isSelected()) {
            carne = "frango";
        } else if (rbSoja.isSelected()) {
            carne = "soja";
        }

        StringBuilder adicionais = new StringBuilder();
        if (chkQueijo.isSelected()) {
            adicionais.append("queijo, ");
        }
        if (chkBacon.isSelected()) {
            adicionais.append("bacon, ");
        }
        if (chkSalada.isSelected()) {
            adicionais.append("salada, ");
        }
        if (chkMolho.isSelected()) {
            adicionais.append("molho, ");
        }

        String listaAdicionais;
        if (adicionais.length() > 0) {
            listaAdicionais = " com " + adicionais.substring(0, adicionais.length() - 2) + ".";
        } else {
            listaAdicionais = " e sem adicionais.";
        }

        String resumo = String.format("Pedido de %s: pão %s com carne %s%s",
                nome, pao, carne, listaAdicionais);

        lblResumoPedido.setText(resumo);
    }

    public static void main(String[] args) {
        launch(args);
    }
}