package com.exemplo.exemplo2;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.FlowPane;
public class Exemplo1 extends Application {
    public static void main(String[] args) {
        // Inicia o aplicativo ao chamar Launch
        launch(args);
    }
    // Sobrescreve o m�todo start
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Projeto JavaFX");
        //Cria um n� raiz, neste caso um painel FlowPane
        FlowPane pane = new FlowPane();
        //Cria e configura uma scene, adicionando o n� raiz � scene
        Scene scene = new Scene(pane, 300, 100);
        //Define uma scene a primaryStage
        primaryStage.setScene(scene);
        //Exibe stage e sua scene
        primaryStage.show();
    }
}