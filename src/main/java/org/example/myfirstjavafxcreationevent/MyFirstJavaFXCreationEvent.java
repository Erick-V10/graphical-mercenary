package org.example.myfirstjavafxcreationevent;

import javafx.application.Application;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.geometry.Insets;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

import java.util.Arrays;


public class MyFirstJavaFXCreationEvent extends Application implements EventHandler<ActionEvent> {

    Button mButton1;
    Button mButton2;
    Button bInfoAddSea;
    Button bInfoAddLand;
    Button bExit;

    TextField tf1;
    TextField tf2;
    TextField tf3;
    TextField tf4;
    TextField tf5;


    @ Override // Override the start method in the Application Class
    public void start(Stage primaryStage) throws Exception {

        mButton1 = new Button("Sea Mercenary");
        mButton2 = new Button("Land Mercenary");
        bInfoAddSea = new Button("Add Info");
        bInfoAddLand = new Button("Add Info");
        bExit = new Button("Exit");

        tf1 = new TextField();
        tf2 = new TextField();
        tf3 = new TextField();
        tf4 = new TextField();
        tf5 = new TextField();

        // Create a border Pane
        BorderPane mPane = new BorderPane();
        // Place nodes in the Pane
        mPane.setTop(getHBox());
        mPane.setLeft(getVBox());

        // Create a scene and place it in the stage
        Scene mscene = new Scene(mPane);
        primaryStage.setTitle("Create a Mercenary"); // Set the stage title
        primaryStage.setScene(mscene); // Place the scene in the stage
        primaryStage.show(); // Display the stage

    }

    public HBox getHBox() {
        HBox mHBox = new HBox(15);
        mHBox.setPadding(new Insets(15, 15, 15, 15));
        mHBox.setStyle("-fx-background-color: green");
        Button mButtonS = mButton1;
        Button mButtonL = mButton2;
        mHBox.getChildren().add(mButtonS);
        mHBox.getChildren().add(mButtonL);
        for (Button button : Arrays.asList(mButton1, mButton2)) {
            button.setOnAction(this);
        }
        ImageView mImage = new ImageView(new Image("https://images-wixmp-ed30a86b8c4ca887773594c2.wixmp.com/intermediary/f/9137621b-9996-4791-b597-42184e942a0c/dcwpf40-3579ef2f-a7b0-4e29-b259-c48df44f6aa6.jpg/v1/fill/w_760,h_1052,q_70,strp/mercenary_by_dusint_dcwpf40-pre.jpg"));
        mHBox.getChildren().add(mImage);
        return mHBox;
    }

    public VBox getVBox() {
        VBox mVBox = new VBox(15);
        mVBox.setPadding(new Insets(15, 5, 5, 5));
        Button mainExit = bExit;
        mVBox.getChildren().add(mainExit);
        bExit.setOnAction(this);
        return mVBox;
    }

