package PasswordValidator;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.Color;

public class PasswordValidator {
    private JPanel panel1;
    private JLabel statusLabel;
    private JPasswordField passwordTextField;


    public static void main(String[] args) {
        JFrame frame = new JFrame("Password Validator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        PasswordValidator passwordValidator = new PasswordValidator();
        frame.setContentPane(passwordValidator.panel1 );
        frame.pack();
        frame.setVisible(true);


        passwordValidator.passwordTextField.getDocument().addDocumentListener(new DocumentListener() {

            private void validate() {
                String password = new String(passwordValidator.passwordTextField.getPassword());

                boolean hasDigit = false;
                boolean hasSpecial = false;
                int letterCount = 0;

                for (char c : password.toCharArray()) {
                    if (Character.isLetter(c)) letterCount++;
                    if (Character.isDigit(c)) {hasDigit = true; letterCount++;}
                    if (!Character.isLetterOrDigit(c)) hasSpecial = true;
                }

                if (letterCount < 8) {
                    passwordValidator.statusLabel.setText("Password must be 8 characters long");
                    passwordValidator.statusLabel.setForeground(new Color(229,0,48));
                } else if (!hasDigit) {
                    passwordValidator.statusLabel.setText("Password must contain at least one digit");
                    passwordValidator.statusLabel.setForeground(new Color(229,0,48));
                } else if (!hasSpecial) {
                    passwordValidator.statusLabel.setText("Password must contain at least one special character");
                    passwordValidator.statusLabel.setForeground(new Color(229,0,48));
                } else {
                    passwordValidator.statusLabel.setText("Password is valid");
                    passwordValidator.statusLabel.setForeground(new Color(0, 180, 0));

                }
            }

            @Override
            public void insertUpdate(DocumentEvent e) { validate(); }

            @Override
            public void removeUpdate(DocumentEvent e) { validate(); }

            @Override
            public void changedUpdate(DocumentEvent e) { }
        });







    }


}
