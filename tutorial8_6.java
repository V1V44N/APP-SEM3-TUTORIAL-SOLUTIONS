import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class gui extends JFrame {
    JTextArea textArea;
    JMenuBar menuBar;
    JMenu file;
    JMenu edit;
    JMenuItem newFile;
    JMenuItem clear;
    JMenuItem exit;
    JMenuItem cut;
    JMenuItem copy;
    JMenuItem paste;
    gui(){
        setTitle("Text Editor");
        setSize(600, 500);
        textArea = new JTextArea();
        add(new JScrollPane(textArea));
        menuBar = new JMenuBar();
        file = new JMenu("File");
        edit = new JMenu("Edit");
        newFile = new JMenuItem("New");
        clear = new JMenuItem("Clear");
        exit = new JMenuItem("Exit");
        cut = new JMenuItem("Cut");
        copy = new JMenuItem("Copy");
        paste = new JMenuItem("Paste");
        file.add(newFile);
        file.add(clear);
        file.add(exit);
        edit.add(cut);
        edit.add(copy);
        edit.add(paste);
        menuBar.add(file);
        menuBar.add(edit);
        setJMenuBar(menuBar);
        newFile.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.setText("");
            }
        });
        clear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.setText("");
            }
        });
        exit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        cut.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.cut();
            }
        });
        copy.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.copy();
            }
        });
        paste.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.paste();
            }
        });
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
public class tutorial8_6{
    public static void main() {
       gui g=  new gui();
    }
}