import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;

public class TemperatureClient extends JFrame {
    private final JTextField tempField;
    private final JTextField ipField;
    private final JTextField portField;
    private final JButton sendButton;
    public TemperatureClient() {
        super("Temperature Sensor - Client");

        JLabel ipLabel = new JLabel("Server IP:");
        JLabel portLabel = new JLabel("Port:");
        JLabel tempLabel = new JLabel("Temperature (°C):");

        ipField = new JTextField("localhost", 10);
        portField = new JTextField("5000", 5);
        tempField = new JTextField(10);
        sendButton = new JButton("Send Temperature");

        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.add(ipLabel);
        panel.add(ipField);
        panel.add(portLabel);
        panel.add(portField);
        panel.add(tempLabel);
        panel.add(tempField);
        panel.add(new JLabel(""));
        panel.add(sendButton);

        add(panel, BorderLayout.CENTER);
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

        sendButton.addActionListener(new SendAction());
    }

    private class SendAction implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String ip = ipField.getText().trim();
            int port = Integer.parseInt(portField.getText().trim());
            String temperature = tempField.getText().trim();

            try (Socket socket = new Socket(ip, port);
                 PrintWriter output = new PrintWriter(socket.getOutputStream(), true)) {

                output.println(temperature);
                JOptionPane.showMessageDialog(null, "Temperature sent successfully!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TemperatureClient::new);
    }
}
