package com.example.view.home;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class LoginPage  {

    Scene getScene(Runnable callback){
        // Root Layout
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(30));

        // Main Horizontal Layout
        HBox mainBox = new HBox(80);
        mainBox.setAlignment(Pos.CENTER);

        

        VBox leftBox = new VBox();
        leftBox.setAlignment(Pos.CENTER);

        Image image = new Image(
                getClass().getResourceAsStream("/assets/images/java.png")
        );

        ImageView imageView = new ImageView(image);

        imageView.setFitWidth(450);
        imageView.setFitHeight(450);
        imageView.setPreserveRatio(true);

        leftBox.getChildren().add(imageView);

        

        VBox rightBox = new VBox(18);
        rightBox.setAlignment(Pos.CENTER_LEFT);

        // Title
        Label title = new Label("Welcome Back");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 34));
        title.setTextFill(Color.DODGERBLUE);

        // Subtitle
        Label subtitle = new Label("Login to your account");
        subtitle.setFont(Font.font("Arial", 18));
        subtitle.setTextFill(Color.GRAY);

        // Email Label
        Label emailLabel = new Label("Email");
        emailLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        // Email Field
        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");
        emailField.setPrefWidth(320);
        emailField.setPrefHeight(40);

        // Password Label
        Label passwordLabel = new Label("Password");
        passwordLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        // Password Field
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");
        passwordField.setPrefWidth(320);
        passwordField.setPrefHeight(40);

        // Login Button
        Button loginButton = new Button("Login");
        loginButton.setPrefWidth(320);
        loginButton.setPrefHeight(45);

        // Login Action
        loginButton.setOnAction(e -> {

            String email = emailField.getText();
            String password = passwordField.getText();

            System.out.println("Email : " + email);
            System.out.println("Password : " + password);

        });

        // Bottom Row
        HBox signupBox = new HBox(5);

        Label accountLabel = new Label("Don't have an account?");
        Label signupLabel = new Label("Sign Up");

        signupLabel.setTextFill(Color.DODGERBLUE);
        signupLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        signupBox.getChildren().addAll(accountLabel, signupLabel);

        Button back=new Button("Back");
        back.setStyle("-fx-background-color:green;" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;");
        back.setOnAction(e->{
            callback.run();
        });

        // Add All Controls
        rightBox.getChildren().addAll(
                title,
                subtitle,
                emailLabel,
                emailField,
                passwordLabel,
                passwordField,
                loginButton,
                signupBox,
                back
        );

        // Add Both Sides
        mainBox.getChildren().addAll(leftBox, rightBox);

        root.setCenter(mainBox);

        Scene scene = new Scene(root, 1100, 650);
        return scene;
    }

   
}