    public void handle(ActionEvent actionEvent) {

        if(actionEvent.getSource() ==mButton1) {
            // Create a pane and set its properties
            GridPane mGPane = new GridPane();
            mGPane.setAlignment(Pos.CENTER);
            mGPane.setPadding(new Insets(11.5, 12.5, 13.5, 14.5));
            mGPane.setHgap(5.5);
            mGPane.setVgap(5.5);

            // Place nodes in the pane
            mGPane.add(new Label("Mercenary Name:"), 0, 0);
            TextField t1N = tf1;
            mGPane.add(t1N, 1, 0);
            mGPane.add(new Label("Salary:"), 0, 1);
            TextField t2S = tf2;
            mGPane.add(t2S, 1, 1);
            mGPane.add(new Label("Percent:"), 0, 2);
            TextField t3P = tf3;
            mGPane.add(t3P, 1, 2);
            mGPane.add(new Label("Skill:"), 0, 3);
            TextField t4SK = tf4;
            mGPane.add(t4SK, 1, 3);
            mGPane.add(new Label("Mercenary Sea:"), 0, 4);
            TextField t5SE = tf5;
            mGPane.add(t5SE, 1, 4);
            Button bInfoAddS = bInfoAddSea;
            Button bInfoExitS = bExit;
            mGPane.add(bInfoAddS, 1, 5);
            mGPane.add(bInfoExitS, 2, 5);
            GridPane.setHalignment(bInfoAddS, HPos.LEFT);
            GridPane.setHalignment(bInfoExitS, HPos.RIGHT);
            bInfoAddSea.setOnAction(this);
            bExit.setOnAction(this);

            // Create a scene and new stage, and place it in the stage
            Stage stageTwo = new Stage();
            stageTwo.setTitle("Mercenary Info");
            Scene gPScene = new Scene(mGPane);
            stageTwo.setScene(gPScene);
            stageTwo.show();
        }
        if(actionEvent.getSource()==mButton2) {
            // Create a pane and set its properties
            GridPane mGPane = new GridPane();
            mGPane.setAlignment(Pos.CENTER);
            mGPane.setPadding(new Insets(11.5, 12.5, 13.5, 14.5));
            mGPane.setHgap(5.5);
            mGPane.setVgap(5.5);

            // Place nodes in the pane
            mGPane.add(new Label("Mercenary Name:"), 0, 0);
            TextField t1N = tf1;
            mGPane.add(t1N, 1, 0);
            mGPane.add(new Label("Salary:"), 0, 1);
            TextField t2S = tf2;
            mGPane.add(t2S, 1, 1);
            mGPane.add(new Label("Percent:"), 0, 2);
            TextField t3P = tf3;
            mGPane.add(t3P, 1, 2);
            mGPane.add(new Label("Skill:"), 0, 3);
            TextField t4SK = tf4;
            mGPane.add(t4SK, 1, 3);
            mGPane.add(new Label("Mercenary Land:"), 0, 4);
            TextField t5LA = tf5;
            mGPane.add(t5LA, 1, 4);
            Button bInfoAddL = bInfoAddLand;
            Button bInfoExitL = bExit;
            mGPane.add(bInfoAddL, 1, 5);
            mGPane.add(bInfoExitL, 2, 5);
            GridPane.setHalignment(bInfoAddL, HPos.LEFT);
            GridPane.setHalignment(bInfoExitL, HPos.RIGHT);
            bInfoAddLand.setOnAction(this);
            bExit.setOnAction(this);

            // Create a scene and new stage, and place it in the stage
            Stage stageThree = new Stage();
            stageThree.setTitle("Mercenary Input");
            Scene gPScene = new Scene(mGPane);
            stageThree.setScene(gPScene);
            stageThree.show();
        }
        if(actionEvent.getSource()==bInfoAddSea) {
            Pane tPane = new Pane();
            tPane.setPadding(new Insets(5, 5, 5, 5));
            String mName = tf1.getText();
            Double mSalary = Double.valueOf(tf2.getText());
            Double mPercent = Double.valueOf(tf3.getText());
            String mSkill = tf4.getText();
            String mSea = tf5.getText();
            Text mDisplay = new Text("");
            mDisplay.setText("\nMercenary Name: " + mName + "\nMercenary Salary: " + mSalary + "\nMercenary Percent: " +
                    mPercent + "\nMercenary Skill: " + mSkill + "\nMercenary Sea: " + mSea);
            mDisplay.setFont(Font.font("Courier", FontWeight.BOLD, FontPosture.REGULAR, 15));
            tPane.getChildren().add(mDisplay);

            // Create a scene and new stage, and place it in the stage
            Stage stageFour = new Stage();
            stageFour.setTitle("Sea Mercenary Info");
            Scene tScene = new Scene(tPane);
            stageFour.setScene(tScene);
            stageFour.show();
        }
        if(actionEvent.getSource()==bInfoAddLand) {
            Pane tPane = new Pane();
            tPane.setPadding(new Insets(5, 5, 5, 5));
            String mName = tf1.getText();
            Double mSalary = Double.valueOf(tf2.getText());
            Double mPercent = Double.valueOf(tf3.getText());
            String mSkill = tf4.getText();
            String mLand = tf5.getText();
            Text mDisplay = new Text("");
            mDisplay.setText("\nMercenary Name: " + mName + "\nMercenary Salary: " + mSalary + "\nMercenary Percent: " +
                    mPercent + "\nMercenary Skill: " + mSkill + "\nMercenary Land: " + mLand);
            mDisplay.setFont(Font.font("Courier", FontWeight.BOLD, FontPosture.REGULAR, 15));
            tPane.getChildren().add(mDisplay);

            // Create a scene and new stage, and place it in the stage
            Stage stageFour = new Stage();
            stageFour.setTitle("Land Mercenary Info");
            Scene tScene = new Scene(tPane);
            stageFour.setScene(tScene);
            stageFour.show();
        }
        if(actionEvent.getSource()==bExit) {
            System.exit(0);
        }

    }

    public static void main(String[] args) {
        launch();
    }
}