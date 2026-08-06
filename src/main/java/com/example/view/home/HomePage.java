package com.example.view.home;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class HomePage extends Application {
    public static Stage homeStage;
    private Scene homScene;
    @Override
    public void start(Stage stage) {

        
        homeStage=stage;


        BorderPane root = new BorderPane();

        root.setStyle("-fx-background-color:white;");

        // Title
        Label title = new Label("Programming Languages & Frameworks");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));

        VBox top = new VBox(title);
        top.setAlignment(Pos.CENTER);
        top.setPadding(new Insets(20));

        root.setTop(top);

        GridPane grid = new GridPane();

        grid.setPadding(new Insets(20));
        grid.setHgap(120);
        grid.setVgap(25);
        grid.setAlignment(Pos.CENTER);

        Label language = new Label("Language");
        language.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Label framework = new Label("Framework");
        framework.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        grid.add(language,0,0);
        grid.add(framework,1,0);

        // Rows

        grid.add(createRow("java.png","Java"),0,1);
        grid.add(createRow("springboot.png","Spring Boot"),1,1);

        grid.add(createRow("python.png","Python"),0,2);
        grid.add(createRow("django.png","Django"),1,2);

        grid.add(createRow("javascript.png","JavaScript"),0,3);
        grid.add(createRow("react.png","React"),1,3);

        grid.add(createRow("csharp.png","C#"),0,4);
        grid.add(createRow("dotnet.png",".NET"),1,4);

        Button gotologiButton=new Button("next");
        gotologiButton.setStyle("-fx-background-color:green;" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;");
        
        root.setRight(gotologiButton);

        gotologiButton.setOnAction(event->{

            Runnable callback=new Runnable() {
                @Override
                public void run(){
                    backtohomepage();
                }
            };
            LoginPage loginPage=new LoginPage();
            homeStage.setScene(loginPage.getScene(callback));

            
        });

        root.setCenter(grid);

        Scene scene = new Scene(root,900,600);
        homScene=scene;

        homeStage.setScene(homScene);
        homeStage.setTitle("Programming Languages");
        homeStage.show();
    }

    private HBox createRow(String imageName,String text){

        Image image = new Image(
                getClass().getResourceAsStream("/assets/images/" + imageName)
        );

        ImageView imageView = new ImageView(image);

        imageView.setFitWidth(45);
        imageView.setFitHeight(45);

        Label label = new Label(text);

        label.setFont(Font.font("Arial",18));

        HBox box = new HBox(15,imageView,label);

        box.setAlignment(Pos.CENTER_LEFT);

        return box;
    }
    public void backtohomepage(){
        homeStage.setScene(homScene);
    }

}