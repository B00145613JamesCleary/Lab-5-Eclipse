import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Lab5Part4 extends JFrame implements Runnable {
    private static final long serialVersionUID = 1L;
    private final JButton startButton;
    private final JButton stopButton;
    private final JPanel buttonPanel;

    private volatile boolean running = false;
    private String currentLight = "red";

    public Lab5Part4() {
        setTitle("Stop The Lights");
        setSize(200, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        buttonPanel = new JPanel();
        startButton = new JButton("Start");
        stopButton = new JButton("Stop");

        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);

        add(buttonPanel, BorderLayout.SOUTH);

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startLights();
            }
        });

        stopButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stopLights();
            }
        });
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        drawLights(g, currentLight);
    }

    private void drawLights(Graphics g, String light) {
        g.setColor(Color.BLACK);
        g.fillRect(50, 50, 100, 260);

        g.setColor(light.equals("red") ? Color.RED : Color.DARK_GRAY);
        g.fillOval(75, 60, 50, 50);

        g.setColor(light.equals("amber") ? Color.ORANGE : Color.DARK_GRAY);
        g.fillOval(75, 130, 50, 50);

        g.setColor(light.equals("green") ? Color.GREEN : Color.DARK_GRAY);
        g.fillOval(75, 200, 50, 50);
    }

    private void startLights() {
        running = true;
        new Thread(this).start();
    }

    private void stopLights() {
        running = false;
    }

    @Override
    public void run() {
        while (running) {
            currentLight = "red";
            repaint();
            sleep(1000);
            currentLight = "amber";
            repaint();
            sleep(1000);
            currentLight = "green";
            repaint();
            sleep(1000);
        }
    }

    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Lab5Part4 stopTheLights = new Lab5Part4();
                stopTheLights.setVisible(true);
            }
        });
    }
}
