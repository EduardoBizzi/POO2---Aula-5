package com.exemplo.exemplo2;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class Exercicio2 extends Application {
    @Override
    public void start(Stage palco) {
        BorderPane layout = new BorderPane();

        Button topo = new Button("Topo");
        Button rodape = new Button("Rodapé");

        HBox topoBox = new HBox(topo);
        topoBox.setAlignment(Pos.CENTER);

        HBox rodapeBox = new HBox(rodape);
        rodapeBox.setAlignment(Pos.CENTER);

        layout.setTop(topoBox);
        layout.setBottom(rodapeBox);
        layout.setLeft(new Button("Esquerda"));
        layout.setRight(new Button("Direita"));
        layout.setCenter(new Button("Centro"));

        Scene cena = new Scene(layout, 400, 250);
        palco.setTitle("Exemplo BorderPane");
        palco.setScene(cena);
        palco.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}


