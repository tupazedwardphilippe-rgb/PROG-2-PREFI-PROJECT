import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class form  extends JFrame {
    private JPanel main2;
    private JTextField txt_name;
    private JTextField txt_add;
    private JTextField txt_dateB;
    private JTextField txt_return;
    private JTextField txt_contact;
    private JTextField txt_car;
    private JButton submitButton;


    public form() {

        setTitle("Rental Form");
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(main2);
        setVisible(true);
        setLocationRelativeTo(null);

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String name = txt_name.getText();
                String add = txt_add.getText();
                String dateB = txt_dateB.getText();
                String contact = txt_contact.getText();
                String returnDate = txt_return.getText();
                String car = txt_car.getText();

                String msg = "Confirm Your Details " + "\n"
                        + "Name: " + name + "\n"
                        + "Address: " + add + "\n"
                        + "Date: " + dateB + "\n"
                        + "Contact: " + contact + "\n"
                        + "Return Date: " + returnDate + "\n"
                        + "Car: " + car;

                int confirm = JOptionPane.showConfirmDialog(null,msg,"Confirm Your Details ",
                        JOptionPane.YES_NO_OPTION);

                if(confirm==JOptionPane.YES_OPTION){

                    JOptionPane.showMessageDialog(null,"Your Details are succesfully added");
                    new maintain().setVisible(true);
                    dispose();

                }

            }
        });
    }

    public static void main(String[] args) {

        new form().setVisible(true);

    }
}
