package com.calculator;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.BorderFactory;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionListener;

public class CalculatorGui extends JFrame{

    public CalculatorGui(){
        //the dispaly box
        setTitle("Java Calculator");
        setSize(400,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);
        

    //set layout
    setLayout(new BorderLayout());

    JTextField display = new JTextField("0");

    display.setEditable(false);
    
    display.setHorizontalAlignment(SwingConstants.RIGHT);

    display.setFont(new Font("Arail", Font.BOLD, 35));

    display.setPreferredSize(new Dimension(400, 80));

    JPanel displayPanel = new JPanel(new BorderLayout());

    displayPanel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

    displayPanel.add(display, BorderLayout.CENTER);

    add(displayPanel, BorderLayout.NORTH);

    //button panel

    JPanel buttonPanel = new JPanel();

    buttonPanel.setLayout(new GridLayout(5,4,8,8));

    buttonPanel.setBorder(BorderFactory.createEmptyBorder(10,15,15,15));

    //buttons labels
    String [] buttonsLables = {
            "C", "DEL", "/", "*",
            "7", "8", "9", "-",
            "4", "5", "6", "+",
            "1", "2", "3", "+/_",
            "0", ".", "="
    };

    //create buttons

    for (String label : buttonsLables){
        JButton button = new JButton(label);

        button.setFont(new Font("Arial", Font.BOLD, 20));

        button.setFocusPainted(false);

        button.addActionListener(e -> {

            String currentText = display.getText();

            if (label.equals("C")){
                display.setText("0");
            }
            else if (label.matches("[0-9]")){
                
                if(currentText.equals("0")){
                    display.setText(label);
                    
                }else{
                    display.setText(currentText+label);
                }
            }
            //handle decimal points
            else if(label.matches(".")){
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
        });

        buttonPanel.add(button);
    }

    add(buttonPanel, BorderLayout.CENTER);
    setVisible(true);
    }
    
}
