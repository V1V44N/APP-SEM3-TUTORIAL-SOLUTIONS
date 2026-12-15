
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class ServiceModel {
    int cost;

    int calculate(boolean general, boolean oil,
                   boolean brake, boolean battery) {
        cost = 0;

        if (general)
            cost += 1000;
        if (oil)
            cost += 800;
        if (brake)
            cost += 1200;
        if (battery)
            cost += 500;

        return cost;
    }
}

class ServiceView extends JFrame {
    JTextField reg;
    JRadioButton two, car;
    JCheckBox general, oil, brake, battery;
    JButton calculate;
    JLabel result;

    ServiceView() {
        setTitle("Vehicle Service Cost");
        setSize(350, 400);
        setLayout(new FlowLayout());

        add(new JLabel("Registration Number"));
        reg = new JTextField(15);
        add(reg);

        two = new JRadioButton("Two Wheeler");
        car = new JRadioButton("Car");

        ButtonGroup bg = new ButtonGroup();
        bg.add(two);
        bg.add(car);

        add(two);
        add(car);

        general = new JCheckBox("General Service - Rs.1000");
        oil = new JCheckBox("Oil Change - Rs.800");
        brake = new JCheckBox("Brake Service - Rs.1200");
        battery = new JCheckBox("Battery Check - Rs.500");

        add(general);
        add(oil);
        add(brake);
        add(battery);

        calculate = new JButton("Calculate Cost");
        add(calculate);

        result = new JLabel("Total Cost: Rs.0");
        add(result);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}

class ServiceController {
    ServiceModel model;
    ServiceView view;

    ServiceController(ServiceModel m, ServiceView v) {
        model = m;
        view = v;

        view.calculate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (view.reg.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(view,
                        "Enter registration number");
                    return;
                }

                if (!view.two.isSelected() && !view.car.isSelected()) {
                    JOptionPane.showMessageDialog(view,
                        "Select vehicle type");
                    return;
                }

                int cost = model.calculate(
                    view.general.isSelected(),
                    view.oil.isSelected(),
                    view.brake.isSelected(),
                    view.battery.isSelected()
                );

                view.result.setText("Total Cost: Rs." + cost);
            }
        });
    }
}

public class tutorial9_2 {
    public static void main(String[] args) {
        ServiceModel model = new ServiceModel();
        ServiceView view = new ServiceView();
        new ServiceController(model, view);
    }
}
