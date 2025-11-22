// -----------------------------------------------------------------------------------
// package br.unicentro.appestudantes.controller
// Classe MenusController.java - refatorado (Extract Method)
// -----------------------------------------------------------------------------------
package br.unicentro.appestudantes.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;

public class MenusController {

    @FXML private MenuItem menuUsuarioInclui;
    @FXML private MenuItem menuUsuarioAltera;
    @FXML private MenuItem telaVazia;

    @FXML
    void incluiOnAction(ActionEvent event) {
        openWindow("/br/unicentro/appestudantes/view/incluiLogin.fxml", "Login");
    }

    @FXML
    void telaVaziaOnAction(ActionEvent event) {
        openWindow("/br/unicentro/appestudantes/view/home.fxml", "Home");
    }

    @FXML
    void alteraOnAction(ActionEvent event) {
        System.out.println("Função de alteração ainda não implementada.");
    }

    /**
     * Metodo de alto-nível: abre uma nova janela dado caminho e título.
     * Refatorado: usa métodos menores para carregar FXML e criar Stage.
     */
    private void openWindow(String caminho, String titulo) {
        try {
            Parent root = loadFXML(caminho);
            Stage stage = createStage(root, titulo, 600, 400);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Extrai a responsabilidade de carregar o FXML.
     */
    private Parent loadFXML(String caminho) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(caminho));
        return loader.load();
    }

    /**
     * Cria um Stage com configuracoes padrao.
     */
    private Stage createStage(Parent root, String titulo, double width, double height) {
        Stage stage = new Stage();
        stage.setScene(new Scene(root, width, height));
        stage.setTitle(titulo);
        stage.setResizable(false);
        return stage;
    }
}
