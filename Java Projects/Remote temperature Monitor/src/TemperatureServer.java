import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.*;

public class TemperatureServer extends JFrame {
    private final JTextArea displayArea;
    private ServerSocket serverSocket;

    public TemperatureServer() {
        super("Remote Temperature Monitor - Server");
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        add(scrollPane, BorderLayout.CENTER);
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

        startServer();
    }

    private void startServer() {
        new Thread(() -> {
            try {
                serverSocket = new ServerSocket(5000);
                displayArea.append("Server started on port 5000...\n");

                while (true) {
                    Socket clientSocket = serverSocket.accept();
                    new ClientHandler(clientSocket).start();
                }
            } catch (IOException e) {
                displayArea.append("Error: " + e.getMessage() + "\n");
            }
        }).start();
    }

    private class ClientHandler extends Thread {
        private final Socket clientSocket;

        public ClientHandler(Socket socket) {
            this.clientSocket = socket;
        }

        public void run() {
            try {
                BufferedReader input = new BufferedReader(
                        new InputStreamReader(clientSocket.getInputStream()));
                String temperature = input.readLine();
                String clientIP = clientSocket.getInetAddress().getHostAddress();

                SwingUtilities.invokeLater(() -> {
                    displayArea.append("Client [" + clientIP + "] → Temperature: " + temperature + "°C\n");
                });

                input.close();
                clientSocket.close();
            } catch (IOException e) {
                displayArea.append("Client error: " + e.getMessage() + "\n");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TemperatureServer::new);
    }
}
