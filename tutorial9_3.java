
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class EmployeeModel {
    String username = "admin";
    String password = "admin123";
    ArrayList<String> employees = new ArrayList<>();

    boolean login(String u, String p) {
        return username.equals(u) && password.equals(p);
    }

    boolean changePassword(String oldp, String newp, String conf) {
        if (password.equals(oldp) && newp.equals(conf)
                && !newp.isEmpty()) {
            password = newp;
            return true;
        }
        return false;
    }
}

class EmployeeView extends JFrame {
    JTextField user;
    JPasswordField pass;
    JButton login;
    EmployeeModel model;

    EmployeeView(EmployeeModel m) {
        model = m;
        setTitle("Employee Login");
        setSize(300, 200);
        setLayout(new FlowLayout());

        add(new JLabel("Username"));
        user = new JTextField(15);
        add(user);

        add(new JLabel("Password"));
        pass = new JPasswordField(15);
        add(pass);

        login = new JButton("Login");
        add(login);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

        login.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (model.login(user.getText(),
                        new String(pass.getPassword()))) {
                    JOptionPane.showMessageDialog(null,
                        "Login successful");
                    new PortalView(model);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null,
                        "Invalid username or password");
                }
            }
        });
    }
}

class PortalView extends JFrame {
    EmployeeModel model;

    PortalView(EmployeeModel m) {
        model = m;
        setTitle("Employee Management Portal");
        setSize(450, 300);

        JMenuBar mb = new JMenuBar();
        JMenu emp = new JMenu("Employee");
        JMenu tools = new JMenu("Tools");
        JMenu exit = new JMenu("Exit");

        JMenuItem addEmp = new JMenuItem("Add Employee");
        JMenuItem viewEmp = new JMenuItem("View Employee");
        JMenuItem change = new JMenuItem("Change Password");
        JMenuItem logout = new JMenuItem("Logout");
        JMenuItem quit = new JMenuItem("Exit Application");

        emp.add(addEmp);
        emp.add(viewEmp);
        tools.add(change);
        exit.add(logout);
        exit.add(quit);

        mb.add(emp);
        mb.add(tools);
        mb.add(exit);
        setJMenuBar(mb);

        addEmp.addActionListener(e -> {
            JTextField id = new JTextField();
            JTextField name = new JTextField();
            JTextField dept = new JTextField();

            Object[] fields = {
                "Employee ID:", id,
                "Employee Name:", name,
                "Department:", dept
            };

            int result = JOptionPane.showConfirmDialog(this,
                fields, "Add Employee", JOptionPane.OK_CANCEL_OPTION);

            if (result == JOptionPane.OK_OPTION) {
                if (id.getText().trim().isEmpty() ||
                    name.getText().trim().isEmpty() ||
                    dept.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                        "Fill all fields");
                } else {
                    model.employees.add(id.getText() + " - " +
                        name.getText() + " - " + dept.getText());

                    JOptionPane.showMessageDialog(this,
                        "Employee added successfully");
                }
            }
        });

        viewEmp.addActionListener(e -> {
            if (model.employees.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "No employees found");
            } else {
                JOptionPane.showMessageDialog(this,
                    String.join("\n", model.employees));
            }
        });

        change.addActionListener(e -> {
            JPasswordField oldp = new JPasswordField();
            JPasswordField newp = new JPasswordField();
            JPasswordField conf = new JPasswordField();

            Object[] fields = {
                "Old Password:", oldp,
                "New Password:", newp,
                "Confirm Password:", conf
            };

            int result = JOptionPane.showConfirmDialog(this,
                fields, "Change Password",
                JOptionPane.OK_CANCEL_OPTION);

            if (result == JOptionPane.OK_OPTION) {
                boolean changed = model.changePassword(
                    new String(oldp.getPassword()),
                    new String(newp.getPassword()),
                    new String(conf.getPassword())
                );

                if (changed)
                    JOptionPane.showMessageDialog(this,
                        "Password changed successfully");
                else
                    JOptionPane.showMessageDialog(this,
                        "Invalid old password or passwords do not match");
            }
        });

        logout.addActionListener(e -> {
            new EmployeeView(model);
            dispose();
        });

        quit.addActionListener(e -> System.exit(0));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}

public class tutorial9_3 {
    public static void main(String[] args) {
        EmployeeModel model = new EmployeeModel();
        new EmployeeView(model);
    }
}
