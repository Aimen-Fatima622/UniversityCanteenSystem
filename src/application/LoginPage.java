package application;
import java.io.File;
import java.util.Scanner;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.animation.*;
import javafx.util.Duration;

public class LoginPage
{
    public void show(Stage stage)
    {
        StackPane root = new StackPane();

        // BACKGROUND IMAGE

        Image bgImage = new Image(
                getClass().getResourceAsStream("/Images/background.jpeg")
        );

        ImageView bgView = new ImageView(bgImage);

        bgView.setFitWidth(1400);
        bgView.setFitHeight(900);

        // LOGIN CARD

        VBox loginCard = new VBox(20);

        loginCard.setAlignment(Pos.CENTER);
        loginCard.setPadding(new Insets(40));

        loginCard.setMaxWidth(1400);

        loginCard.setStyle(
                "-fx-background-color: rgba(255,255,255,0.9);" +
                "-fx-background-radius: 25;"
        );

        Label title = new Label("University Canteen System");

        title.setFont(new Font("Arial", 28));

        title.setTextFill(Color.DARKBLUE);

        TextField idField = new TextField();

        idField.setPromptText("Enter Student ID");

        idField.setPrefHeight(40);

        PasswordField passField = new PasswordField();

        passField.setPromptText("Enter Password");

        passField.setPrefHeight(40);

        
        Button loginButton = new Button("Login");
        Button createAccountButton =
                new Button("Create Account");

        createAccountButton.setPrefWidth(250);
        createAccountButton.setPrefHeight(45);

        loginButton.setPrefWidth(250);
        loginButton.setPrefHeight(45);

        loginButton.setStyle(
                "-fx-background-color: #1E90FF;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 16;" +
                "-fx-background-radius: 15;"
        );

        Button exitButton = new Button("Exit");

        exitButton.setPrefWidth(250);
        exitButton.setPrefHeight(45);

        exitButton.setStyle(
                "-fx-background-color: crimson;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 16;" +
                "-fx-background-radius: 15;"
        );

        Label message = new Label();

        message.setTextFill(Color.RED);

        // LOGIN BUTTON ACTION

        loginButton.setOnAction(e ->
        {
        	if(!idField.getText().matches(
        	        "FA\\d{2}-[A-Z]{3}-\\d{3}"))
        	{
        	    message.setText(
        	            "Format: FA25-BCS-0XX"
        	    );

        	    return;
        	}
            try
            {
                File file =
                        new File("users.txt");

                boolean found = false;

                Scanner sc =
                        new Scanner(file);

                while(sc.hasNextLine())
                {
                    String line =
                            sc.nextLine();

                    String[] data =
                            line.split(",");

                    String name = data[0];
                    String roll = data[1];
                    String dept = data[2];
                    String pass = data[3];

                    if(roll.equals(idField.getText())
                            &&
                       pass.equals(passField.getText()))
                    {
                        Session.name = name;
                        Session.rollNo = roll;
                        Session.department = dept;
                        Session.password = pass;

                        found = true;

                        Dashboard dashboard =
                                new Dashboard();

                        dashboard.show(stage);

                        break;
                    }
                }

                sc.close();

                if(!found)
                {
                    message.setText(
                            "Account not found"
                    );
                }
            }

            catch(Exception ex)
            {
                ex.printStackTrace();
            }
        });
        //Create Account Action
        createAccountButton.setOnAction(e ->
        {
            CreateAccountPage page =
                    new CreateAccountPage();
            

            page.show(stage);
        });
        exitButton.setOnAction(e ->
        {
            stage.close();
        });

        FadeTransition fade = new FadeTransition();

        fade.setDuration(Duration.seconds(2));
        fade.setNode(loginCard);
        fade.setFromValue(0);
        fade.setToValue(1);

        fade.play();
        loginCard.getChildren().addAll(
                title,

                new Label("Student ID"),
                idField,

                new Label("Password"),
                passField,
                createAccountButton,
                loginButton,
                exitButton,
                message
        );

        root.getChildren().addAll(bgView, loginCard);

        Scene scene = new Scene(root, 1100, 700);

        stage.setTitle("University Canteen Login");

        stage.setScene(scene);

        stage.show();
    }
}