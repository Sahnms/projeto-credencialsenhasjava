package br.com.cofre.ui;

import br.com.cofre.dao.CredencialRegistro;
import br.com.cofre.model.Credencial;
import br.com.cofre.model.CredencialBancoDados;
import br.com.cofre.model.CredencialServidor;
import br.com.cofre.model.CredencialWeb;
import br.com.cofre.model.TipoCredencial;
import br.com.cofre.service.CredencialService;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class CofreView {
    private final CredencialService service = new CredencialService();
    private final ObservableList<CredencialRegistro> credenciais = FXCollections.observableArrayList();

    private final BorderPane root = new BorderPane();
    private final TableView<CredencialRegistro> table = new TableView<>();
    private final ComboBox<TipoCredencial> tipoField = new ComboBox<>();
    private final TextField tituloField = new TextField();
    private final TextField usuarioField = new TextField();
    private final PasswordField senhaField = new PasswordField();
    private final TextField campoPrincipalField = new TextField();
    private final TextField campoSecundarioField = new TextField();
    private final Label campoPrincipalLabel = new Label();
    private final Label campoSecundarioLabel = new Label();
    private final Label feedbackLabel = new Label();
    private final Button salvarButton = new Button("Salvar");
    private final Button limparButton = new Button("Limpar");
    private final Button excluirButton = new Button("Excluir");

    private CredencialRegistro selecionado;

    public CofreView() {
        configurarLayout();
        configurarTabela();
        configurarEventos();
        carregarTabela();
        validarFormulario();
    }

    public Parent getRoot() {
        return root;
    }

    private void configurarLayout() {
        root.setPadding(new Insets(18));
        root.setStyle("-fx-font-family: Arial; -fx-background-color: #f6f7f9;");

        Label title = new Label("Cofre de Senhas e Credenciais");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        VBox header = new VBox(4, title, new Label("CRUD com POO, JDBC, JavaFX e senha transformada antes de salvar."));
        header.setPadding(new Insets(0, 0, 14, 0));
        root.setTop(header);

        tipoField.setItems(FXCollections.observableArrayList(TipoCredencial.values()));
        tipoField.setValue(TipoCredencial.WEB);
        tituloField.setPromptText("Ex: GitHub pessoal");
        usuarioField.setPromptText("Ex: maria.silva");
        senhaField.setPromptText("Senha protegida visualmente");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(16));
        form.setStyle("-fx-background-color: white; -fx-border-color: #d9dde5; -fx-border-radius: 6; -fx-background-radius: 6;");

        form.add(new Label("Tipo"), 0, 0);
        form.add(tipoField, 1, 0);
        form.add(new Label("Titulo"), 0, 1);
        form.add(tituloField, 1, 1);
        form.add(new Label("Usuario"), 0, 2);
        form.add(usuarioField, 1, 2);
        form.add(new Label("Senha"), 0, 3);
        form.add(senhaField, 1, 3);
        form.add(campoPrincipalLabel, 0, 4);
        form.add(campoPrincipalField, 1, 4);
        form.add(campoSecundarioLabel, 0, 5);
        form.add(campoSecundarioField, 1, 5);

        HBox actions = new HBox(8, salvarButton, limparButton, excluirButton);
        actions.setAlignment(Pos.CENTER_RIGHT);
        form.add(actions, 1, 6);
        form.add(feedbackLabel, 1, 7);

        tipoField.setMaxWidth(Double.MAX_VALUE);
        tituloField.setMaxWidth(Double.MAX_VALUE);
        usuarioField.setMaxWidth(Double.MAX_VALUE);
        senhaField.setMaxWidth(Double.MAX_VALUE);
        campoPrincipalField.setMaxWidth(Double.MAX_VALUE);
        campoSecundarioField.setMaxWidth(Double.MAX_VALUE);

        VBox left = new VBox(12, new Label("Cadastro"), form);
        left.setPrefWidth(350);
        left.setPadding(new Insets(0, 16, 0, 0));
        root.setLeft(left);
        root.setCenter(table);

        atualizarCamposDinamicos();
    }

    private void configurarTabela() {
        table.setItems(credenciais);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<CredencialRegistro, String> tipoColumn = new TableColumn<>("Tipo");
        tipoColumn.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getCredencial().getTipo().getDescricao()));

        TableColumn<CredencialRegistro, String> tituloColumn = new TableColumn<>("Titulo");
        tituloColumn.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getCredencial().getTitulo()));

        TableColumn<CredencialRegistro, String> usuarioColumn = new TableColumn<>("Usuario");
        usuarioColumn.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getCredencial().getUsuario()));

        TableColumn<CredencialRegistro, String> senhaColumn = new TableColumn<>("Senha na aplicacao");
        senhaColumn.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getCredencial().getSenhaParaUso()));

        TableColumn<CredencialRegistro, String> bancoColumn = new TableColumn<>("Senha no banco");
        bancoColumn.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getSenhaCriptografada()));

        TableColumn<CredencialRegistro, String> principalColumn = new TableColumn<>("URL/IP/SGBD");
        principalColumn.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getCredencial().getCampoPrincipal()));

        TableColumn<CredencialRegistro, String> secundarioColumn = new TableColumn<>("Protocolo/Porta");
        secundarioColumn.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getCredencial().getCampoSecundario()));

        table.getColumns().addAll(tipoColumn, tituloColumn, usuarioColumn, senhaColumn, bancoColumn, principalColumn, secundarioColumn);
        VBox.setVgrow(table, Priority.ALWAYS);
    }

    private void configurarEventos() {
        tipoField.valueProperty().addListener((obs, oldValue, newValue) -> {
            atualizarCamposDinamicos();
            validarFormulario();
        });

        tituloField.textProperty().addListener((obs, oldValue, newValue) -> validarFormulario());
        usuarioField.textProperty().addListener((obs, oldValue, newValue) -> validarFormulario());
        senhaField.textProperty().addListener((obs, oldValue, newValue) -> validarFormulario());
        campoPrincipalField.textProperty().addListener((obs, oldValue, newValue) -> validarFormulario());
        campoSecundarioField.textProperty().addListener((obs, oldValue, newValue) -> validarFormulario());

        salvarButton.setOnAction(event -> salvar());
        limparButton.setOnAction(event -> limparFormulario());
        excluirButton.setOnAction(event -> excluirSelecionado());

        table.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> preencherFormulario(newValue));
    }

    private void atualizarCamposDinamicos() {
        TipoCredencial tipo = tipoField.getValue();
        if (tipo == TipoCredencial.WEB) {
            campoPrincipalLabel.setText("URL");
            campoPrincipalField.setPromptText("https://exemplo.com");
            campoSecundarioLabel.setVisible(false);
            campoSecundarioField.setVisible(false);
            campoSecundarioLabel.setManaged(false);
            campoSecundarioField.setManaged(false);
        } else if (tipo == TipoCredencial.SERVIDOR) {
            campoPrincipalLabel.setText("IP");
            campoPrincipalField.setPromptText("192.168.0.10");
            campoSecundarioLabel.setText("Protocolo");
            campoSecundarioField.setPromptText("SSH, FTP, RDP...");
            campoSecundarioLabel.setVisible(true);
            campoSecundarioField.setVisible(true);
            campoSecundarioLabel.setManaged(true);
            campoSecundarioField.setManaged(true);
        } else {
            campoPrincipalLabel.setText("SGBD");
            campoPrincipalField.setPromptText("PostgreSQL, MySQL, Oracle...");
            campoSecundarioLabel.setText("Porta");
            campoSecundarioField.setPromptText("5432");
            campoSecundarioLabel.setVisible(true);
            campoSecundarioField.setVisible(true);
            campoSecundarioLabel.setManaged(true);
            campoSecundarioField.setManaged(true);
        }
    }

    private void validarFormulario() {
        try {
            montarCredencial().validar();
            feedbackLabel.setText("Dados validos.");
            feedbackLabel.setStyle("-fx-text-fill: #166534;");
            salvarButton.setDisable(false);
        } catch (IllegalArgumentException e) {
            feedbackLabel.setText(e.getMessage());
            feedbackLabel.setStyle("-fx-text-fill: #b91c1c;");
            salvarButton.setDisable(true);
        }
    }

    private void salvar() {
        try {
            Credencial credencial = montarCredencial();
            service.salvar(credencial);
            carregarTabela();
            limparFormulario();
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarErro(e.getMessage());
        }
    }

    private Credencial montarCredencial() {
        Integer id = selecionado == null ? null : selecionado.getCredencial().getId();
        TipoCredencial tipo = tipoField.getValue();
        String titulo = tituloField.getText();
        String usuario = usuarioField.getText();
        String senha = senhaField.getText();
        String principal = campoPrincipalField.getText();
        String secundario = campoSecundarioField.getText();

        if (tipo == TipoCredencial.WEB) {
            return new CredencialWeb(id, titulo, usuario, senha, principal);
        }
        if (tipo == TipoCredencial.SERVIDOR) {
            return new CredencialServidor(id, titulo, usuario, senha, principal, secundario);
        }

        int porta;
        try {
            porta = Integer.parseInt(secundario == null ? "" : secundario.trim());
        } catch (NumberFormatException e) {
            porta = -1;
        }
        return new CredencialBancoDados(id, titulo, usuario, senha, principal, porta);
    }

    private void preencherFormulario(CredencialRegistro registro) {
        selecionado = registro;
        excluirButton.setDisable(registro == null);
        if (registro == null) {
            return;
        }

        Credencial credencial = registro.getCredencial();
        tipoField.setValue(credencial.getTipo());
        tituloField.setText(credencial.getTitulo());
        usuarioField.setText(credencial.getUsuario());
        senhaField.setText(credencial.getSenhaParaUso());
        campoPrincipalField.setText(credencial.getCampoPrincipal());
        campoSecundarioField.setText(credencial.getCampoSecundario());
        validarFormulario();
    }

    private void excluirSelecionado() {
        if (selecionado == null) {
            return;
        }
        try {
            service.excluir(selecionado);
            carregarTabela();
            limparFormulario();
        } catch (IllegalStateException e) {
            mostrarErro(e.getMessage());
        }
    }

    private void limparFormulario() {
        selecionado = null;
        table.getSelectionModel().clearSelection();
        tipoField.setValue(TipoCredencial.WEB);
        tituloField.clear();
        usuarioField.clear();
        senhaField.clear();
        campoPrincipalField.clear();
        campoSecundarioField.clear();
        excluirButton.setDisable(true);
        validarFormulario();
    }

    private void carregarTabela() {
        try {
            credenciais.setAll(service.listar());
        } catch (IllegalStateException e) {
            mostrarErro(e.getMessage());
        }
    }

    private void mostrarErro(String mensagem) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erro");
        alert.setHeaderText("Operacao nao realizada");
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
