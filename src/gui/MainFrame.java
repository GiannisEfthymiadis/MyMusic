package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * To MainFrame είναι το βασικό παράθυρο εφαρμογής για το MyMusic.
 */
public class MainFrame extends JFrame {
    // Ο χρήστης που έχει κάνει login
    public static api.User user = null;

    private JPanel panel = new JPanel();
    private JButton loginButton = new JButton("Είσοδος");
    private JButton signUpButton = new JButton("Εγγραφή");
    private JLabel label = new JLabel();

    /**
     * Κατασκευαστής τoυ MainFrame.
     */
    public MainFrame() {

        //Size
        this.setTitle("MyMusic-Main");
        this.setSize(450, 300);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);

        // Τοποθετεί το παράθυρο στο κέντρο της οθόνης
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int centerX = (int) ((screenSize.getWidth() - this.getWidth()) / 2);
        int centerY = (int) ((screenSize.getHeight() - this.getHeight()) / 2);
        this.setLocation(centerX, centerY);

        //ActionListeners
        loginButton.addActionListener(new MainFrame.ButtonListener());
        signUpButton.addActionListener(new MainFrame.ButtonListener());

        //Label
        label.setSize(350, 100);
        label.setLocation(85, 30);
        label.setForeground(Color.GREEN); // Αλλαγή χρώματος σε κόκκινο
        label.setFont(new Font("Serif", Font.BOLD, 20)); // Μεγαλώνει τα γράμματα

        //LoginButton
        loginButton.setSize(120, 40);
        loginButton.setLocation(50, 150);
        loginButton.setBackground(Color.GREEN);
        loginButton.setFont(new Font("Serif", Font.BOLD, 18)); // Μεγαλώνει τα γράμματα

        //SignUpButton
        signUpButton.setSize(120, 40);
        signUpButton.setLocation(250, 150);
        signUpButton.setBackground(Color.GREEN);
        signUpButton.setFont(new Font("Serif", Font.BOLD, 18)); // Μεγαλώνει τα γράμματα

        //Panel
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        panel.add(this.label);
        label.setText("Καλώς ήρθατε στο MyMusic!");
        panel.add(this.loginButton);
        panel.add(this.signUpButton);
        this.setContentPane(panel);
        this.setVisible(true);
    }

    /**
     * Buttonlistener για τα κουμπάκια του frame
     */
    class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {

            // Αν πατηθεί το Login
            if (event.getSource() == loginButton) {
                LoginFrame lf = new LoginFrame();
                dispose();
            } else {
                // Αν πατηθεί το SignUp
                SignUpFrame sf = new SignUpFrame();
                dispose();
            }
        }
    }
}