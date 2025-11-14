package CharacterRemover;

import com.sun.jdi.CharType;

import javax.swing.*;

public class CharacterRemover {
    private JCheckBox vowelsCheckBox;
    private JCheckBox consonantsCheckBox;
    private JCheckBox numbersCheckBox;
    private JButton removeButton;
    private JButton restoreButton;
    private JLabel textLabel;
    private JPanel abc;



    public static void main(String[] args) {
        JFrame frame = new JFrame("Character Remover");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        CharacterRemover characterRemover = new CharacterRemover();
        frame.setContentPane(characterRemover.abc);
        frame.pack();
        frame.setVisible(true);
        String originalText = characterRemover.textLabel.getText();

        characterRemover.removeButton.addActionListener(e -> {
           String temp = characterRemover.textLabel.getText();
           StringBuilder sb = new StringBuilder(temp);

           if(characterRemover.vowelsCheckBox.isSelected()){
               for(int i = 0; i < sb.length(); i++){
                   if ("AEIOUaeiou".indexOf(sb.charAt(i)) != -1) {
                       sb.deleteCharAt(i);
                       i--;
                       // important: shift index back after deletion
                   }
               }


           }

            if(characterRemover.consonantsCheckBox.isSelected()){
                for(int i = 0; i < sb.length(); i++){
                    if ("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".indexOf(sb.charAt(i)) != -1) {
                        sb.deleteCharAt(i);
                        i--;
                        // important: shift index back after deletion
                    }
                }


            }
            if(characterRemover.numbersCheckBox.isSelected()){
                for(int i = 0; i < sb.length(); i++){
                    if ("[012345676789".indexOf(sb.charAt(i)) != -1) {
                        sb.deleteCharAt(i);
                        i--;
                        // important: shift index back after deletion
                    }
                }


            }

            temp = sb.toString();


           characterRemover.textLabel.setText(temp);



        });

        characterRemover.restoreButton.addActionListener(e -> {
            characterRemover.textLabel.setText(originalText);
        });




    }



}


