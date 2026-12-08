import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TrafficLight extends JFrame implements ActionListener {

    LightPanel panel;
    JButton btnRestart;
    JLabel lblInfo;
    Timer timer;

    public TrafficLight() {
        setTitle("Traffic light");
        setSize(300, 480);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        panel = new LightPanel();
        panel.setBounds(0, 0, 300, 340);
        add(panel);

        lblInfo = new JLabel("", SwingConstants.CENTER);
        lblInfo.setFont(new Font("Arial", Font.BOLD, 16));
        lblInfo.setBounds(50, 345, 200, 25);
        add(lblInfo);

        btnRestart = new JButton("Restart");
        btnRestart.setBounds(100, 380, 100, 30);
        add(btnRestart);

        btnRestart.addActionListener(this);

        timer = new Timer(1000, this);
        timer.start();
        updateInfo();
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == timer) {
            panel.seconds++;

            if (panel.light == 0 && panel.seconds == 10) {
                panel.light = 1;
                panel.seconds = 0;
            } else if (panel.light == 1 && panel.seconds == 3) {
                panel.light = 2;
                panel.seconds = 0;
            } else if (panel.light == 2 && panel.seconds == 7) {
                panel.light = 0;
                panel.seconds = 0;
            }
        }

        if (e.getSource() == btnRestart) {
            panel.light = 0;
            panel.seconds = 0;
            timer.restart();
        }

        updateInfo();
        panel.repaint();
    }

    void updateInfo() {
        if (panel.light == 0) {
            lblInfo.setText("Red " + (10 - panel.seconds) + " s");
        } else if (panel.light == 1) {
            lblInfo.setText("Yellow " + (3 - panel.seconds) + " s");
        } else {
            lblInfo.setText("Green " + (7 - panel.seconds) + " s");
        }
    }

    public static void main(String[] args) {
        new TrafficLight().setVisible(true);
    }
}

class LightPanel extends JPanel {

    int light = 0;
    int seconds = 0;

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.DARK_GRAY);
        g.fillRoundRect(90, 20, 120, 310, 30, 30);

        if (light == 0) {
            g.setColor(Color.RED);
        } else {
            g.setColor(new Color(90, 0, 0));
        }
        g.fillOval(110, 40, 80, 80);

        if (light == 1) {
            g.setColor(Color.YELLOW);
        } else {
            g.setColor(new Color(90, 90, 0));
        }
        g.fillOval(110, 135, 80, 80);

        if (light == 2) {
            g.setColor(Color.GREEN);
        } else {
            g.setColor(new Color(0, 90, 0));
        }
        g.fillOval(110, 230, 80, 80);
    }
}
