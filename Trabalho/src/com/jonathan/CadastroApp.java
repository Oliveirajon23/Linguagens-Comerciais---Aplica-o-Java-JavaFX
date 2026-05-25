package com.jonathan;
	
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import java.util.ArrayList;
import java.util.List;

public class CadastroApp extends Application {

    private List<Pessoa> listaPessoas = new ArrayList<>();

    private TextField txtNome;
    private TextField txtCpf;
    private TextField txtEmail;
    private TextField txtTelefone;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Cadastro de Pessoas");

        //formulário usando GridPane
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 20, 20, 20));

        txtNome = new TextField();
        txtCpf = new TextField();
        txtEmail = new TextField();
        txtTelefone = new TextField();

        grid.add(new Label("Nome:"), 0, 0);
        grid.add(txtNome, 1, 0);

        grid.add(new Label("CPF:"), 0, 1);
        grid.add(txtCpf, 1, 1);

        grid.add(new Label("E-mail:"), 0, 2);
        grid.add(txtEmail, 1, 2);

        grid.add(new Label("Telefone:"), 0, 3);
        grid.add(txtTelefone, 1, 3);

        Button btnSalvar = new Button("Salvar");
        Button btnCancelar = new Button("Cancelar");
        Button btnListar = new Button("Listar");

        // Painel horizontal para agrupar os botões
        HBox hboxBotoes = new HBox(10);
        hboxBotoes.setAlignment(Pos.CENTER);
        hboxBotoes.getChildren().addAll(btnSalvar, btnCancelar, btnListar);

        btnSalvar.setOnAction(event -> salvarRegistro());
        btnCancelar.setOnAction(event -> limparCampos());
        btnListar.setOnAction(event -> listarRegistros());

        VBox layoutPrincipal = new VBox(20);
        layoutPrincipal.getChildren().addAll(grid, hboxBotoes);
        layoutPrincipal.setAlignment(Pos.CENTER);

        Scene scene = new Scene(layoutPrincipal, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
    }


    private void salvarRegistro() {
        String nome = txtNome.getText();
        String cpf = txtCpf.getText();
        String email = txtEmail.getText();
        String telefone = txtTelefone.getText();

        if (nome.isEmpty() || cpf.isEmpty()) {
            System.out.println("Erro: Nome e CPF são obrigatórios!");
            return;
        }

        Pessoa novaPessoa = new Pessoa(nome, cpf, email, telefone);
        listaPessoas.add(novaPessoa);
        
        System.out.println("Registro salvo com sucesso: " + nome);
        
        limparCampos();
    }

    private void limparCampos() {
        txtNome.clear();
        txtCpf.clear();
        txtEmail.clear();
        txtTelefone.clear();
    }

    // listar os registros no console
    private void listarRegistros() {
        System.out.println("\n--- Lista de Pessoas Cadastradas ---");
        if (listaPessoas.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
        } else {
            for (Pessoa p : listaPessoas) {
                System.out.println(p.toString());
            }
        }
        System.out.println("------------------------------------\n");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
