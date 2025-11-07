package com.example.calculator_nvs;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.awt.*;
import java.io.IOException;

import static java.awt.SystemColor.control;


public class HelloApplication extends Application {
    private TextField display = new TextField();
        private Controller control = new Controller();
        private double firstNumber = 0;
        private String operator = "";
        private boolean start = true;



    @Override
    public void start(Stage stage) throws Exception {
        display.setEditable(false);
        display.setStyle("-fx-font-size:18px");
        GridPane pane = new GridPane();
        pane.setPadding(new Insets(10));
        pane.setHgap(10);
        pane.setVgap(10);
        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "c", "=", "+"
        };
        int row = 1, col = 0;
        for (String text : buttons) {
            Button btn = new Button(text);
            btn.setPrefSize(60, 60);
            btn.setOnAction(e-> {
                processText(text);
            });
            pane.add(btn, col, row);
            col++;
            if (col > 3) {
                col = 0;
                row++;
            }
        }

        pane.add(display,0,0,4,1);
        Scene scene = new Scene(pane, 350, 350);
        stage.setTitle("Calculator App");
        stage.setScene(scene);
        stage.show();



    }

    private void processText(String text){
        if("0123456789".contains(text)){
            if(start){
                display.clear();
                start=false;
            }
            display.appendText(text);
        } else if (text.contains("C")) {
            display.clear();
            operator="-";
            start=true;
        } else if (text.equals("=")) {
          control.setNum1(firstNumber);
          control.setNum2(Double.parseDouble(display.getText()));
          control.setOperator(operator);
          double result=control.calculate();
          display.setText(""+result);
          operator="";
          start=true;
        }else{
            operator=text;
            firstNumber=Double.parseDouble((display.getText()));
            start=true;
        }
    }

    public static void main(String[] args) {
        launch();
    }
}
