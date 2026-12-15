import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class tutorial8_3 extends JFrame {
    JTextField name;
    JTextField regno;
    JRadioButton male;
    JRadioButton female;
    JComboBox<String> department;
    JButton submit;
    public tutorial8_3() {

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

        String departments[] = {
            "CSE",
            "ECE",
            "EEE",
            "Mechanical",
            "Civil"
        };

        department = new JComboBox<>(departments);

        add(department);

        submit = new JButton("Submit");
        add(submit);

        submit.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                String genderValue;

                if (male.isSelected())
                    genderValue = "Male";
                else
                    genderValue = "Female";

                JOptionPane.showMessageDialog(
                    null,
                    "NAME: " + name.getText()
                    + "\nREGISTER NUMBER: " + regno.getText()
                    + "\nGENDER: " + genderValue
                    + "\nDEPARTMENT: " + department.getSelectedItem()
                );
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {

        new tutorial8_3();
    }
}