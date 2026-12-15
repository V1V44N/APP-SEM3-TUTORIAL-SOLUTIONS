import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

class gui extends JFrame {
    JList<String> courses;
    JTable table;
    JButton add;
    JButton remove;
    DefaultTableModel model;
    gui() {

        setTitle("Student Course Management");
        setSize(600, 400);
        setLayout(new FlowLayout());
        String courseList[] = {
            "Java Programming",
            "Data Structures",
            "Computer Networks",
            "Database Management",
            "Operating Systems"
        };
        courses = new JList<>(courseList);
        add(new JScrollPane(courses));

        add = new JButton("Add Course");
        remove = new JButton("Remove Course");
        add(add);
        add(remove);
        String columns[] = {"Student Name","Selected Course","Enrollment Status"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        add(new JScrollPane(table));
        add.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String course = courses.getSelectedValue();
                if (course != null) {
                    model.addRow(new Object[] {
                        "Student",
                        course,
                        "Enrolled"
                    });
                }
            }
        });
        remove.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    model.removeRow(row);
                }
            }
        });
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}

public class tutorial8_5{
    public static void main() {
        gui g= new gui();
    }
}