import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class maintain extends JFrame {

    private JTextField txt_carname;
    private JTextField txt_main;
    private JPanel main3;
    private JButton submitButton;

    public maintain() {
        setTitle("Rental Form");
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(main3);
        setVisible(true);
        setLocationRelativeTo(null);


        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = txt_carname.getText();
                String main = txt_main.getText();

                String msg = "Confirmation" + "\n"
                        + "Car Name: " + name + "\n"
                        + "Maintenance: " + main + "\n";

                int confirm = JOptionPane.showConfirmDialog(null,msg,"Confirmation",
                        JOptionPane.YES_NO_OPTION);

                if(confirm==JOptionPane.YES_OPTION){

                    JOptionPane.showMessageDialog(null,"Maintenance Has Been Saved!");

                }
            }
        });
    }
    public static void main(String[] args) {

        new maintain().setVisible(true);

    }
}
