import javafx.animation.ScaleTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.effect.BoxBlur;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class CalculatorApp extends Application {

    private TextField display = new TextField();
    private double firstOperand = 0;
    private String operator = "";
    private boolean startOfNumber = true;

    @Override
    public void start(Stage primaryStage) {

        primaryStage.setTitle("✨Calculator JavaFX✨");

        VBox root = new VBox(15);
        root.setPadding(new Insets(20));

        BackgroundFill gradient = new BackgroundFill(
                new LinearGradient(
                        0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                        new Stop(0, Color.web("#ffd4fb")),
                        new Stop(1, Color.web("#c9eaff"))
                ),
                CornerRadii.EMPTY,
                Insets.EMPTY
        );

        root.setBackground(new Background(gradient));

        display.setEditable(false);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setPrefHeight(60);
        display.setStyle(
                "-fx-font-size: 26px;" +
                "-fx-background-radius: 25;" +
                "-fx-background-color: rgba(255,255,255,0.35);" +
                "-fx-text-fill: black;"
        );

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(15));
        grid.setHgap(10);
        grid.setVgap(10);

        String[][] labels = {
                {"7", "8", "9", "/"},
                {"4", "5", "6", "*"},
                {"1", "2", "3", "-"},
                {"0", "C", "=", "+"}
        };

        for (int i = 0; i < labels.length; i++) {
            for (int j = 0; j < labels[i].length; j++) {
                String text = labels[i][j];
                Button btn = createFancyButton(text);
                btn.setOnAction(e -> handle(text));
                grid.add(btn, j, i);
            }
        }

        root.getChildren().addAll(display, grid);

        Scene scene = new Scene(root, 300, 380);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private Button createFancyButton(String text) {

        Button btn = new Button(text);
        btn.setPrefSize(60, 60);

        String bg;
        if (text.equals("C")) bg = "#ff4444";
        else if ("+-*/=".contains(text)) bg = "#7a5cff";
        else bg = "#333333";

        btn.setStyle(
                "-fx-background-color: " + bg + ";" +
                "-fx-font-size: 22px;" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 35;" +
                "-fx-border-radius: 35;"
        );

        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.rgb(0, 0, 0, 0.35));
        shadow.setRadius(10);
        btn.setEffect(shadow);

        btn.setOnMouseEntered(e -> {
            btn.setScaleX(1.07);
            btn.setScaleY(1.07);
        });

        btn.setOnMouseExited(e -> {
            btn.setScaleX(1.0);
            btn.setScaleY(1.0);
        });

        btn.setOnMousePressed(e -> {
            ScaleTransition press = new ScaleTransition(Duration.millis(80), btn);
            press.setToX(0.9);
            press.setToY(0.9);
            press.play();
        });

        btn.setOnMouseReleased(e -> {
            ScaleTransition release = new ScaleTransition(Duration.millis(80), btn);
            release.setToX(1.07);
            release.setToY(1.07);
            release.play();
        });

        return btn;
    }

    private void handle(String value) {
        if (value.matches("[0-9]")) {
            if (startOfNumber) {
                display.setText(value);
                startOfNumber = false;
            } else {
                display.appendText(value);
            }
        }
        else if ("+-*/".contains(value)) {
            firstOperand = Double.parseDouble(display.getText());
            operator = value;
            startOfNumber = true;
        }
        else if (value.equals("=")) {
            calculate();
            operator = "";
            startOfNumber = true;
        }
        else if (value.equals("C")) {
            display.setText("0");
            firstOperand = 0;
            operator = "";
            startOfNumber = true;
        }
    }

    private void calculate() {
        if (operator.isEmpty()) return;

        double second = Double.parseDouble(display.getText());
        double result = 0;

        switch (operator) {
            case "+": result = firstOperand + second; break;
            case "-": result = firstOperand - second; break;
            case "*": result = firstOperand * second; break;
            case "/":
                if (second == 0) {
                    display.setText("Error");
                    return;
                }
                result = firstOperand / second;
                break;
        }

        display.setText(String.valueOf(result));
        firstOperand = result;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
