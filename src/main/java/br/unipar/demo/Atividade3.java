package br.unipar.demo;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;


public class Atividade3 extends Application {

    private TextField campoNome;
    private TextField campoIdade;
    private RadioButton radioMasculino;
    private RadioButton radioFeminino;
    private CheckBox checkEsportes;

    private Label labelResumo;
    private Label labelObservacao;

    @Override
    public void start(Stage palcoPrincipal) {
        palcoPrincipal.setTitle("Atividade 3 - Cadastro e Análise");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.TOP_LEFT);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25));

        int linha = 0;

        grid.add(new Label("Nome:"), 0, linha);
        campoNome = new TextField();
        campoNome.setPromptText("Digite o nome");
        grid.add(campoNome, 1, linha++);

        grid.add(new Label("Idade:"), 0, linha);
        campoIdade = new TextField();
        campoIdade.setPromptText("Digite a idade");
        grid.add(campoIdade, 1, linha++);

        grid.add(new Label("Sexo:"), 0, linha);

        radioMasculino = new RadioButton("Masculino");
        radioFeminino = new RadioButton("Feminino");

        ToggleGroup grupoSexo = new ToggleGroup();
        radioMasculino.setToggleGroup(grupoSexo);
        radioFeminino.setToggleGroup(grupoSexo);
        radioMasculino.setSelected(true);

        HBox hboxSexo = new HBox(15, radioMasculino, radioFeminino);
        grid.add(hboxSexo, 1, linha++);

        checkEsportes = new CheckBox("Gosta de praticar esportes?");
        grid.add(checkEsportes, 0, linha++, 2, 1);

        Button btnAnalisar = new Button("Analisar");
        btnAnalisar.setMaxWidth(Double.MAX_VALUE);
        grid.add(btnAnalisar, 0, linha++, 2, 1);


        grid.add(new Separator(), 0, linha++);

        labelResumo = new Label("Resumo da Análise:");
        labelResumo.setStyle("-fx-font-weight: bold; -fx-padding: 5 0 0 0;");
        grid.add(labelResumo, 0, linha++, 2, 1);

        labelObservacao = new Label("");
        labelObservacao.setStyle("-fx-font-style: italic; -fx-text-fill: #555555;");
        grid.add(labelObservacao, 0, linha++, 2, 1);

        btnAnalisar.setOnAction(e -> analisarPessoa());

        Scene cena = new Scene(grid);
        palcoPrincipal.setScene(cena);
        palcoPrincipal.show();
    }


    private void analisarPessoa() {
        labelResumo.setText("Resumo da Análise:");
        labelObservacao.setText("");

        String nome = campoNome.getText().trim();
        String sexo = "";

        if (nome.isEmpty()) {
            labelResumo.setText("Erro: O campo Nome é obrigatório.");
            return;
        }

        try {
            int idade = Integer.parseInt(campoIdade.getText());

            if (radioMasculino.isSelected()) {
                sexo = "masculino";
            } else if (radioFeminino.isSelected()) {
                sexo = "feminino";
            }

            String praticaEsportes = checkEsportes.isSelected() ? "gosta de esportes" : "não gosta de esportes";

            String resumoFinal = String.format(
                    "%s, %d anos, do sexo %s, %s.",
                    nome, idade, sexo, praticaEsportes
            );
            labelResumo.setText(resumoFinal);

            String observacao;
            if (idade < 18) {
                observacao = "Menor de idade.";
            } else {
                observacao = "Maior de idade.";
            }
            labelObservacao.setText(observacao);

        } catch (NumberFormatException e) {
            labelResumo.setText("Erro: Idade deve ser um número inteiro válido.");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}