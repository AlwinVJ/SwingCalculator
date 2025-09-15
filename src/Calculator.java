import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class Calculator implements ActionListener {
    JFrame jf;
    JLabel displayNumOps;
    JButton sevenButton, eightButton, nineButton, sixButton, fourButton, fiveButton, threeButton,
            twoButton, oneButton, zeroButton, dotButton, equaltoButton, plusButton, minusButton, multiplyButton,
            divideButton, clearButton, percentButton, sqrtButton, postnegtButton;
    boolean isOperatorClicked = false;
    boolean dotButtonClicked = false;
    boolean equaltoPressed = false, anotherOperatorClicked = false;
    double result, firstValue, secondValue;
    String firstEnteredValue, secondEnteredValue, operator = "";

    public Calculator() {
        jf = new JFrame("Calculator");
        displayNumOps = new JLabel("");

        jf.setLayout(null);
        jf.setSize(600, 600);
        jf.setLocation(300, 150);
        jf.setVisible(true);
        jf.setResizable(false);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        displayNumOps.setBounds(30, 50, 540, 40);
        jf.add(displayNumOps);
        displayNumOps.setBackground(Color.gray);
        displayNumOps.setOpaque(true);
        displayNumOps.setHorizontalAlignment(SwingConstants.RIGHT);
        displayNumOps.setBorder(new EmptyBorder(0, 0, 0, 15));
        displayNumOps.setFont(new Font("Arial", Font.BOLD, 24));
        displayNumOps.setForeground(Color.white);
        // displayNumOps.setVisible(true);

        sevenButton = new JButton("7");
        sevenButton.setBounds(30, 130, 80, 80);
        sevenButton.setFont(new Font("Arial", Font.PLAIN, 40));
        sevenButton.addActionListener(this);
        sevenButton.setFocusable(false);
        jf.add(sevenButton);

        eightButton = new JButton("8");
        eightButton.setBounds(130, 130, 80, 80);
        eightButton.setFont(new Font("Arial", Font.PLAIN, 40));
        eightButton.addActionListener(this);
        eightButton.setFocusable(false);
        jf.add(eightButton);

        nineButton = new JButton("9");
        nineButton.setBounds(230, 130, 80, 80);
        nineButton.setFont(new Font("Arial", Font.PLAIN, 40));
        nineButton.setFocusable(false);
        nineButton.addActionListener(this);
        jf.add(nineButton);

        fourButton = new JButton("4");
        fourButton.setBounds(30, 230, 80, 80);
        fourButton.setFont(new Font("Arial", Font.PLAIN, 40));
        fourButton.setFocusable(false);
        fourButton.addActionListener(this);
        jf.add(fourButton);

        fiveButton = new JButton("5");
        fiveButton.setBounds(130, 230, 80, 80);
        fiveButton.setFont(new Font("Arial", Font.PLAIN, 40));
        fiveButton.setFocusable(false);
        fiveButton.addActionListener(this);
        jf.add(fiveButton);

        sixButton = new JButton("6");
        sixButton.setBounds(230, 230, 80, 80);
        sixButton.setFont(new Font("Arial", Font.PLAIN, 40));
        sixButton.setFocusable(false);
        sixButton.addActionListener(this);
        jf.add(sixButton);

        oneButton = new JButton("1");
        oneButton.setBounds(30, 330, 80, 80);
        oneButton.setFont(new Font("Arial", Font.PLAIN, 40));
        oneButton.setFocusable(false);
        oneButton.addActionListener(this);
        jf.add(oneButton);

        twoButton = new JButton("2");
        twoButton.setBounds(130, 330, 80, 80);
        twoButton.setFont(new Font("Arial", Font.PLAIN, 40));
        twoButton.setFocusable(false);
        twoButton.addActionListener(this);
        jf.add(twoButton);

        threeButton = new JButton("3");
        threeButton.setBounds(230, 330, 80, 80);
        threeButton.setFont(new Font("Arial", Font.PLAIN, 40));
        threeButton.setFocusable(false);
        threeButton.addActionListener(this);
        jf.add(threeButton);

        zeroButton = new JButton("0");
        zeroButton.setBounds(30, 430, 80, 80);
        zeroButton.setFont(new Font("Arial", Font.PLAIN, 40));
        zeroButton.setFocusable(false);
        zeroButton.addActionListener(this);
        jf.add(zeroButton);

        dotButton = new JButton(".");
        dotButton.setBounds(130, 430, 80, 80);
        dotButton.setFont(new Font("Arial", Font.PLAIN, 40));
        dotButton.setFocusable(false);
        dotButton.addActionListener(this);
        jf.add(dotButton);

        equaltoButton = new JButton("=");
        equaltoButton.setBounds(230, 430, 80, 80);
        equaltoButton.setFont(new Font("Arial", Font.PLAIN, 40));
        equaltoButton.setFocusable(false);
        equaltoButton.addActionListener(this);
        jf.add(equaltoButton);

        divideButton = new JButton("/");
        divideButton.setBounds(330, 130, 80, 80);
        divideButton.setFont(new Font("Arial", Font.PLAIN, 40));
        divideButton.setFocusable(false);
        divideButton.addActionListener(this);
        jf.add(divideButton);

        multiplyButton = new JButton("x");
        multiplyButton.setBounds(330, 230, 80, 80);
        multiplyButton.setFont(new Font("Arial", Font.PLAIN, 40));
        multiplyButton.setFocusable(false);
        multiplyButton.addActionListener(this);
        jf.add(multiplyButton);

        minusButton = new JButton("-");
        minusButton.setBounds(330, 330, 80, 80);
        minusButton.setFont(new Font("Arial", Font.PLAIN, 40));
        minusButton.setFocusable(false);
        minusButton.addActionListener(this);
        jf.add(minusButton);

        plusButton = new JButton("+");
        plusButton.setBounds(330, 430, 80, 80);
        plusButton.setFont(new Font("Arial", Font.PLAIN, 40));
        plusButton.setFocusable(false);
        plusButton.addActionListener(this);
        jf.add(plusButton);

        sqrtButton = new JButton("\u221A");
        sqrtButton.setBounds(430, 130, 80, 80);
        sqrtButton.setFont(new Font("Arial", Font.PLAIN, 18));
        sqrtButton.setFocusable(false);
        sqrtButton.addActionListener(this);
        jf.add(sqrtButton);

        percentButton = new JButton("%");
        percentButton.setBounds(430, 230, 80, 80);
        percentButton.setFont(new Font("Arial", Font.PLAIN, 18));
        percentButton.setFocusable(false);
        percentButton.addActionListener(this);
        jf.add(percentButton);

        postnegtButton = new JButton("+/-");
        postnegtButton.setBounds(430, 330, 80, 80);
        postnegtButton.setFont(new Font("Arial", Font.PLAIN, 18));
        postnegtButton.setFocusable(false);
        postnegtButton.addActionListener(this);
        jf.add(postnegtButton);

        clearButton = new JButton("Clear");
        clearButton.setBounds(430, 430, 80, 80);
        clearButton.setFont(new Font("Arial", Font.PLAIN, 18));
        clearButton.setFocusable(false);
        clearButton.addActionListener(this);
        jf.add(clearButton);
    }

    public static void main(String[] args) {
        new Calculator();
    }

    public double addition() {
        firstEnteredValue = displayNumOps.getText();
        firstValue = Double.parseDouble(firstEnteredValue);
        secondEnteredValue = displayNumOps.getText();
        secondValue = Double.parseDouble(secondEnteredValue);
        double addResult = firstValue + secondValue;
        return addResult;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String numberInput = displayNumOps.getText();
        if (e.getSource() == sevenButton) {
            if (isOperatorClicked) {
                displayNumOps.setText("7");
                isOperatorClicked = false;
            } else {
                displayNumOps.setText(numberInput + "7");
            }

        } else if (e.getSource() == eightButton) {
            if (isOperatorClicked) {
                displayNumOps.setText("8");
                isOperatorClicked = false;
            } else {
                displayNumOps.setText(numberInput + "8");
            }
        } else if (e.getSource() == nineButton) {
            if (isOperatorClicked) {
                displayNumOps.setText("9");
                isOperatorClicked = false;
            } else {
                displayNumOps.setText(numberInput + "9");
            }
        } else if (e.getSource() == fourButton) {
            if (isOperatorClicked) {
                displayNumOps.setText("4");
                isOperatorClicked = false;
            } else {
                displayNumOps.setText(numberInput + "4");
            }
        } else if (e.getSource() == fiveButton) {
            if (isOperatorClicked) {
                displayNumOps.setText("5");
                isOperatorClicked = false;
            } else {
                displayNumOps.setText(numberInput + "5");
            }
        } else if (e.getSource() == sixButton) {
            if (isOperatorClicked) {
                displayNumOps.setText("6");
                isOperatorClicked = false;
            } else {
                displayNumOps.setText(numberInput + "6");
            }
        } else if (e.getSource() == oneButton) {
            if (isOperatorClicked) {
                displayNumOps.setText("1");
                isOperatorClicked = false;
            } else {
                displayNumOps.setText(numberInput + "1");
            }
        } else if (e.getSource() == twoButton) {
            if (isOperatorClicked) {
                displayNumOps.setText("2");
                isOperatorClicked = false;
            } else {
                displayNumOps.setText(numberInput + "2");
            }
        } else if (e.getSource() == threeButton) {
            if (isOperatorClicked) {
                displayNumOps.setText("3");
                isOperatorClicked = false;
            } else {
                displayNumOps.setText(numberInput + "3");
            }
        } else if (e.getSource() == zeroButton) {
            if (isOperatorClicked) {
                displayNumOps.setText("0");
                isOperatorClicked = false;
            } else {
                displayNumOps.setText(numberInput + "0");
            }
        } else if ((e.getSource() == dotButton) && (dotButtonClicked == false)) {
            if (isOperatorClicked) {
                displayNumOps.setText(".");
                isOperatorClicked = false;
            } else {
                displayNumOps.setText(numberInput + ".");
            }
            dotButtonClicked = true;
        } else if (e.getSource() == plusButton) {
            if (displayNumOps.getText() == "") {
                displayNumOps.setText("Error!!");
                operator = "";
            } else {
                dotButtonClicked = false;
                firstEnteredValue = displayNumOps.getText();
                firstValue = Double.parseDouble(firstEnteredValue);
                operator = "+";
                displayNumOps.setText("");
            }
        } else if (e.getSource() == minusButton) {
            if (displayNumOps.getText() == "") {
                displayNumOps.setText("Error!!");
                operator = "";
            } else {
                dotButtonClicked = false;
                firstEnteredValue = displayNumOps.getText();
                firstValue = Double.parseDouble(firstEnteredValue);
                operator = "-";
                displayNumOps.setText("");
            }
        } else if (e.getSource() == multiplyButton) {
            if (displayNumOps.getText() == "") {
                displayNumOps.setText("Error!!");
                operator = "";
            } else {
                dotButtonClicked = false;
                firstEnteredValue = displayNumOps.getText();
                firstValue = Double.parseDouble(firstEnteredValue);
                operator = "*";
                displayNumOps.setText("");
            }
        } else if (e.getSource() == divideButton) {
            if (displayNumOps.getText() == "") {
                displayNumOps.setText("Error!!");
                operator = "";
            } else {
                dotButtonClicked = false;
                firstEnteredValue = displayNumOps.getText();
                firstValue = Double.parseDouble(firstEnteredValue);
                operator = "/";
                displayNumOps.setText("");
            }
        } else if (e.getSource() == equaltoButton) {
            secondValue = Double.parseDouble(displayNumOps.getText());
            switch (operator) {
                case "+":
                    result = firstValue + secondValue;
                    break;
                case "-":
                    result = firstValue - secondValue;
                    break;
                case "*":
                    result = firstValue * secondValue;
                    break;
                case "/":
                    if (secondValue == 0) {
                        displayNumOps.setText("Error!!");
                        return;
                    } else {
                        result = firstValue / secondValue;
                    }
                    break;
            }
            displayNumOps.setText(Double.toString(result));
            dotButtonClicked = true;
        } else if (e.getSource() == clearButton) {
            displayNumOps.setText("");
            firstValue = secondValue = result = 0;
            operator = "";
            dotButtonClicked = false;

        } else if (e.getSource() == sqrtButton) {
            firstEnteredValue = displayNumOps.getText();
            if (firstEnteredValue == "") {
                displayNumOps.setText("Error!!");
            } else {
                firstValue = Double.parseDouble(firstEnteredValue);
                if (firstValue < 0) {
                    displayNumOps.setText("Error!!");
                } else {
                    result = Math.sqrt(firstValue);
                    displayNumOps.setText(Double.toString(result));
                }
            }
            dotButtonClicked = false;
        } else if (e.getSource() == percentButton) {
            firstEnteredValue = displayNumOps.getText();
            if (firstEnteredValue == "") {
                displayNumOps.setText("Error!!");
            } else {
                firstValue = Double.parseDouble(firstEnteredValue);
                result = firstValue / 100;
                displayNumOps.setText(Double.toString(result));
            }
            dotButtonClicked = false;
        } else if (e.getSource() == postnegtButton) {
            firstEnteredValue = displayNumOps.getText();
            if (firstEnteredValue == "") {
                displayNumOps.setText("Error!!");
            } else {
                firstValue = Double.parseDouble(firstEnteredValue);
                result = -firstValue;
                displayNumOps.setText(Double.toString(result));
            }
        }
    }
}