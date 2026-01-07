package gui;


import api.UserOperations;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Frame για την είσοδο του χρήστη.
 *
 */
public class LoginFrame extends JFrame {

    private JPanel panel = new JPanel();
    private JTextField emailField = new JTextField();
    private JPasswordField passwordField = new JPasswordField();
    private JLabel labelEmail = new JLabel("Email:");
    private JLabel labelPassword = new JLabel("Κωδικός:");
    private JButton button = new JButton("Είσοδος");
    private JLabel label =new JLabel();

    /**
     * Constructor για την αρχικοποίηση των στοιχείων στο frame
     */
    public LoginFrame(){

        //Size
        this.setTitle("MyMusic-Login");
        this.setSize(500,350);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);

        // Τοποθετεί το παράθυρο στο κέντρο της οθόνης
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int centerX = (int) ((screenSize.getWidth() - this.getWidth()) / 2);
        int centerY = (int) ((screenSize.getHeight() - this.getHeight()) / 2);
        this.setLocation(centerX, centerY);

        //ActionListener
        button.addActionListener(new ButtonListener());

        //Label
        //label.setText("Είσοδος");
        label.setText("Συμπληρώστε τα στοιχεία σας για είσοδο!");
        label.setSize(500, 50);
        label.setLocation(60, 25);
        label.setForeground(Color.GREEN);
        label.setFont(new Font("Serif", Font.BOLD, 20));

        //Email
        this.labelEmail.setSize(150,20);
        this.labelEmail.setLocation(65,100);
        this.emailField.setSize(150,25);
        this.emailField.setLocation(65,125);
        this.labelEmail.setForeground(Color.GREEN);
        this.labelEmail.setFont(new Font("Serif", Font.BOLD, 18));
        this.emailField.setBackground(Color.LIGHT_GRAY);
        this.emailField.setFont(new Font ("Serif",Font.BOLD,16));



        //Password
        this.labelPassword.setSize(150,20);
        this.labelPassword.setLocation(65,155);
        this.passwordField.setSize(150,25);
        this.passwordField.setLocation(65,180);
        this.labelPassword.setForeground(Color.GREEN);
        this.labelPassword.setFont(new Font("Serif", Font.BOLD, 18));
        this.passwordField.setBackground(Color.LIGHT_GRAY);
        this.passwordField.setFont(new Font ("Serif",Font.BOLD,16));

        //Button
        this.button.setSize(120,60);
        this.button.setLocation(300,130);
        this.button.setBackground(Color.GREEN);
        this.button.setForeground(Color.BLACK);
        this.button.setFont(new Font("Serif", Font.BOLD, 18));

        //Panel
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        panel.add(this.emailField);
        panel.add(labelEmail);
        panel.add(this.passwordField);
        panel.add(labelPassword);
        panel.add(this.button);
        panel.add(label);
        this.setContentPane(panel);
        this.setVisible(true);
    }

    /**
     * ButtonListener για τα κουμπάκια του frame
     */
    class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent arg0) {
            String email = emailField.getText();
            String password = passwordField.getText();
            // Ελέγχουμε αν τα πεδία είναι κενά
            if(email.length()==0 || password.length()==0){
                JOptionPane.showMessageDialog( null, "Πρέπει να συμπληρώσετε το όνομα χρήστη και τον κωδικό!");
                return;
            }


            // Ελέγχουμε αν υπάρχει ο χρήστης
            api.User user = UserOperations.checkUser(email, password);
            if(user == null){
                JOptionPane.showMessageDialog( null, "Δεν υπάρχει ο χρήστης");
            } else {
                MainFrame.user = user;
                dispose();
                new HomeFrame();
            }
        }
    }
}


