import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;

public class Calculator extends Application {
    public double result=0;
    public boolean check=false;
    public void start(Stage stage){
        StackPane stack = new StackPane();
        GridPane root= new GridPane();
        stack.getChildren().add(root);
        stack.setAlignment(Pos.CENTER);
        root.setMinSize(300, 430);
        root.setMaxSize(300, 430);
        root.setPadding(new Insets(10,10,10,10));
        root.setHgap(15);
        root.setVgap(15);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-border-color:black;-fx-border-width:2; -fx-border-radius:10; -fx-background-radius:10; -fx-background-color:black;-fx-effect: dropshadow(gaussian, rgb(255, 255, 255), 15, 0.5, 0, 0);");
        TextField display = new TextField();
        display.setStyle("-fx-background-color: black; -fx-control-inner-background: black;-fx-border-color: transparent;-fx-border-width:2;-fx-border-radius:20;-fx-background-insets: 0;-fx-background-radius:15; -fx-effect: dropshadow(gaussian, rgb(255, 255, 255), 15, 0.5, 0, 0);");
        display.setFont(new javafx.scene.text.Font(20));
        display.setEditable(false);
        display.setPrefHeight(50);

        Button oneButton= new Button("1");
        oneButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        oneButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button twoButton= new Button("2");
        twoButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        twoButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button threeButton= new Button("3");
        threeButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        threeButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button fourButton= new Button("4");
        fourButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        fourButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button fiveButton= new Button("5");
        fiveButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        fiveButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button sixButton= new Button("6");
        sixButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        sixButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button sevenButton= new Button("7");
        sevenButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        sevenButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button eightButton= new Button("8");
        eightButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        eightButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button nineButton= new Button("9");
        nineButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        nineButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button zeroButton= new Button("0");
        zeroButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        zeroButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button pluseButton= new Button("+");
        pluseButton.setStyle("-fx-background-color:orange; -fx-background-radius:30;-fx-font-weight: bold;");
        pluseButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button minusButton= new Button("-");
        minusButton.setStyle("-fx-background-color:orange; -fx-background-radius:30;-fx-font-weight: bold;");
        minusButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button divisionButton= new Button("/");
        divisionButton.setStyle("-fx-background-color:orange; -fx-background-radius:30;-fx-font-weight: bold;");
        divisionButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button multiplicationButton= new Button("x");
        multiplicationButton.setStyle("-fx-background-color:orange; -fx-background-radius:30;-fx-font-weight: bold;");
        multiplicationButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button dotButton= new Button(".");
        dotButton.setStyle("-fx-background-color:orange; -fx-background-radius:30;-fx-font-weight: bold;");
        dotButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button moduloButton= new Button("%");
        moduloButton.setStyle("-fx-background-color:orange; -fx-background-radius:30;-fx-font-weight: bold;");
        moduloButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button squareRootButton= new Button("\u221A");
        squareRootButton.setStyle("-fx-background-color:orange; -fx-background-radius:30;-fx-font-weight: bold;");
        squareRootButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button squareButton= new Button("x\u00B2");
        squareButton.setStyle("-fx-background-color:orange; -fx-background-radius:30;-fx-font-weight: bold;");
        squareButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button equalsButton= new Button("=");
        equalsButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        equalsButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button AlldeleteButton= new Button("AC");
        AlldeleteButton.setStyle("-fx-background-color:red; -fx-background-radius:30;-fx-font-weight: bold;");
        AlldeleteButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button deleteButton= new Button("DEL");
        deleteButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        deleteButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button openButton= new Button("(");
        openButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        openButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button closeButton= new Button(")");
        closeButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        closeButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button sinButton= new Button("Sin");
        sinButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        sinButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button cosButton= new Button("Cos");
        cosButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        cosButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button tanButton= new Button("Tan");
        tanButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        tanButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button lnButton= new Button("ln");
        lnButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        lnButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button logButton= new Button("log");
        logButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        logButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button powerButton= new Button("x\u207B\u00B9");
        powerButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        powerButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Button cubeButton= new Button("x\u00B3");
        cubeButton.setStyle("-fx-background-color:lightgray; -fx-background-radius:30;-fx-font-weight: bold;");
        cubeButton.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        String normalStyle = "-fx-background-color:lightgray; -fx-font-weight: bold;-fx-background-radius:30;-fx-effect: dropshadow(gaussian, rgba(101, 88, 240, 0.2), 5, 0.3, 0, 1);";
        String hoverStyle  = "-fx-background-color:lightgray; -fx-font-weight: bold;-fx-background-radius:30;" +"-fx-scale-x:1.1; -fx-scale-y:1.1;-fx-effect: dropshadow(gaussian, rgba(255,255,255,0.4), 8, 0.4, 0, 2);";    
        
        String redNormal = "-fx-background-color:red; -fx-text-fill:white;-fx-font-weight:bold; -fx-font-color:white; -fx-background-radius:30;";
        String redHover  = "-fx-background-color:red; -fx-text-fill:white;-fx-font-weight:bold; -fx-background-radius:30; -fx-font-color:white;" +"-fx-scale-x:1.1; -fx-scale-y:1.1;"+ "-fx-effect: dropshadow(gaussian, rgba(255,0,0,0.5), 10, 0.4, 0, 2);";

        String blueNormal = "-fx-background-color:lightblue; -fx-font-weight:bold; -fx-background-radius:30;";
        String blueHover  = "-fx-background-color:lightblue; -fx-font-weight:bold; -fx-background-radius:30;" + "-fx-scale-x:1.1; -fx-scale-y:1.1;" + "-fx-effect: dropshadow(gaussian, rgba(0,150,255,0.5), 10, 0.4, 0, 2);";
        
        Button[] redButtons = {
            AlldeleteButton, deleteButton
        };
        Button[] blueButtons = {
            pluseButton, minusButton, multiplicationButton, divisionButton,
            dotButton, logButton, powerButton,
            threeButton, sevenButton, equalsButton
        };
        Button[] normalButtons = {
            oneButton, twoButton, fourButton, fiveButton, sixButton,
            eightButton, nineButton, zeroButton,
            sinButton, cosButton, tanButton, lnButton,
            squareButton, squareRootButton, cubeButton,
            moduloButton, openButton, closeButton
        };

        for (Button btn : redButtons) {
            applyHoverEffect(btn, redNormal, redHover);
        }

        for (Button btn : blueButtons) {
            applyHoverEffect(btn, blueNormal, blueHover);
        }

        for (Button btn : normalButtons) {
            applyHoverEffect(btn, normalStyle, hoverStyle);
        }

        double width = 53;
        double height = 53;
        oneButton.setPrefSize(width,height);
        twoButton.setPrefSize(width,height);
        threeButton.setMaxWidth(53);
        fourButton.setMaxWidth(53);
        fiveButton.setPrefSize(width,height);
        sixButton.setPrefSize(width,height);
        sevenButton.setMaxWidth(53);
        eightButton.setMaxWidth(53);
        nineButton.setPrefSize(width,height);
        zeroButton.setPrefSize(width,height);
        pluseButton.setPrefSize(width,height);
        pluseButton.setPrefSize(width,height);
        minusButton.setPrefSize(width,height);
        minusButton.setPrefSize(width,height);
        multiplicationButton.setPrefSize(width,height);
        multiplicationButton.setPrefSize(width,height);
        divisionButton.setMaxWidth(53);
        divisionButton.setPrefSize(width,height);
        dotButton.setMaxWidth(53);
        equalsButton.setPrefSize(width,height);
        equalsButton.setMaxWidth(53);
        moduloButton.setPrefSize(width,height);
        deleteButton.setMaxWidth(53);
        AlldeleteButton.setMaxWidth(53);
        openButton.setPrefSize(width,height);
        closeButton.setPrefSize(width,height);
        sinButton.setPrefSize(width,height);
        cosButton.setPrefSize(width,height);
        tanButton.setPrefSize(width,height);
        logButton.setMaxWidth(53);
        lnButton.setPrefSize(width,height);
        cubeButton.setPrefSize(width,height);
        powerButton.setMaxWidth(53);

        root.add(display, 0, 0, 4, 1);
        root.add(pluseButton, 0, 2);
        root.add(minusButton, 1, 2);
        root.add(multiplicationButton, 2, 2);
        root.add(divisionButton, 3, 2);
        root.add(moduloButton, 0, 3);
        root.add(squareRootButton, 1, 3);
        root.add(squareButton, 2, 3);
        root.add(dotButton, 3, 3);
        root.add(deleteButton, 3, 1);
        root.add(openButton, 0, 4);
        root.add(closeButton, 1, 4);
        root.add(lnButton, 2, 4);
        root.add(logButton, 3, 4);
        root.add(sinButton, 0, 5);
        root.add(cosButton, 1, 5);
        root.add(tanButton, 2, 5);
        root.add(powerButton, 3, 5);
        root.add(threeButton, 3, 6);
        root.add(sevenButton,3,7);
        root.add(equalsButton,3,8);
        root.add(cubeButton, 0, 6);
        root.add(fourButton,0,7);
        root.add(eightButton,0,8);
        root.add(oneButton, 1, 6);
        root.add(fiveButton,1,7);
        root.add(nineButton,1,8);
        root.add(twoButton, 2, 6);
        root.add(sixButton,2,7);
        root.add(zeroButton,2,8);
        root.add(AlldeleteButton, 0, 1);
        oneButton.setOnAction(e -> {
            if(check==true){
                display.setText("1");
                check=false;
            }else{
                display.setText(display.getText() + "1");
            }
        });
        twoButton.setOnAction(e -> {
            if(check==true){
                display.setText("2");
                check=false;
            }else{
                display.setText(display.getText() + "2");
            }
        });
        threeButton.setOnAction(e ->{
            if(check==true){
                display.setText("3");
                check=false;
            }else{
                display.setText(display.getText() + "3");
            }
        });
        fourButton.setOnAction(e ->{
             if(check==true){
                display.setText("4");
                check=false;
            }else{
                display.setText(display.getText() + "4");
            }
        }); 
        fiveButton.setOnAction(e ->{
            if(check==true){
                display.setText("5");
                check=false;
            }else{
                display.setText(display.getText() + "5");
            }
        }); 
        sixButton.setOnAction(e -> {
            if(check==true){
                display.setText("6");
                check=false;
            }else{
                display.setText(display.getText() + "6");
            }
        });
        sevenButton.setOnAction(e -> {
            if(check==true){
                display.setText("7");
                check=false;
            }else{
                display.setText(display.getText() + "7");
            }
        });
        eightButton.setOnAction(e -> {
            if(check==true){
                display.setText("8");
                check=false;
            }else{
                display.setText(display.getText() + "8");
            }
        });
        nineButton.setOnAction(e ->{
            if(check==true){
                display.setText("9");
                check=false;
            }else{
                display.setText(display.getText() + "9");
            }
        }); 
        zeroButton.setOnAction(e ->{
            if(check==true){
                display.setText("0");
                check=false;
            }else{
                display.setText(display.getText() + "0");
            }
        }); 

        pluseButton.setOnAction(e ->{
            if (check==true) {
                display.setText(String.valueOf(result) + "+");
                check = false;
            } else {
                display.setText(display.getText() + "+");
            }
        }); 
        minusButton.setOnAction(e ->{
            if (check==true) {
                display.setText(String.valueOf(result) + "-");
                check = false;
            } else {
                display.setText(display.getText() + "-");
            }
        });
        multiplicationButton.setOnAction(e ->{
            if (check==true) {
                display.setText(String.valueOf(result) + "x");
                check = false;
            } else {
                display.setText(display.getText() + "x");
            }
        }); 
        divisionButton.setOnAction(e ->{
            if (check==true) {
                display.setText(String.valueOf(result) + "/");
                check = false;
            } else {
                display.setText(display.getText() + "/");
            }
        }); 
        AlldeleteButton.setOnAction(e -> {
            display.clear();
            check = false;   
        });

        dotButton.setOnAction(e -> {
            if (check == true) {
                display.setText("0.");
                check = false;
            } else {
                String text = display.getText();
            if (!text.endsWith(".") && !lastNumberHasDot(text)) {
                display.setText(text + ".");
            }
        }
    });

        squareButton.setOnAction(e -> {   
            display.setText(display.getText() + "\u00B2");
        });
    
        squareRootButton.setOnAction(e -> { 
            display.setText(display.getText() + "√");
        });

        moduloButton.setOnAction(e -> {
            display.setText(display.getText() + "%");
        });
        logButton.setOnAction(e -> {
            display.setText(display.getText() + "log");
        });

        lnButton.setOnAction(e -> {
            display.setText(display.getText() + "ln");
        });

        sinButton.setOnAction(e -> {
            display.setText(display.getText() + "sin");
        });

        cosButton.setOnAction(e -> {
            display.setText(display.getText() + "cos");
        });

        tanButton.setOnAction(e -> {
            display.setText(display.getText() + "tan");
        });

        cubeButton.setOnAction(e -> {
            display.setText(display.getText() + "\u00B3");
        });

        powerButton.setOnAction(e -> {
            display.setText(display.getText() + "\u207B\u00B9");
        });
        
        openButton.setOnAction(e -> {
            display.setText(display.getText() + "(");
        });

        closeButton.setOnAction(e -> {
            display.setText(display.getText() + ")");
        });

       deleteButton.setOnAction(e -> {
            String text = display.getText();
            if (text.isEmpty()) return;

            if (text.endsWith("sin") && text.length() >= 3) {
                display.setText(text.substring(0, text.length() - 3));
            }
            else if (text.endsWith("cos") && text.length() >= 3) {
                display.setText(text.substring(0, text.length() - 3));
            }
            else if (text.endsWith("tan") && text.length() >= 3) {
                display.setText(text.substring(0, text.length() - 3));
            }
            else if (text.endsWith("log") && text.length() >= 3) {
                display.setText(text.substring(0, text.length() - 3));
            }
            else if (text.endsWith("ln") && text.length() >= 2) {
                display.setText(text.substring(0, text.length() - 2));
            }
            else {
                display.setText(text.substring(0, text.length() - 1));
            }
        });

        equalsButton.setOnAction(e -> {
            try {
                String expression = display.getText();

                while (expression.contains("√")) {
                    int index = expression.indexOf("√");
                    int j = index + 1;
                    String number = "";

                    while (j < expression.length() &&
                        (Character.isDigit(expression.charAt(j)) || expression.charAt(j)=='.')) {
                        number += expression.charAt(j);
                        j++;
                    }
                    if (number.isEmpty()) {
                        display.setText("Error");
                        return;
                    }

                    double value = Double.parseDouble(number);
                    if (value < 0) {
                        display.setText("Error");
                        return;
                    }

                    double root2 = Math.sqrt(value);
                    String a;
                    if (root2 == (int) root2) {
                        a = String.valueOf((int) root2);
                    } else {
                        a = String.valueOf(root2);
                    }

                    expression = expression.substring(0, index)
                            + a
                            + expression.substring(j);
                }

                while (expression.contains("\u00B2")) {
                    int index1 = expression.indexOf("\u00B2");
                    int i = index1 - 1;
                    String number1 = "";

                    while (i >= 0 &&
                        (Character.isDigit(expression.charAt(i)) || expression.charAt(i)=='.')) {
                        number1 = expression.charAt(i) + number1;
                        i--;
                    }
                    if (number1.isEmpty()) {
                        display.setText("Error");
                        return;
                    }
                    double value1 = Double.parseDouble(number1);
                    double square = value1 * value1;

                    String b;
                    if (square == (int) square) {
                        b = String.valueOf((int) square);
                    } else {
                        b = String.valueOf(square);
                    }

                    expression = expression.substring(0, i + 1)+ b+ expression.substring(index1 + 1);           
                }

                while (expression.contains("%")) {
                    int index = expression.indexOf("%");
                    int i = index - 1;
                    String number = "";

                    while (i >= 0 &&
                        (Character.isDigit(expression.charAt(i)) || expression.charAt(i)=='.')) {
                        number = expression.charAt(i) + number;
                        i--;
                    }
                    if (number.isEmpty()) {
                        display.setText("Error");
                        return;
                    }

                    double value2 = Double.parseDouble(number);
                    double percent = value2 / 100.0;
                    String c;
                    if (percent == (int) percent) {
                        c = String.valueOf((int) percent);
                    } else {
                        c = String.valueOf(percent);
                    }
                    expression = expression.substring(0, i + 1)+ c + expression.substring(index + 1);       
                }

                while (expression.contains("log")) {
                    int index = expression.indexOf("log");
                    int j = index + 3;
                    String number = "";

                    while (j < expression.length() &&
                        (Character.isDigit(expression.charAt(j)) || expression.charAt(j)=='.')) {
                        number += expression.charAt(j);
                        j++;
                    }
                    if (number.isEmpty()) {
                        display.setText("Error");
                        return;
                    }
                    double value = Double.parseDouble(number);
                    double resultLog = Math.log10(value);

                    String d;
                    if (resultLog == (int) resultLog) {
                        d = String.valueOf((int) resultLog);
                    } else {
                        d = String.valueOf(resultLog);
                    }

                    expression = expression.substring(0, index) + d + expression.substring(j);
                }

                while (expression.contains("ln")) {
                    int index = expression.indexOf("ln");
                    int j = index + 2;
                    String number = "";

                    while (j < expression.length() &&
                        (Character.isDigit(expression.charAt(j)) || expression.charAt(j)=='.')) {
                        number += expression.charAt(j);
                        j++;
                    }
                    if (number.isEmpty()) {
                        display.setText("Error");
                        return;
                    }
                    double value = Double.parseDouble(number);
                    double resultLn = Math.log(value);

                    String m;
                    if (resultLn == (int) resultLn) {
                        m = String.valueOf((int) resultLn);
                    } else {
                        m = String.valueOf(resultLn);
                    }

                    expression = expression.substring(0, index) + m + expression.substring(j);
                }

                while (expression.contains("sin")) {
                    int index = expression.indexOf("sin");
                    int j = index + 3;
                    String number = "";

                    while (j < expression.length() &&
                        (Character.isDigit(expression.charAt(j)) || expression.charAt(j)=='.')) {
                        number += expression.charAt(j);
                        j++;
                    }
                    if (number.isEmpty()) {
                        display.setText("Error");
                        return;
                    }

                    double value = Double.parseDouble(number);
                    double resultSin = Math.sin(Math.toRadians(value));
                    resultSin = Math.round(resultSin * 100000.0) / 100000.0;

                    String f;
                    if (resultSin == (int) resultSin) {
                        f = String.valueOf((int) resultSin);
                    } else {
                        f = String.valueOf(resultSin);
                    }

                    expression = expression.substring(0, index) + f + expression.substring(j);
                }

                while (expression.contains("cos")) {
                    int index = expression.indexOf("cos");
                    int j = index + 3;
                    String number = "";

                    while (j < expression.length() &&
                        (Character.isDigit(expression.charAt(j)) || expression.charAt(j)=='.')) {
                        number += expression.charAt(j);
                        j++;
                    }
                    if (number.isEmpty()) {
                        display.setText("Error");
                        return;
                    }

                    double value = Double.parseDouble(number);
                    double resultCos = Math.cos(Math.toRadians(value));

                    String g;
                    if (resultCos == (int) resultCos) {
                        g = String.valueOf((int) resultCos);
                    } else {
                        g = String.valueOf(resultCos);
                    }

                    expression = expression.substring(0, index) + g + expression.substring(j);
                }

                while (expression.contains("tan")) {
                    int index = expression.indexOf("tan");
                    int j = index + 3;
                    String number = "";

                    while (j < expression.length() &&
                        (Character.isDigit(expression.charAt(j)) || expression.charAt(j)=='.')) {
                        number += expression.charAt(j);
                        j++;
                    }
                    if (number.isEmpty()) {
                        display.setText("Error");
                        return;
                    }

                    double value = Double.parseDouble(number);
                    double resultTan = Math.tan(Math.toRadians(value));

                    String h;
                    if (resultTan == (int) resultTan) {
                        h = String.valueOf((int) resultTan);
                    } else {
                        h = String.valueOf(resultTan);
                    }

                    expression = expression.substring(0, index) + h + expression.substring(j);
                }

                while (expression.contains("\u00B3")) {
                    int index1 = expression.indexOf("\u00B3");
                    int i = index1 - 1;
                    String number1 = "";

                    while (i >= 0 &&
                        (Character.isDigit(expression.charAt(i)) || expression.charAt(i)=='.')) {
                        number1 = expression.charAt(i) + number1;
                        i--;
                    }
                    if (number1.isEmpty()) {
                        display.setText("Error");
                        return;
                    }

                    double value1 = Double.parseDouble(number1);
                    double cube = value1 * value1 * value1 ;

                    String k;
                    if (cube == (int) cube) {
                        k = String.valueOf((int) cube);
                    } else {
                        k = String.valueOf(cube);
                    }

                    expression = expression.substring(0, i + 1)+ k+ expression.substring(index1 + 1);           
                }

                while (expression.contains("\u207B\u00B9")) {
                    int index1 = expression.indexOf("\u207B\u00B9");
                    int i = index1 - 1;
                    String number1 = "";

                    while (i >= 0 &&
                        (Character.isDigit(expression.charAt(i)) || expression.charAt(i)=='.')) {
                        number1 = expression.charAt(i) + number1;
                        i--;
                    }
                    
                     if (number1.isEmpty()) {
                        display.setText("Error");
                        return;
                    }

                    double val = Double.parseDouble(number1);
                    if (val == 0) {
                        display.setText("Error");
                        return;
                    }
                    double inverse = 1.0/val;
                    expression = expression.substring(0, i + 1)+ inverse +  expression.substring(index1 + 2);           
                }

                result = evaluateExpression(expression);

                if (result == (int) result) {
                    display.setText(String.valueOf((int) result));
                } else {
                    display.setText(String.valueOf(result));
                }

            } catch (Exception ex) {
                display.setText("Error");
            }
});

        Scene scene = new Scene(stack, 390, 480);
        stage.setTitle("Calculator");
        stage.setScene(scene);
        stage.show();
    }

