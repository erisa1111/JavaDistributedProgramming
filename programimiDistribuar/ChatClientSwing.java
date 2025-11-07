package programimiDistribuar;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class ChatClientSwing extends UnicastRemoteObject implements ChatClientInterface {

    private final String name;
    private final ChatServerInterface server;
    private final JTextArea messageArea;
    private final JTextField inputField;

    protected ChatClientSwing(String name, ChatServerInterface server) throws Exception {
        super();
        this.name = name;
        this.server = server;
        this.server.registerClient(this);

        // GUI Setup
        JFrame frame = new JFrame("Chat - " + name);
        messageArea = new JTextArea(20, 40);
        messageArea.setEditable(false);
        inputField = new JTextField(40);

        JButton sendButton = new JButton("Dërgo");

        JPanel panel = new JPanel();
        panel.add(inputField);
        panel.add(sendButton);

        frame.getContentPane().add(new JScrollPane(messageArea), BorderLayout.CENTER);
        frame.getContentPane().add(panel, BorderLayout.SOUTH);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Send on button click or Enter
        ActionListener sendListener = e -> {
            String msg = inputField.getText().trim();
            if (!msg.isEmpty()) {
                try {
                    server.sendMessage(name, msg);
                    inputField.setText("");
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        };

        sendButton.addActionListener(sendListener);
        inputField.addActionListener(sendListener);
    }

    @Override
    public void receiveMessage(String message) {
        SwingUtilities.invokeLater(() -> messageArea.append(message + "\n"));
        //return message;
    }

    public static void main(String[] args) {
        try {
            String name = JOptionPane.showInputDialog("Shkruani emrin tuaj:");
            if (name == null || name.trim().isEmpty()) return;

            Registry registry = LocateRegistry.getRegistry("localhost", 2800);
            ChatServerInterface server = (ChatServerInterface) registry.lookup("ChatServer");

            new ChatClientSwing(name, server);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gabim gjatë lidhjes me serverin.");
        }
    }
}