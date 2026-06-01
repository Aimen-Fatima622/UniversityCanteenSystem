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

import java.io.FileWriter;
import java.util.ArrayList;

public class Dashboard
{
    ArrayList<String> cart = new ArrayList<>();
    ArrayList<Double> itemPrices =
            new ArrayList<>();

    ArrayList<Integer> itemCalories =
            new ArrayList<>();

    double total = 0;
    int totalCalories = 0;

    Label totalLabel = new Label("Total: Rs 0");
    Label caloriesLabel =
            new Label("Calories: 0");

    TextArea cartArea = new TextArea();
    Spinner<Integer> quantitySpinner;

    public void show(Stage stage)
    {
        BorderPane mainLayout = new BorderPane();
        FoodItem burger =
                new FoodItem(
                        "Burger",
                        350,
                        "/Images/burger.jpeg"
                );

        FoodItem pizza =
                new FoodItem(
                        "Pizza",
                        700,
                        "/Images/pizza.jpeg"
                );

        FoodItem fries =
                new FoodItem(
                        "Fries",
                        300,
                        "/Images/fries.jpeg"
                );

        FoodItem samosa =
                new FoodItem(
                        "Samosa",
                        80,
                        "/Images/samosa.jpeg"
                );

        FoodItem pakora =
                new FoodItem(
                        "Pakora",
                        120,
                        "/Images/pakora.jpeg"
                );

        FoodItem curry =
                new FoodItem(
                        "Vegetable Curry",
                        250,
                        "/Images/curry.jpeg"
                );

        FoodItem biryani =
                new FoodItem(
                        "Biryani",
                        350,
                        "/Images/biryani.jpeg"
                );

        FoodItem cola =
                new FoodItem(
                        "Cola",
                        120,
                        "/Images/cola.jpeg"
                );

        FoodItem shake =
                new FoodItem(
                        "Mango Shake",
                        250,
                        "/Images/shake.jpeg"
                );

        FoodItem juice =
                new FoodItem(
                        "Fresh Juice",
                        180,
                        "/Images/juice.jpeg"
                );

        // ====================================
        // SIDEBAR
        // ====================================

        VBox sidebar = new VBox(20);

        sidebar.setPadding(new Insets(20));

        sidebar.setPrefWidth(220);

        sidebar.setStyle(
                "-fx-background-color: #0F172A;"
        );

        Label logo = new Label("Canteen App");

        logo.setFont(new Font("Arial", 24));

        logo.setTextFill(Color.WHITE);

        Button homeBtn = createSidebarButton("Home");
        Button menuBtn = createSidebarButton("Menu");
        Button cartBtn = createSidebarButton("Cart");
        Button orderBtn = createSidebarButton("Orders");
        Button logoutBtn = createSidebarButton("Logout");
        Button nutritionBtn = createSidebarButton("Nutrition");
        

        sidebar.getChildren().addAll(
                logo,
                homeBtn,
                menuBtn,
                cartBtn,
                orderBtn,
                nutritionBtn,
                logoutBtn
        );
        // ====================================
        // TOP BAR
        // ====================================

        HBox topBar = new HBox();

        topBar.setPadding(new Insets(20));

        topBar.setStyle(
                "-fx-background-color: white;"
        );

        Label heading = new Label("Today's Menu");

        heading.setFont(new Font("Arial", 28));

        topBar.getChildren().add(heading);

        // ====================================
        // FOOD CARDS
        // ====================================

        TilePane fastFoodPane = new TilePane();

        TilePane desiFoodPane = new TilePane();

        TilePane drinksPane = new TilePane();

        TilePane dealsPane = new TilePane();
        Label fastFoodLabel =
                new Label("FAST FOOD");

        fastFoodLabel.setFont(
                new Font("Arial",24)
        );

        Label desiFoodLabel =
                new Label("DESI FOOD");

        desiFoodLabel.setFont(
                new Font("Arial",24)
        );

        Label drinksLabel =
                new Label("DRINKS");

        drinksLabel.setFont(
                new Font("Arial",24)
        );

        Label dealsLabel =
                new Label("DEALS");

        dealsLabel.setFont(
                new Font("Arial",24)
        );
        
        fastFoodPane.setHgap(25);
        fastFoodPane.setVgap(25);

        desiFoodPane.setHgap(25);
        desiFoodPane.setVgap(25);

        drinksPane.setHgap(25);
        drinksPane.setVgap(25);

        dealsPane.setHgap(25);
        dealsPane.setVgap(25);

        addFoodCard(
                fastFoodPane,
                burger.getName(),
                burger.getPrice(),
                burger.getImage());

        addFoodCard(
                fastFoodPane,
                pizza.getName(),
                pizza.getPrice(),
                pizza.getImage());
        addFoodCard(
                fastFoodPane,
                fries.getName(),
                fries.getPrice(),
                fries.getImage());

        
       
        addFoodCard(desiFoodPane,
        		samosa.getName(),
        		samosa.getPrice(),
        		samosa.getImage()
        );

        addFoodCard(desiFoodPane,
        		pakora.getName(),
                pakora.getPrice(),
                pakora.getImage()
        );

        addFoodCard(desiFoodPane,
        		curry.getName(),
                curry.getPrice(),
                curry.getImage()
        );

        addFoodCard(desiFoodPane,
        		biryani.getName(),
                biryani.getPrice(),
                biryani.getImage()
        );
        addFoodCard(
                drinksPane,
                cola.getName(),
                cola.getPrice(),
                cola.getImage());

        addFoodCard(
                drinksPane,
                shake.getName(),
                shake.getPrice(),
                shake.getImage());

        addFoodCard(
                drinksPane,
                juice.getName(),
                juice.getPrice(),
                juice.getImage());
        addFoodCard(
                dealsPane,
                "Burger Deal:\n"
                        + "1 Burger ---- Medium \n"+"1 Fries\n",
                600,
                "/Images/deal1.jpeg");

        addFoodCard(
                dealsPane,
                "Pizza Deal:\n"
                        + "1 Pizza ---- Medium \n"+ "1 Shake\n",
                1000,
                "/Images/deal2.jpeg");
        
        // ====================================
        // RIGHT CART PANEL
        // ====================================

        VBox cartPanel = new VBox(15);

        cartPanel.setPadding(new Insets(20));

        cartPanel.setPrefWidth(300);

        cartPanel.setStyle(
                "-fx-background-color: #F8FAFC;"
        );

        Label cartTitle = new Label("Your Cart");

        cartTitle.setFont(new Font("Arial", 22));

        cartArea.setPrefHeight(350);

        totalLabel.setFont(new Font("Arial", 18));

        ComboBox<String> paymentBox = new ComboBox<>();

        paymentBox.getItems().addAll(
                "Cash",
                "EasyPaisa",
                "Card"
        );

        paymentBox.setValue("Cash");
        Label phoneLabel =
                new Label("EasyPaisa Number");

        TextField phoneField =
                new TextField();

        phoneLabel.setVisible(false);

        phoneField.setVisible(false);
        paymentBox.setOnAction(e ->
        {
            if(paymentBox.getValue()
                         .equals("EasyPaisa"))
            {
                phoneLabel.setVisible(true);

                phoneField.setVisible(true);
            }
            else
            {
                phoneLabel.setVisible(false);

                phoneField.setVisible(false);
            }
        });
        quantitySpinner =
                new Spinner<>(1, 10, 1);
       

        Button checkoutButton = new Button("Checkout");
        Button removeButton =
                new Button("Remove Last Item");
        removeButton.setOnAction(e ->
        {
            String text = cartArea.getText();

            String[] lines = text.split("\n");

            if(lines.length > 0)
            {
                if(itemPrices.size() > 0)
                {
                    total -= itemPrices.get(
                            itemPrices.size() - 1);

                    totalCalories -= itemCalories.get(
                            itemCalories.size() - 1);

                    itemPrices.remove(
                            itemPrices.size() - 1);

                    itemCalories.remove(
                            itemCalories.size() - 1);
                }

                cartArea.clear();

                for(int i = 0;
                    i < lines.length - 1;
                    i++)
                {
                    cartArea.appendText(
                            lines[i] + "\n"
                    );
                }

                totalLabel.setText(
                        "Total: Rs " + total
                );

                caloriesLabel.setText(
                        "Calories: "
                        + totalCalories
                );

                Alert alert =
                        new Alert(
                                Alert.AlertType.INFORMATION
                        );

                alert.setContentText(
                        "Last item removed"
                );

                alert.show();
            }
        });

        checkoutButton.setPrefWidth(220);
        checkoutButton.setPrefHeight(45);

        checkoutButton.setStyle(
                "-fx-background-color: #22C55E;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 16;" +
                "-fx-background-radius: 15;"
        );

        checkoutButton.setOnAction(e ->
        {
        	if(paymentBox.getValue()
                    .equals("EasyPaisa"))
       {
           if(!phoneField.getText()
                         .matches("03\\d{9}"))
           {
               Alert alert =
                       new Alert(
                               Alert.AlertType.ERROR
                       );

               alert.setContentText(
            	        "Wrong Number Format"
            	        
            	);

               alert.show();
               cartArea.clear();

               total = 0;
               totalCalories = 0;

               totalLabel.setText("Total: Rs 0");
               caloriesLabel.setText("Calories: 0");

               return;
           }
       }
            try
            {
                FileWriter writer =
                        new FileWriter("orders.txt", true);

                

                writer.write("Roll No: "
                        + Session.rollNo
                        + "\n");

                writer.write("MY ORDER\n");

                writer.write(cartArea.getText());

                writer.write("\nQuantity: "
                        + quantitySpinner.getValue());

                writer.write("\nTotal Price: Rs "
                        + total);

                writer.write("\nTotal Calories: "
                        + totalCalories);

                writer.write(
                        "\n--------------------------------\n"
                );

                writer.close();
            }
            catch(Exception ex)
            {
                System.out.println(ex);
            }
            Payment payment;

            if(paymentBox.getValue().equals("Cash"))
            {
                payment = new CashPayment();
            }
            else
            {
                payment = new CardPayment();
            }

            payment.pay(total);
            Notification notify =
                    new Student(
                            Session.name,
                            Session.rollNo
                    );

            notify.sendNotification();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            alert.setTitle("Order Confirmed");

            alert.setHeaderText(null);

            alert.setContentText(
            		 "Order Placed Successfully!\n\n"
                 	        + "Total Price: Rs "
                 	        + total
                 	        + "\n"
                 	        + "Total Calories: "
                 	        + totalCalories
            );

            alert.show();
            cartArea.clear();

            total = 0;
            totalCalories = 0;

            totalLabel.setText("Total: Rs 0");
            caloriesLabel.setText("Calories: 0");
        });

        cartPanel.getChildren().addAll(
        		cartTitle,
        		cartArea,
        		totalLabel,
        		caloriesLabel,
                new Label("Payment Method"),
                paymentBox,
                new Label("Quantity"),
                quantitySpinner,
                phoneLabel,
                phoneField,
                removeButton,
                checkoutButton
        );

        // ====================================
        // CENTER CONTENT
        // ====================================

        VBox centerContent = new VBox();

        centerContent.getChildren().addAll(

                topBar,

                fastFoodLabel,
                fastFoodPane,

                desiFoodLabel,
                desiFoodPane,

                drinksLabel,
                drinksPane,

                dealsLabel,
                dealsPane
        );

        ScrollPane scrollPane = new ScrollPane();

        scrollPane.setContent(centerContent);

        scrollPane.setFitToWidth(true);
        StackPane contentArea =  new StackPane();
        contentArea.getChildren().add(scrollPane);
        //event handling
        logoutBtn.setOnAction(e ->
        {
            LoginPage login = new LoginPage();

            login.show(stage);
        });
        homeBtn.setOnAction(e ->
        {
        	mainLayout.setRight(null);
            VBox profilePage = new VBox(15);

            profilePage.setPadding(
                    new Insets(30)
            );

            profilePage.getChildren().addAll(
                    new Label("Student Profile"),
                    new Label("Name: "
                            + Session.name),

                    new Label("Roll No: "
                            + Session.rollNo),

                    new Label("Department: "
                            + Session.department)
            );

            contentArea.getChildren().clear();

            contentArea.getChildren().add(
                    profilePage
            );
        });
        menuBtn.setOnAction(e ->
        {
        	mainLayout.setRight(null);
            contentArea.getChildren().clear();

            contentArea.getChildren().add(
                    scrollPane
            );
        });
        nutritionBtn.setOnAction(e ->
        {
        	mainLayout.setRight(null);
            VBox nutritionPage =
                    new VBox(10);

            nutritionPage.setPadding(
                    new Insets(20)
            );

            nutritionPage.getChildren().addAll(
                    new Label("Burger - 550 Calories"),
                    new Label("Pizza - 700 Calories"),
                    new Label("Fries - 350 Calories"),
                    new Label("Drink - 150 Calories"),
                    new Label("Samosa - 180 Calories"),
                    new Label("Pakora - 120 Calories"),
                    new Label("Vegetable Curry - 300 Calories"),
                    new Label("Biryani - 650 Calories"),
                    new Label("Cola - 140 Calories"),
                    new Label("Mango Shake - 350 Calories"),
                    new Label("Fresh Juice - 180 Calories"),
                    new Label("Burger Deal - 700 Calories"),
                    new Label("Pizza Deal - 900 Calories")
            );

            contentArea.getChildren().clear();

            contentArea.getChildren().add(
                    nutritionPage
            );
        });
        cartBtn.setOnAction(e ->
        {
        	mainLayout.setRight(cartPanel);
            VBox cartPage = new VBox(15);

            cartPage.setPadding(new Insets(20));

            Label title =
                    new Label("Shopping Cart");

            title.setFont(new Font("Arial", 24));

            cartPage.getChildren().addAll(
                    title,
                    cartArea,
                    totalLabel
            );

            contentArea.getChildren().clear();

            contentArea.getChildren().add(cartPage);
        });
        orderBtn.setOnAction(e ->
        {
        	mainLayout.setRight(null);
            VBox orderPage =
                    new VBox(15);
            orderPage.setAlignment(Pos.CENTER);
            orderPage.setPadding(
                    new Insets(20)
            );

            Label title =
                    new Label("Order History");

            TextArea history =
                    new TextArea();

            history.setEditable(false);

            history.setPrefWidth(800);
            history.setPrefHeight(500);
            

            try
            {
                File file =
                        new File("orders.txt");

                if(file.exists())
                {
                    Scanner sc =
                            new Scanner(file);

                    boolean showOrder = false;

                    while(sc.hasNextLine())
                    {
                        String line = sc.nextLine();

                        if(line.equals("Roll No: "
                                + Session.rollNo))
                        {
                            showOrder = true;
                        }

                        if(showOrder)
                        {
                            history.appendText(line + "\n");
                        }

                        if(showOrder &&
                           line.contains(
                           "--------------------------------"))
                        {
                            showOrder = false;
                        }
                    }

                    sc.close();
                }
            }

            catch(Exception ex)
            {
                ex.printStackTrace();
            }

            orderPage.getChildren().addAll(
                    title,
                    history
            );

            contentArea.getChildren().clear();

            contentArea.getChildren().add(
                    orderPage
            );
        });
        // ====================================
        // MAIN LAYOUT
        // ====================================

        mainLayout.setLeft(sidebar);
        mainLayout.setCenter(contentArea);
        mainLayout.setRight(null);

        Scene scene = new Scene(mainLayout, 1100, 700);

        stage.setScene(scene);

        stage.setTitle("Dashboard");
        stage.setResizable(true);
        stage.show();
    }

