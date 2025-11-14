package FoodOrderingSystem;

import javax.swing.*;

public class FoodOrderingSystem {



    private JCheckBox cPizza;
    private JCheckBox cBurger;
    private JCheckBox cFries;
    private JCheckBox cSoftDrinks;
    private JCheckBox cTea;
    private JCheckBox cSundae;
    private JButton btnOrder;
    private JRadioButton rbNone;
    private JRadioButton rb5;
    private JRadioButton rb10;
    private JRadioButton rb15;
    private JLabel priceLabel;
    private JLabel priceLabel2;
    private JLabel priceLabel3;
    private JLabel priceLabel4;
    private JLabel priceLabel5;
    private JLabel priceLabel6;
    private JPanel FoodOrderingSystem;







    public static void main(String[] args) {
        JFrame frame = new JFrame("Food Ordering System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        FoodOrderingSystem foodOrderingSystem = new FoodOrderingSystem();
        frame.setContentPane(foodOrderingSystem.FoodOrderingSystem);
        frame.pack();
        frame.setVisible(true);



        foodOrderingSystem.btnOrder.addActionListener(e -> {
            double price = 0;

            if(foodOrderingSystem.cPizza.isSelected()) {
                price += 100;
            }
            if (foodOrderingSystem.cBurger.isSelected()) {
                price += 80;
            }
            if (foodOrderingSystem.cSundae.isSelected()) {
                price += 40;
            }
            if (foodOrderingSystem.cFries.isSelected()) {
                price += 65;
            }
            if (foodOrderingSystem.cSoftDrinks.isSelected()) {
                price += 55;
            }
            if (foodOrderingSystem.cTea.isSelected()) {
                price += 50;
            }

            if(foodOrderingSystem.rb5.isSelected()) {
                price = price - (price * 0.5);
            }else if(foodOrderingSystem.rb10.isSelected()) {
                price = price - (price * 0.1);
            } else if (foodOrderingSystem.rb15.isSelected()) {
                price = price - (price * 0.15);
            }


            String a = String.format("Total Price: %.2f", price);

            JOptionPane.showMessageDialog(
                    null,
                    a
            );



        });


    }
}
