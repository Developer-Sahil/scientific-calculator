import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class ScientificCalculator extends Application {
    
    private TextField display;
    private double result;
    private String lastOperator;
    private boolean startNewNumber;
    private boolean useRadians = true;
    private Button radButton;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Scientific Calculator");
        
        // Initialize variables
        result = 0;
        lastOperator = "";
        startNewNumber = true;
        
        // Create display
        display = new TextField("0");
        display.setEditable(false);
        display.setPrefHeight(60);
        display.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setStyle("-fx-background-color: #2c2c2c; -fx-text-fill: white; " +
                        "-fx-border-color: #444444; -fx-border-width: 2px;");
        
        // Create button grid
        GridPane grid = createButtonGrid();
        
        // Main layout
        VBox root = new VBox(10);
        root.setPadding(new Insets(15));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(display, grid);
        root.setStyle("-fx-background-color: #1e1e1e;");
        
        Scene scene = new Scene(root, 400, 550);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }
    
    private GridPane createButtonGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setAlignment(Pos.CENTER);
        
        // Button data: [text, row, col, colspan, style]
        String[][] buttons = {
            {"sin", "0", "0", "1", "function"},
            {"cos", "0", "1", "1", "function"},
            {"tan", "0", "2", "1", "function"},
            {"ln", "0", "3", "1", "function"},
            {"log", "0", "4", "1", "function"},
            
            {"asin", "1", "0", "1", "function"},
            {"acos", "1", "1", "1", "function"},
            {"atan", "1", "2", "1", "function"},
            {"sqrt", "1", "3", "1", "function"},
            {"x^2", "1", "4", "1", "function"},
            
            {"x^y", "2", "0", "1", "function"},
            {"e", "2", "1", "1", "function"},
            {"pi", "2", "2", "1", "function"},
            {"1/x", "2", "3", "1", "function"},
            {"+/-", "2", "4", "1", "function"},
            
            {"C", "3", "0", "1", "clear"},
            {"CE", "3", "1", "1", "clear"},
            {"<", "3", "2", "1", "clear"},
            {"(", "3", "3", "1", "operator"},
            {")", "3", "4", "1", "operator"},
            
            {"7", "4", "0", "1", "number"},
            {"8", "4", "1", "1", "number"},
            {"9", "4", "2", "1", "number"},
            {"/", "4", "3", "1", "operator"},
            {"x!", "4", "4", "1", "function"},
            
            {"4", "5", "0", "1", "number"},
            {"5", "5", "1", "1", "number"},
            {"6", "5", "2", "1", "number"},
            {"*", "5", "3", "1", "operator"},
            {"Rad", "5", "4", "1", "mode"},
            
            {"1", "6", "0", "1", "number"},
            {"2", "6", "1", "1", "number"},
            {"3", "6", "2", "1", "number"},
            {"-", "6", "3", "1", "operator"},
            {"exp", "6", "4", "1", "function"},
            
            {"0", "7", "0", "2", "number"},
            {".", "7", "2", "1", "number"},
            {"+", "7", "3", "1", "operator"},
            {"=", "7", "4", "1", "equals"}
        };
        
        for (String[] buttonData : buttons) {
            Button btn = createButton(buttonData[0], buttonData[4]);
            int row = Integer.parseInt(buttonData[1]);
            int col = Integer.parseInt(buttonData[2]);
            int colspan = Integer.parseInt(buttonData[3]);
            
            if (buttonData[0].equals("Rad")) {
                radButton = btn;
            }
            
            grid.add(btn, col, row, colspan, 1);
        }
        
        return grid;
    }
    
    private Button createButton(String text, String type) {
        Button btn = new Button(text);
        btn.setPrefSize(70, 50);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        String style = "";
        switch (type) {
            case "number":
                style = "-fx-background-color: #404040; -fx-text-fill: white; " +
                       "-fx-border-color: #606060; -fx-border-radius: 5px; " +
                       "-fx-background-radius: 5px;";
                break;
            case "operator":
                style = "-fx-background-color: #ff9500; -fx-text-fill: white; " +
                       "-fx-border-color: #ffb84d; -fx-border-radius: 5px; " +
                       "-fx-background-radius: 5px;";
                break;
            case "function":
                style = "-fx-background-color: #505050; -fx-text-fill: #00ccff; " +
                       "-fx-border-color: #707070; -fx-border-radius: 5px; " +
                       "-fx-background-radius: 5px;";
                break;
            case "clear":
                style = "-fx-background-color: #ff6b6b; -fx-text-fill: white; " +
                       "-fx-border-color: #ff8e8e; -fx-border-radius: 5px; " +
                       "-fx-background-radius: 5px;";
                break;
            case "equals":
                style = "-fx-background-color: #4ecdc4; -fx-text-fill: white; " +
                       "-fx-border-color: #7dd3db; -fx-border-radius: 5px; " +
                       "-fx-background-radius: 5px;";
                break;
            case "mode":
                style = "-fx-background-color: #9b59b6; -fx-text-fill: white; " +
                       "-fx-border-color: #be7dce; -fx-border-radius: 5px; " +
                       "-fx-background-radius: 5px;";
                break;
            default:
                style = "-fx-background-color: #404040; -fx-text-fill: white;";
        }
        
        btn.setStyle(style);
        
        final String baseStyle = style;
        btn.setOnMouseEntered(e -> btn.setStyle(baseStyle + "-fx-opacity: 0.8;"));
        btn.setOnMouseExited(e -> btn.setStyle(baseStyle));
        
        btn.setOnAction(e -> handleButtonClick(text));
        
        return btn;
    }
    
    private void handleButtonClick(String buttonText) {
        try {
            switch (buttonText) {
                case "0": case "1": case "2": case "3": case "4":
                case "5": case "6": case "7": case "8": case "9":
                case ".":
                    handleNumber(buttonText);
                    break;
                    
                case "+": case "-": case "*": case "/":
                    handleOperator(buttonText);
                    break;
                    
                case "sin": case "cos": case "tan":
                case "asin": case "acos": case "atan":
                case "ln": case "log": case "sqrt": case "x^2":
                case "1/x": case "x!": case "exp":
                    handleFunction(buttonText);
                    break;
                    
                case "pi":
                    display.setText(formatResult(Math.PI));
                    startNewNumber = true;
                    break;
                case "e":
                    display.setText(formatResult(Math.E));
                    startNewNumber = true;
                    break;
                    
                case "x^y":
                    handleOperator("^");
                    break;
                    
                case "+/-":
                    if (!display.getText().equals("0") && !display.getText().equals("Error")) {
                        double current = Double.parseDouble(display.getText());
                        display.setText(formatResult(-current));
                    }
                    break;
                    
                case "C":
                    clear();
                    break;
                case "CE":
                    display.setText("0");
                    startNewNumber = true;
                    break;
                case "<":
                    backspace();
                    break;
                    
                case "Rad":
                    useRadians = !useRadians;
                    if (radButton != null) {
                        radButton.setText(useRadians ? "Rad" : "Deg");
                    }
                    break;
                    
                case "=":
                    calculate();
                    break;
                    
                case "(": case ")":
                    // Placeholder for future implementation
                    break;
            }
        } catch (NumberFormatException e) {
            display.setText("Error");
            startNewNumber = true;
        } catch (Exception e) {
            display.setText("Error");
            startNewNumber = true;
        }
    }
    
    private void handleNumber(String number) {
        if (startNewNumber) {
            if (number.equals(".")) {
                display.setText("0.");
            } else {
                display.setText(number);
            }
            startNewNumber = false;
        } else {
            String current = display.getText();
            if (number.equals(".") && current.contains(".")) {
                return;
            }
            if (current.equals("0") && !number.equals(".")) {
                display.setText(number);
            } else {
                display.setText(current + number);
            }
        }
    }
    
    private void handleOperator(String operator) {
        if (!startNewNumber && !lastOperator.isEmpty()) {
            calculate();
        }
        lastOperator = operator;
        result = Double.parseDouble(display.getText());
        startNewNumber = true;
    }
    
    private void handleFunction(String function) {
        double value = Double.parseDouble(display.getText());
        double functionResult = 0;
        
        switch (function) {
            case "sin":
                functionResult = Math.sin(useRadians ? value : Math.toRadians(value));
                break;
            case "cos":
                functionResult = Math.cos(useRadians ? value : Math.toRadians(value));
                break;
            case "tan":
                functionResult = Math.tan(useRadians ? value : Math.toRadians(value));
                break;
            case "asin":
                functionResult = Math.asin(value);
                if (!useRadians) functionResult = Math.toDegrees(functionResult);
                break;
            case "acos":
                functionResult = Math.acos(value);
                if (!useRadians) functionResult = Math.toDegrees(functionResult);
                break;
            case "atan":
                functionResult = Math.atan(value);
                if (!useRadians) functionResult = Math.toDegrees(functionResult);
                break;
            case "ln":
                functionResult = Math.log(value);
                break;
            case "log":
                functionResult = Math.log10(value);
                break;
            case "sqrt":
                functionResult = Math.sqrt(value);
                break;
            case "x^2":
                functionResult = value * value;
                break;
            case "1/x":
                if (value == 0) {
                    display.setText("Error");
                    startNewNumber = true;
                    return;
                }
                functionResult = 1.0 / value;
                break;
            case "x!":
                functionResult = factorial(value);
                break;
            case "exp":
                functionResult = Math.exp(value);
                break;
        }
        
        display.setText(formatResult(functionResult));
        startNewNumber = true;
    }
    
    private void calculate() {
        if (lastOperator.isEmpty()) return;
        
        double currentValue = Double.parseDouble(display.getText());
        
        switch (lastOperator) {
            case "+":
                result += currentValue;
                break;
            case "-":
                result -= currentValue;
                break;
            case "*":
                result *= currentValue;
                break;
            case "/":
                if (currentValue == 0) {
                    display.setText("Error");
                    lastOperator = "";
                    startNewNumber = true;
                    return;
                }
                result /= currentValue;
                break;
            case "^":
                result = Math.pow(result, currentValue);
                break;
        }
        
        display.setText(formatResult(result));
        lastOperator = "";
        startNewNumber = true;
    }
    
    private double factorial(double n) {
        if (n < 0 || n != Math.floor(n)) {
            throw new IllegalArgumentException("Factorial requires non-negative integer");
        }
        if (n > 170) {
            return Double.POSITIVE_INFINITY;
        }
        double factResult = 1;
        for (int i = 2; i <= n; i++) {
            factResult *= i;
        }
        return factResult;
    }
    
    private String formatResult(double value) {
        if (Double.isInfinite(value)) {
            return "Infinity";
        }
        if (Double.isNaN(value)) {
            return "Error";
        }
        
        if (value == Math.floor(value) && !Double.isInfinite(value) && Math.abs(value) < 1e10) {
            return String.format("%.0f", value);
        } else {
            String formatted = String.format("%.10g", value);
            return formatted;
        }
    }
    
    private void clear() {
        display.setText("0");
        result = 0;
        lastOperator = "";
        startNewNumber = true;
    }
    
    private void backspace() {
        String current = display.getText();
        if (current.equals("Error") || current.equals("Infinity")) {
            display.setText("0");
            startNewNumber = true;
            return;
        }
        if (current.length() > 1) {
            display.setText(current.substring(0, current.length() - 1));
        } else {
            display.setText("0");
            startNewNumber = true;
        }
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}