    void applyHoverEffect(Button btn, String normal, String hover) {
            btn.setStyle(normal);
            btn.setOnMouseEntered(e -> btn.setStyle(hover));
            btn.setOnMouseExited(e -> btn.setStyle(normal));
        }

    private boolean lastNumberHasDot(String text) {
        int i = text.length() - 1;
        while (i >= 0 && (Character.isDigit(text.charAt(i)) || text.charAt(i) == '.')) {
            if (text.charAt(i) == '.') return true;
                i--;
        }
        return false;
    }

    private double evaluateExpression(String exp) {
    java.util.Stack<Double> numbers = new java.util.Stack<>();
    java.util.Stack<Character> operators = new java.util.Stack<>();

    int i = 0;
    while (i < exp.length()) {
        char ch = exp.charAt(i);
        if (Character.isDigit(ch) || ch == '.') {
            StringBuilder sb = new StringBuilder();

            while (i < exp.length() &&
                  (Character.isDigit(exp.charAt(i)) || exp.charAt(i) == '.')) {
                sb.append(exp.charAt(i));
                i++;
            }

            numbers.push(Double.parseDouble(sb.toString()));
            continue;
        }
        else if (ch == '(') {
            operators.push(ch);
        }
        else if (ch == ')') {

            while (!operators.isEmpty() && operators.peek() != '(') {
                double b = numbers.pop();
                double a = numbers.pop();
                char op = operators.pop();

                numbers.push(applyOperation(a, b, op));
            }
            operators.pop(); 
        }
        else {
            while (!operators.isEmpty() &&
                   precedence(operators.peek()) >= precedence(ch)) {
                    double b = numbers.pop();
                    double a = numbers.pop();
                    char op = operators.pop();
                    numbers.push(applyOperation(a, b, op));
            }
            operators.push(ch);
        }
        i++;
    }
    while (!operators.isEmpty()) {
        double b = numbers.pop();
        double a = numbers.pop();
        char op = operators.pop();
        numbers.push(applyOperation(a, b, op));
    }
    return numbers.pop();
}

    private int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == 'x' || op == '/') return 2;
        return 0;
    }

    private double applyOperation(double a, double b, char op) {
        switch(op) {
            case '+': return a + b;
            case '-': return a - b;
            case 'x': return a * b;
            case '/': return a / b;
        }
        return 0;
    }

    public static void main(String[] args) {
        launch();
    }
}