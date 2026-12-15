
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Student {
    String name;
    int m1, m2, m3;
    int total;
    double avg;
    String grade;

    void calculate(String n, int a, int b, int c) {
        name = n;
        m1 = a;
        m2 = b;
        m3 = c;

        total = m1 + m2 + m3;
        avg = total / 3.0;

        if (avg >= 90)
            grade = "A";
        else if (avg >= 75)
            grade = "B";
        else if (avg >= 60)
            grade = "C";
        else if (avg >= 50)
            grade = "D";
        else
            grade = "F";
    }
}

class StudentView extends JFrame {
    JTextField name, m1, m2, m3;
    JButton calculate;
    JLabel result;

    StudentView() {
        setTitle("Student Grade Calculator");
        setSize(350, 350);
        setLayout(new FlowLayout());

        add(new JLabel("Student Name"));
        name = new JTextField(15);
        add(name);

        add(new JLabel("Subject 1"));
        m1 = new JTextField(10);
        add(m1);

        add(new JLabel("Subject 2"));
        m2 = new JTextField(10);
        add(m2);

        add(new JLabel("Subject 3"));
        m3 = new JTextField(10);
        add(m3);

        calculate = new JButton("Calculate Result");
        add(calculate);

        result = new JLabel("Result will appear here");
        add(result);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}

class StudentController {
    Student model;
    StudentView view;

    StudentController(Student m, StudentView v) {
        model = m;
        view = v;

        view.calculate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int a = Integer.parseInt(view.m1.getText());
                    int b = Integer.parseInt(view.m2.getText());
                    int c = Integer.parseInt(view.m3.getText());

                    if (a < 0 || a > 100 || b < 0 || b > 100 ||
                        c < 0 || c > 100) {
                        JOptionPane.showMessageDialog(view,
                            "Marks must be between 0 and 100");
                        return;
                    }

                    model.calculate(view.name.getText(), a, b, c);

                    view.result.setText(
                        "Total: " + model.total +
                        " Average: " + String.format("%.2f", model.avg) +
                        " Grade: " + model.grade
                    );
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(view,
                        "Enter valid marks");
                }
            }
        });
    }
}

public class tutorial9_1 {
    public static void main(String[] args) {
        Student model = new Student();
        StudentView view = new StudentView();
        new StudentController(model, view);
    }
}