    // ====================================
    // SIDEBAR BUTTON METHOD
    // ====================================

    public Button createSidebarButton(String text)
    {
        Button button = new Button(text);

        button.setPrefWidth(180);
        button.setPrefHeight(45);

        button.setStyle(
                "-fx-background-color: #1E293B;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 15;" +
                "-fx-background-radius: 10;"
        );

        return button;
    }

    // ====================================
    // FOOD CARD METHOD
    // ====================================

    public void addFoodCard(
            TilePane pane,
            String name,
            double price,
            String imagePath
    )
    {
        VBox card = new VBox(12);

        card.setAlignment(Pos.CENTER);

        card.setPadding(new Insets(20));

        card.setPrefWidth(250);

        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 20;"
        );

        Image image = new Image(
                getClass().getResourceAsStream(imagePath)
        );

        ImageView imageView = new ImageView(image);

        imageView.setFitWidth(180);
        imageView.setFitHeight(140);

        Label nameLabel = new Label(name);

        nameLabel.setFont(new Font("Arial", 20));

        Label priceLabel = new Label("Rs " + price);

        priceLabel.setFont(new Font("Arial", 16));

        Button addButton = new Button("Add To Cart");

        addButton.setPrefWidth(150);
        addButton.setPrefHeight(40);

        addButton.setStyle(
                "-fx-background-color: orange;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14;" +
                "-fx-background-radius: 12;"
        );

