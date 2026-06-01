package application;

import java.io.FileWriter;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.File;
import java.util.Scanner;
public class CreateAccountPage
{
    public void show(Stage stage)
    {
        VBox root = new VBox(15);

        root.setPadding(new Insets(30));

        TextField nameField =
                new TextField();

        nameField.setPromptText("Name");

        TextField rollField =
                new TextField();

        rollField.setPromptText(
                "FA25-BCS-0XX"
        );

        TextField deptField =
                new TextField();

        deptField.setPromptText(
                "Department"
        );

        PasswordField passField =
                new PasswordField();

        passField.setPromptText(
                "Password"
        );

        Button createButton =
                new Button(
                        "Create Account"
                );

        Label message =
                new Label();

        createButton.setOnAction(e ->
        {
        	
        	
        		if(!rollField.getText().matches(
            	        "FA\\d{2}-[A-Z]{3}-\\d{3}"))
            	{
            	    message.setText(
            	            "Format: FA25-BCS-0XX"
            	    );

            	    return;
            	}
        		try
        		{
        		    File file = new File("users.txt");

        		    boolean alreadyExists = false;

        		    if(file.exists())
        		    {
        		        Scanner sc = new Scanner(file);

        		        while(sc.hasNextLine())
        		        {
        		            String line = sc.nextLine();

        		            String[] data = line.split(",");

        		            if(data[1].equalsIgnoreCase(
        		                    rollField.getText()))
        		            {
        		                alreadyExists = true;
        		                break;
        		            }
        		        }

        		        sc.close();
        		    }

        		    if(alreadyExists)
        		    {
        		        message.setText(
        		                "Account already exists for this Roll No"
        		        );

        		        return;
        		    }

        		    FileWriter writer =
        		            new FileWriter(
        		                    "users.txt",
        		                    true
        		            );

        		    writer.write(
        		            nameField.getText()
        		            + ","
        		            + rollField.getText()
        		            + ","
        		            + deptField.getText()
        		            + ","
        		            + passField.getText()
        		            + "\n"
        		    );

        		    writer.close();

        		    Alert alert =
        		            new Alert(
        		                    Alert.AlertType.INFORMATION
        		            );

        		    alert.setTitle("Success");

        		    alert.setHeaderText(null);

        		    alert.setContentText(
        		            "Account Created Successfully!"
        		    );

        		    alert.showAndWait();

        		    LoginPage login =
        		            new LoginPage();

        		    login.show(stage);
        		}
        		catch(Exception ex)
        		{
        		    ex.printStackTrace();
        		}
        });

        root.getChildren().addAll(
                new Label("Create Account"),
                nameField,
                rollField,
                deptField,
                passField,
                createButton,
                message
        );

        stage.setScene(
                new Scene(root,600,500)
        );

        stage.show();
    }
}
