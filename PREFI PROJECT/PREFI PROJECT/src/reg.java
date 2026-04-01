import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class reg extends JFrame{
    private JPanel main;
    private JRadioButton rbVios;
    private JButton proceedButton;
    private JRadioButton rbFortuner;
    private JRadioButton rbNissan;
    private JRadioButton rbFord;
    private JRadioButton rbErtiga;
    private JRadioButton rbCity;
    private JRadioButton rbAccent;
    private JRadioButton rbPicanto;
    private JList list1;
    private JButton btn_pro;

    public reg(){

        setTitle("Register Form");
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(main);
        setVisible(true);
        setLocationRelativeTo(null);

        proceedButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if(rbVios.isSelected()){
                    String car1 = rbVios.getText();
                    String msg1 = "You Selected " + car1  + "\n"
                            + "Do You Want to Proceed for Form?";

                    int confirm = JOptionPane.showConfirmDialog(null,msg1,"Confirm",
                            JOptionPane.YES_NO_OPTION);
                    if(confirm==JOptionPane.YES_OPTION){

                        new form().setVisible(true);
                        dispose();

                    }

                }else if(rbFortuner.isSelected()){
                    String car1 = rbFortuner.getText();
                    String msg1 = "You Selected " + car1  + "\n"
                            + "Do You Want to Proceed for Form?";

                    int confirm = JOptionPane.showConfirmDialog(null,msg1,"Confirm",
                            JOptionPane.YES_NO_OPTION);
                    if(confirm==JOptionPane.YES_OPTION){

                        new form().setVisible(true);
                        dispose();

                    }

                }else if(rbNissan.isSelected()){
                    String car1 = rbNissan.getText();
                    String msg1 = "You Selected " + car1  + "\n"
                            + "Do You Want to Proceed for Form?";

                    int confirm = JOptionPane.showConfirmDialog(null,msg1,"Confirm",
                            JOptionPane.YES_NO_OPTION);
                    if(confirm==JOptionPane.YES_OPTION){

                        new form().setVisible(true);
                        dispose();

                    }

                }else if(rbFord.isSelected()){
                    String car1 = rbFord.getText();
                    String msg1 = "You Selected " + car1  + "\n"
                            + "Do You Want to Proceed for Form?";

                    int confirm = JOptionPane.showConfirmDialog(null,msg1,"Confirm",
                            JOptionPane.YES_NO_OPTION);
                    if(confirm==JOptionPane.YES_OPTION){

                        new form().setVisible(true);
                        dispose();

                    }

                }else if(rbAccent.isSelected()){
                    String car1 = rbAccent.getText();
                    String msg1 = "You Selected " + car1  + "\n"
                            + "Do You Want to Proceed for Form?";

                    int confirm = JOptionPane.showConfirmDialog(null,msg1,"Confirm",
                            JOptionPane.YES_NO_OPTION);
                    if(confirm==JOptionPane.YES_OPTION){

                        new form().setVisible(true);
                        dispose();

                    }

                }else if(rbCity.isSelected()){
                    String car1 = rbCity.getText();
                    String msg1 = "You Selected " + car1  + "\n"
                            + "Do You Want to Proceed for Form?";

                    int confirm = JOptionPane.showConfirmDialog(null,msg1,"Confirm",
                            JOptionPane.YES_NO_OPTION);
                    if(confirm==JOptionPane.YES_OPTION){

                        new form().setVisible(true);
                        dispose();

                    }

                }else if(rbPicanto.isSelected()){
                    String car1 = rbPicanto.getText();
                    String msg1 = "You Selected " + car1  + "\n"
                            + "Do You Want to Proceed for Form?";

                    int confirm = JOptionPane.showConfirmDialog(null,msg1,"Confirm",
                            JOptionPane.YES_NO_OPTION);
                    if(confirm==JOptionPane.YES_OPTION){

                        new form().setVisible(true);
                        dispose();

                    }

                }else if(rbErtiga.isSelected()){
                    String car1 = rbVios.getText();
                    String msg1 = "You Selected " + car1  + "\n"
                            + "Do You Want to Proceed for Form?";

                    int confirm = JOptionPane.showConfirmDialog(null,msg1,"Confirm",
                            JOptionPane.YES_NO_OPTION);
                    if(confirm==JOptionPane.YES_OPTION){

                        new form().setVisible(true);
                        dispose();

                    }

                }else{

                    JOptionPane.showMessageDialog(null,"Please Select Your Option");

                }

            }
        });
    }
    public static void main(String[] args) {

        new reg().setVisible(true);

    }

}
