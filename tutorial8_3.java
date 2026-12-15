import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class gui extends JFrame {
    JTextField name;
    JTextField regno;
    JRadioButton male;
    JRadioButton female;
    JComboBox<String> department;
    JButton submit;

    public gui(){
        setTitle("Student Registration");
        setSize(400, 400);
        setLayout(new FlowLayout());
        add(new JLabel("Student Name:"));
        name = new JTextField(20);
        add(name);

        add(new JLabel("Register Number:"));
        regno = new JTextField(20);
        add(regno);

        add(new JLabel("Gender:"));
        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        ButtonGroup gender = new ButtonGroup();
        gender.add(male);
        gender.add(female);
        add(male);
        add(female);

        add(new JLabel("Department:"));
        String departments[] = {"CSE","ECE","EEE","Mechanical","Civil"};
        department = new JComboBox<>(departments);
        add(department);
        submit = new JButton("Submit");
        add(submit);
        submit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String sex;
                if (male.isSelected())
                    sex = "Male";
                else if( female.isSelected()){
                    sex = "Female";
                }
                else{
                    sex= "non-binary";
                }
                JOptionPane.showMessageDialog(
                    null,
                    "NAME: " + name.getText()
                    + "\nREGISTER NUMBER: " + regno.getText()
                    + "\nGENDER: " + sex
                    + "\nDEPARTMENT: " + department.getSelectedItem()
                );
            }
        });
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}

public class tutorial8_3{
    public static void main() {
        gui g = new gui();
    }
}