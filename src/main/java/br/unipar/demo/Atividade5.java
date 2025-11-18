package br.unipar.demo;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Atividade5 extends Application {

    public static class Aluno {
        private final String nome;
        private final int idade;
        private final String curso;

        public Aluno(String nome, int idade, String curso) {
            this.nome = nome;
            this.idade = idade;
            this.curso = curso;
        }

        public String getNome() { return nome; }
        public int getIdade() { return idade; }
        public String getCurso() { return curso; }
    }

    private final ObservableList<Aluno> listaAlunos = FXCollections.observableArrayList();
    private TextField campoNome;
    private TextField campoIdade;
    private ComboBox<String> comboCurso;
    private TableView<Aluno> tabelaAlunos;

    @Override
    public void start(Stage palcoPrincipal) {
        palcoPrincipal.setTitle("Atividade 5 - Cadastro Simples (Arquivo Único)");

        GridPane gridEntrada = configurarGridEntrada();

        configurarTabela();

        Button btnAdicionar = new Button("Adicionar Aluno");
        Button btnExcluir = new Button("Excluir Selecionado");

        btnAdicionar.setMaxWidth(Double.MAX_VALUE);
        btnExcluir.setMaxWidth(Double.MAX_VALUE);

        btnAdicionar.setOnAction(e -> adicionarAluno());
        btnExcluir.setOnAction(e -> excluirAluno());

        GridPane gridBotoes = new GridPane();
        gridBotoes.setHgap(10);
        gridBotoes.add(btnAdicionar, 0, 0);
        gridBotoes.add(btnExcluir, 1, 0);

        VBox layoutPrincipal = new VBox(15);
        layoutPrincipal.setPadding(new Insets(20));
        layoutPrincipal.getChildren().addAll(gridEntrada, gridBotoes, tabelaAlunos);

        Scene cena = new Scene(layoutPrincipal, 500, 550);
        palcoPrincipal.setScene(cena);
        palcoPrincipal.show();
    }


    private GridPane configurarGridEntrada() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(10));

        int linha = 0;

        grid.add(new Label("Nome:"), 0, linha);
        campoNome = new TextField();
        grid.add(campoNome, 1, linha++);

        grid.add(new Label("Idade:"), 0, linha);
        campoIdade = new TextField();
        grid.add(campoIdade, 1, linha++);

        grid.add(new Label("Curso:"), 0, linha);
        comboCurso = new ComboBox<>();
        comboCurso.setPromptText("Selecione o Curso");
        comboCurso.getItems().addAll("Análise e Desenvolvimento de Sistemas", "Engenharia de Software", "Ciência da Computação", "Outro");
        comboCurso.setMaxWidth(Double.MAX_VALUE);
        grid.add(comboCurso, 1, linha++);

        return grid;
    }

    private void configurarTabela() {
        tabelaAlunos = new TableView<>();
        tabelaAlunos.setItems(listaAlunos);

        TableColumn<Aluno, String> colNome = new TableColumn<>("Nome");
        colNome.setMinWidth(150);
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));

        TableColumn<Aluno, Integer> colIdade = new TableColumn<>("Idade");
        colIdade.setMinWidth(70);
        colIdade.setCellValueFactory(new PropertyValueFactory<>("idade"));

        TableColumn<Aluno, String> colCurso = new TableColumn<>("Curso");
        colCurso.setMinWidth(200);
        colCurso.setCellValueFactory(new PropertyValueFactory<>("curso"));

        tabelaAlunos.getColumns().addAll(colNome, colIdade, colCurso);
        tabelaAlunos.setPlaceholder(new Label("Nenhum aluno cadastrado."));
    }


    private void adicionarAluno() {
        try {
            String nome = campoNome.getText().trim();
            int idade = Integer.parseInt(campoIdade.getText());
            String curso = comboCurso.getSelectionModel().getSelectedItem();

            if (nome.isEmpty() || curso == null || idade <= 0) {
                exibirAlerta("Erro de Cadastro", "Preencha Nome, Curso e Idade válida (maior que zero).", Alert.AlertType.ERROR);
                return;
            }

            Aluno novoAluno = new Aluno(nome, idade, curso);
            listaAlunos.add(novoAluno);

            campoNome.clear();
            campoIdade.clear();
            comboCurso.getSelectionModel().clearSelection();

        } catch (NumberFormatException e) {
            exibirAlerta("Erro de Entrada", "A idade deve ser um número inteiro válido.", Alert.AlertType.ERROR);
        }
    }

    private void excluirAluno() {
        Aluno alunoSelecionado = tabelaAlunos.getSelectionModel().getSelectedItem();

        if (alunoSelecionado != null) {
            listaAlunos.remove(alunoSelecionado);
        } else {
            exibirAlerta("Seleção Vazia", "Selecione um aluno na tabela para excluir.", Alert.AlertType.WARNING);
        }
    }


    private void exibirAlerta(String titulo, String mensagem, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}