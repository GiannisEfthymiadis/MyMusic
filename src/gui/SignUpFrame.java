package gui;

import api.Favourites;
import api.User;
import api.UserOperations;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


/**
 * Frame για την εγγραφή του χρήστη.
 *
 */
public class SignUpFrame extends JFrame{
    private JPanel panel = new JPanel();
    private JTextField nameField= new JTextField();
    private JTextField emailField = new JTextField();
    private JPasswordField passwordField = new JPasswordField();
    private JButton button = new JButton("Εγγραφή");
    private JLabel labelName= new JLabel("Όνομα:");
    private JLabel labelEmail = new JLabel("Email:");
    private JLabel labelPassword = new JLabel("Κωδικός:");
    private JLabel label =new JLabel();

    /**
     * Κατασκευαστής του SignUpFrame.
     */
    public SignUpFrame(){

        //Size-Location
        this.setTitle("MyMusic-Sign up");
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
        //label.setText("Εγγραφή");
        label.setText("Συμπληρώστε τα στοιχεία σας για εγγραφή!");
        label.setSize(500, 50);
        label.setLocation(60, 25);
        label.setForeground(Color.GREEN);
        label.setFont(new Font("Serif", Font.BOLD, 20));

        //Name
        this.labelName.setSize(150,20);
        this.labelName.setLocation(65,90);
        this.nameField.setSize(150,25);
        this.nameField.setLocation(65,115);
        this.labelName.setForeground(Color.GREEN);
        this.labelName.setFont(new Font("Serif", Font.BOLD, 18));
        this.nameField.setBackground(Color.LIGHT_GRAY);
        this.nameField.setFont(new Font ("Serif",Font.BOLD,16));

        //Email
        this.labelEmail.setSize(150,20);
        this.labelEmail.setLocation(65,145);
        this.emailField.setSize(150,25);
        this.emailField.setLocation(65,170);
        this.labelEmail.setForeground(Color.GREEN);
        this.labelEmail.setFont(new Font("Serif", Font.BOLD, 18));
        this.emailField.setBackground(Color.LIGHT_GRAY);
        this.emailField.setFont(new Font ("Serif",Font.BOLD,16));

        //Password
        this.labelPassword.setSize(150,20);
        this.labelPassword.setLocation(65,200);
        this.passwordField.setSize(150,25);
        this.passwordField.setLocation(65,225);
        this.labelPassword.setForeground(Color.GREEN);
        this.labelPassword.setFont(new Font("Serif", Font.BOLD, 18));
        this.passwordField.setBackground(Color.LIGHT_GRAY);
        this.passwordField.setFont(new Font ("Serif",Font.BOLD,16));

        //Button
        this.button.setSize(120,60);
        this.button.setLocation(300,140);
        this.button.setBackground(Color.GREEN);
        this.button.setForeground(Color.BLACK);
        this.button.setFont(new Font("Serif", Font.BOLD, 18));

        //Panel
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        panel.add(this.labelName);
        panel.add(this.nameField);
        panel.add(this.labelEmail);
        panel.add(this.emailField);
        panel.add(this.labelPassword);
        panel.add(this.passwordField);
        panel.add(this.button);
        panel.add(label);
        this.setContentPane(panel);
        this.setVisible(true);

    }

    /**
     * Buttonlistener για το κουμπί.
     */
    class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent arg0) {

            String name =nameField.getText();
            String email = emailField.getText();
            String password = passwordField.getText();

            // Έλεγχος αν έχουν σμυπληρωθεί τα πεδία
            if(name.length()==0 ||email.length()==0 || password.length()==0){
                JOptionPane.showMessageDialog( null, "Πρέπει να συμπληρώσετε όλα τα πεδία");
                return;
            }

            // Έλεγχος για το μήκος του κωδικού
            if(password.length()<7){
                JOptionPane.showMessageDialog( null, "Ο κωδικός πρέπει να είναι τουλάχιστον 7 χαρακτήρες");
                return;
            }

            User user = new User(name,email,password, new Favourites());
            UserOperations.addUser(user);

            //Αποθήκευση του νέου χρήστη
            UserOperations.storeListOfUsers(UserOperations.listOfUsers, UserOperations.USER_FILE);

            LoginFrame lf = new LoginFrame();
            dispose();

        }
    }

}