        addButton.setOnAction(e ->
        {
        	String size = "";

        	double finalPrice = price;
        	int calories = 0;

        	if(name.equals("Burger"))
        	{
        	    ChoiceDialog<String> dialog =
        	            new ChoiceDialog<>(
        	            		"Medium - Rs 500",
        	                    "Small - Rs 350",
        	                    "Medium - Rs 500",
        	                    "Large - Rs 700"
        	            );

        	    dialog.setTitle("Choose Size");

        	    dialog.setHeaderText(
        	            "Select Burger Size"
        	    );

        	    size = dialog.showAndWait()
        	                 .orElse("Medium - Rs 500");

        	    if(size.contains("Small"))
        	    {
        	        finalPrice = 350;
        	        calories = 350;
        	    }
        	    else if(size.contains("Medium"))
        	    {
        	        finalPrice = 500;
        	        calories = 550;
        	    }
        	    else if(size.contains("Large"))
        	    {
        	        finalPrice = 700;
        	        calories = 800;
        	    }
        	}

        	else if(name.equals("Pizza"))
        	{
        	    ChoiceDialog<String> dialog =
        	            new ChoiceDialog<>(
        	            		 "Medium - Rs 900",
        	                     "Small - Rs 700",
        	                     "Medium - Rs 900",
        	                     "Large - Rs 1300"
        	            );

        	    dialog.setTitle("Choose Size");

        	    dialog.setHeaderText(
        	            "Select Pizza Size"
        	    );

        	    size = dialog.showAndWait()
        	                 .orElse("Medium - Rs 900");

        	    if(size.contains("Small"))
        	    {
        	        finalPrice = 700;
        	        calories = 500;
        	    }
        	    else if(size.contains("Medium"))
        	    {
        	        finalPrice = 900;
        	        calories = 700;
        	    }
        	    else if(size.contains("Large"))
        	    {
        	        finalPrice = 1300;
        	        calories = 1100;
        	    }
        	}
        	else if(name.equals("Fries"))
        	{
        	    calories = 350;
        	}
        	else if(name.equals("Drink"))
        	{
        	    calories = 150;
        	}
        	else if(name.equals("Samosa"))
        	{
        	    calories = 180;
        	}
        	else if(name.equals("Pakora"))
        	{
        	    calories = 120;
        	}
        	else if(name.equals("Vegetable Curry"))
        	{
        	    calories = 300;
        	}
        	else if(name.equals("Biryani"))
        	{
        	    calories = 650;
        	}
        	else if(name.equals("Cola"))
        	{
        	    calories = 140;
        	}
        	else if(name.equals("Mango Shake"))
        	{
        	    calories = 350;
        	}
        	else if(name.equals("Fresh Juice"))
        	{
        	    calories = 180;
        	}
        	else if(name.contains("Burger Deal"))
        	{
        	    calories = 700;
        	}
        	else if(name.contains("Pizza Deal"))
        	{
        	    calories = 900;
        	}
        	cart.add(name);

        	int qty =
        	        quantitySpinner.getValue();

        	total += finalPrice * qty;
        	totalCalories += calories * qty;
        	itemPrices.add(finalPrice * qty);
        	itemCalories.add(calories * qty);
        	cartArea.appendText(
        	        qty + " x " +
        	        name +
        	        " " +
        	        size +
        	        " - Rs " +
        	        (finalPrice * qty) +
        	        "\n"
        	);

        	totalLabel.setText(
        	        "Total: Rs " + total
        	);
        	caloriesLabel.setText(
        	        "Calories: "
        	        + totalCalories
        	);
        	Alert alert =
        	        new Alert(
        	                Alert.AlertType.INFORMATION
        	        );

        	alert.setTitle("Cart");

        	alert.setHeaderText(null);

        	alert.setContentText(
        	        name +
        	        " added to cart successfully!"
        	);

        	alert.show();
        });

        ScaleTransition hover = new ScaleTransition();

        hover.setDuration(Duration.seconds(0.3));

        card.setOnMouseEntered(e ->
        {
            hover.setNode(card);
            hover.setToX(1.05);
            hover.setToY(1.05);
            hover.playFromStart();
        });

        card.setOnMouseExited(e ->
        {
            hover.setNode(card);
            hover.setToX(1);
            hover.setToY(1);
            hover.playFromStart();
        });

        card.getChildren().addAll(
                imageView,
                nameLabel,
                priceLabel,
                addButton
        );

        pane.getChildren().add(card);
    }
}
