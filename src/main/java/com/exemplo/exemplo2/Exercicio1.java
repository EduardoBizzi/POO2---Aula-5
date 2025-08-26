package com.exemplo.exemplo2;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Exercicio1 extends Application {
    @Override
    public void start(Stage palco) {
        Button btn1 = new Button("Botão 1");
        Button btn2 = new Button("Botão 2");
        Button btn3 = new Button("Botão 3");

        VBox layout = new VBox(10, btn1, btn2);
        VBox layout2 = new VBox(10, btn3);

        layout.setAlignment(Pos.TOP_CENTER);
        layout2.setAlignment(Pos.BOTTOM_CENTER);

        BorderPane bp = new BorderPane();
        bp.setTop(layout);
        bp.setBottom(layout2);

        palco.setTitle("Exercicio1");
        palco.setScene(new Scene(bp, 400, 300));
        palco.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

