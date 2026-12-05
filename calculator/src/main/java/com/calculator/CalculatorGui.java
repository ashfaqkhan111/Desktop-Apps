package com.calculator;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.BorderFactory;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionListener;

public class CalculatorGui extends JFrame{

    CalculatorLogic calculatorLogic = new CalculatorLogic();

    private double firstNumber;

    private String operator;

    private boolean startNewNumber = true;

    public CalculatorGui(){
        //the dispaly box
        setTitle("Java Calculator");
        setSize(400,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);
        

    //set layout
    setLayout(new BorderLayout());

    //background color
    getContentPane().setBackground(CalculatorStyle.BACKGROUND);

    JTextField display = new JTextField("0");

    //style display
    display.setBackground(CalculatorStyle.DISPLAY);
    display.setForeground(CalculatorStyle.TEXT);
    display.setCaretColor(CalculatorStyle.TEXT);
    display.setFont(CalculatorStyle.DISPLAY_FONT);
    display.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

    display.setEditable(false);
    
    display.setHorizontalAlignment(SwingConstants.RIGHT);

    display.setPreferredSize(new Dimension(400, 80));

    JPanel displayPanel = new JPanel(new BorderLayout());

    displayPanel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

    displayPanel.add(display, BorderLayout.CENTER);

    add(displayPanel, BorderLayout.NORTH);

    //button panel

    JPanel buttonPanel = new JPanel();
    buttonPanel.setBackground(CalculatorStyle.BACKGROUND);

    buttonPanel.setLayout(new GridLayout(5,4,8,8));

    buttonPanel.setBorder(BorderFactory.createEmptyBorder(10,15,15,15));

    //buttons labels
    String [] buttonsLables = {
            "C", "DEL", "/", "*",
            "7", "8", "9", "-",
            "4", "5", "6", "+",
            "1", "2", "3", "+/-",
            "0", ".", "="
    };

    //create buttons

    for (String label : buttonsLables){
        JButton button = new JButton(label);

        button.setFont(CalculatorStyle.BUTTON_FONT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setBackground(CalculatorStyle.NUMBER_BUTTON);
        button.setBackground(CalculatorStyle.TEXT);

        button.addActionListener(e -> {

            String currentText = display.getText();

            if (label.equals("C")){
                display.setText("0");
            }
            else if (label.matches("[0-9]")){
                
                if(startNewNumber || currentText.equals("0")){
                    display.setText(label);
                    startNewNumber = false;
                    
                }else{
                    display.setText(currentText+label);
                }
            }
            //handle decimal points
            else if(label.equals(".")){
                if (!currentText.contains(".")){
                    display.setText(currentText+".");
                }
            }
            //delete last number
            else if(label.matches("DEL")){
                if (currentText.length() > 1){
                    String newText = currentText.substring(0, currentText.length()-1);

                    if(newText.equals("-")){
                        display.setText("0");
                    }else {
                        display.setText(newText);
                    }
                }else{
                    display.setText("0");
                }
            }
            //change positive numbers to negitive 
            else if(label.equals("+/-")){
                if(!currentText.equals("0")){
                    if(currentText.startsWith("-")){
                        display.setText(currentText.substring(1));
                    }else{
                        display.setText("-"+currentText);
                    }
                }
            }
            //handle arithmetic oprators
            else if(label.equals("+") || label.equals("-") ||
                    label.equals("*") || label.equals("/")){

                        button.setBackground(CalculatorStyle.OPERATOR_BUTTON);
                        
                        firstNumber = Double.parseDouble(currentText);

                        operator = label;

                        startNewNumber = true;
                    }
                    //handle equals
                    else if (label.equals("=")){
                        if(operator != null){

                            button.setBackground(CalculatorStyle.EQUAL_BUTTON);
                            double secondNumber = Double.parseDouble(currentText);
                            double result = 0;

                            try{
                                switch(operator){
                                    case "+":
                                    result = calculatorLogic.add(firstNumber, secondNumber);
                                    break;

                                    case "-": 
                                    result = calculatorLogic.subtract(firstNumber, secondNumber);
                                    break;

                                    case "*": 
                                    result = calculatorLogic.multiply(firstNumber, secondNumber);
                                    break;

                                    case "/":
                                        result = calculatorLogic.divide(firstNumber, secondNumber);
                                        break;
                                }

                                display.setText((String.valueOf(result)));

                                firstNumber = result;
                                operator = null;
                                startNewNumber = true;
                            }catch (ArithmeticException ex){
                                display.setText("Error");

                                firstNumber = 0;
                                operator = null;
                                startNewNumber = true;
                            }
                        }
                    }

        });

        buttonPanel.add(button);
    }

    add(buttonPanel, BorderLayout.CENTER);
    setVisible(true);
    }
    
}
