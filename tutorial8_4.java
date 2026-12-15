import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class gui extends JFrame {
    JTextField username;
    JPasswordField password;
    JCheckBox remember;
    JCheckBox notifications;
    JButton login;
    gui(){
        setTitle("User Login");
        setSize(400, 350);
        setLayout(new FlowLayout());
        add(new JLabel("Username:"));
        username = new JTextField(20);
        add(username);

        add(new JLabel("Password:"));
        password = new JPasswordField(20);
        add(password);
        
        remember = new JCheckBox("Remember Me");
        notifications = new JCheckBox("Receive Notifications");
        add(remember);
        add(notifications);
        login = new JButton("Login");
        add(login);
        login.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String user = username.getText();
                String pass = new String(password.getPassword());
                if (user.equals("admin") && pass.equals("1234")) {
                    JOptionPane.showMessageDialog(
                        null,
                        "LOGIN SUCCESSFUL"
                        + "\nRemember Me: " + remember.isSelected()
                        + "\nReceive Notifications: " + notifications.isSelected()
                    );
                }
                else {
                    JOptionPane.showMessageDialog(
                        null,
                        "INVALID USERNAME OR PASSWORD"
                    );
                }
            }
        });
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
public class tutorial8_4{
    public static void main() {
        gui g= new gui();
    }
}