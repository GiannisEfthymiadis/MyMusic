package gui;

import api.MediaOperations;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;


/**
 * Frame για την προβολή άλμπουμ
 */
public class NewArtistFrame extends JFrame {

    private JLabel creationLabel = new JLabel("Δημιουργία νέου καλλιτέχνη");
    SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
    private JLabel nameLabel = new JLabel("Όνομα:");
    private JTextField nameTextField = new JTextField();
    private JLabel nationalityLabel = new JLabel("Εθνικότητα:");
    private JTextField nationalityTextField = new JTextField();
    private JLabel birthdateLabel = new JLabel("Ημερομηνία γέννησης:");
    private JTextField birthTextField = new JTextField();
    private JButton saveButton = new JButton("Καταχώρηση");
    private JCheckBox checkBox1 = new JCheckBox("Συγκρότημα:");
    private JLabel membersLabel = new JLabel("Μέλη:");
    private JTextField membersTextField = new JTextField();

    private JButton backButton = new JButton("Πίσω");

    private JPanel panel = new JPanel();

    private static api.Artist artist;

    private JFrame parent;
    /**
     * Κατασκευαστής του NewArtistFrame
     */
    public NewArtistFrame(JFrame parent) {
        this.parent = parent;
        // Size
        this.setTitle("MyMusic-NewArtist");
        this.setSize(800, 480); // Διαστάσεις του frame
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);

        // Τοποθετεί το παράθυρο στο κέντρο της οθόνης
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int centerX = (int) ((screenSize.getWidth() - this.getWidth()) / 2);
        int centerY = (int) ((screenSize.getHeight() - this.getHeight()) / 2);
        this.setLocation(centerX, centerY);

        creationLabel.setSize(550, 40);
        creationLabel.setLocation(225, 15);
        creationLabel.setForeground(Color.GREEN);
        creationLabel.setFont(new Font("Serif", Font.BOLD, 30));


        // Label-Όνομα του καλλιτέχνη
        nameLabel.setSize(150, 40);
        nameLabel.setLocation(155, 70);
        nameLabel.setForeground(Color.GREEN);
        nameLabel.setFont(new Font("Serif", Font.BOLD, 20));

        nameTextField.setSize(450, 30);
        nameTextField.setLocation(220, 80); // Κέντρο πάνω από τον πίνακα
        nameTextField.setForeground(Color.BLACK);
        nameTextField.setFont(new Font("Serif", Font.BOLD, 18));
        nameTextField.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα



        // Υπολογισμός κεντρικής θέσης για το titleLabel
        int frameWidth = this.getWidth();
        int labelWidth = nameLabel.getPreferredSize().width;
        int labelX = (frameWidth - labelWidth) / 2; // Υπολογισμός x για να είναι στη μέση

        // Label-Εθνικότητα του καλλιτέχνη
        nationalityLabel.setSize(150, 40);
        nationalityLabel.setLocation(110, 120); // Κέντρο πάνω από τον πίνακα
        nationalityLabel.setForeground(Color.GREEN);
        nationalityLabel.setFont(new Font("Serif", Font.BOLD, 20));

        nationalityTextField.setSize(450, 30);
        nationalityTextField.setLocation(220, 130); // Κέντρο πάνω από τον πίνακα
        nationalityTextField.setForeground(Color.BLACK);
        nationalityTextField.setFont(new Font("Serif", Font.BOLD, 18));
        nationalityTextField.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα


        // Label-Ημερομηνία γέννησης του καλλιτέχνη
        birthdateLabel.setSize(220, 70);
        birthdateLabel.setLocation(25, 200); // Κέντρο πάνω από τον πίνακα
        birthdateLabel.setForeground(Color.GREEN);
        birthdateLabel.setFont(new Font("Serif", Font.BOLD, 20));

        birthTextField.setSize(450, 30);
        birthTextField.setLocation(220, 220); // Κέντρο πάνω από τον πίνακα
        birthTextField.setForeground(Color.BLACK);
        birthTextField.setFont(new Font("Serif", Font.BOLD, 18));
        birthTextField.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα


        //
        membersLabel.setSize(150, 40);
        membersLabel.setLocation(160, 260);
        membersLabel.setForeground(Color.GREEN);
        membersLabel.setFont(new Font("Serif", Font.BOLD, 20));
        membersLabel.setVisible(false);

        membersTextField.setSize(450, 30);
        membersTextField.setLocation(220, 270); // Κέντρο πάνω από τον πίνακα
        membersTextField.setForeground(Color.BLACK);
        membersTextField.setFont(new Font("Serif", Font.BOLD, 18));
        membersTextField.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα
        membersTextField.setVisible(false);

        // Προσθέτουμε στο checkbox ένα listener για να δούμε αν έχει επιλεγεί να είναι συγκρότημα ή όχι
        checkBox1.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if(e.getStateChange() == 1){
                    birthdateLabel.setText("Ημερομηνία ίδρυσης:");
                    membersLabel.setVisible(true);
                    membersTextField.setVisible(true);
                } else {
                    birthdateLabel.setText("Ημερομηνία γέννησης:");
                    membersLabel.setVisible(false);
                    membersTextField.setVisible(false);
                }
            }
        });

        checkBox1.setSize(450, 40);
        checkBox1.setLocation(-215, 170); // Κέντρο πάνω από τον πίνακα
        checkBox1.setForeground(Color.GREEN);
        checkBox1.setFont(new Font("Serif", Font.BOLD, 20));
        checkBox1.setOpaque(false);
        checkBox1.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT); // Προσθήκη για να εμφανιστεί το label στα αριστερά

        // SaveButton
        saveButton.setSize(150, 60);
        saveButton.setBackground(Color.GREEN);
        saveButton.setFont(new Font("Serif", Font.BOLD, 20));
        saveButton.setLocation(220, 330);
        saveButton.addActionListener(new NewArtistFrame.ButtonListener());

        // BackButton
        backButton.setSize(150, 60);
        backButton.setBackground(Color.GREEN);
        backButton.setFont(new Font("Serif", Font.BOLD, 20));
        backButton.setLocation(520, 330);
        backButton.addActionListener(new NewArtistFrame.ButtonListener());

        // Panel
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        panel.add(nameLabel);
        panel.add(nationalityLabel);
        panel.add(birthdateLabel);
        panel.add(saveButton);
        panel.add(backButton);
        panel.add(creationLabel);

        panel.add(nameTextField);
        panel.add(nationalityTextField);
        panel.add(birthTextField);
        panel.add(checkBox1);
        panel.add(membersLabel);
        panel.add(membersTextField);
        this.setContentPane(panel);
        this.setVisible(true);
    }

    class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {
            if (event.getSource() == saveButton) {
                String artistName = nameTextField.getText().trim();
                String nationality = nationalityTextField.getText().trim();
                String birth = birthTextField.getText().trim();
                try {
                    Date birthDate = formatter.parse(birth);
                    if(artistName.isEmpty() || nationality.isEmpty() || birth.isEmpty()){
                        JOptionPane.showMessageDialog( null, "Πρέπει να συμπληρώσετε όλα τα πεδία");
                        // Θα μπορούσε να γίνει και έλεγχος του format της ημερομνηνίας γέννησης
                    } else {
                        api.Search search = new api.Search(3, artistName);
                        if(search.doSearch().size()>0){
                            JOptionPane.showMessageDialog( null, "Ο καλλιτέχνης υπάρχει ήδη");
                        } else {
                            String []date = birth.split("/");
                            api.Artist artist = new api.Artist(artistName, nationality, new Date(Integer.parseInt(date[2]), Integer.parseInt(date[1]), Integer.parseInt(date[0])));
                            if(checkBox1.isSelected()){
                                artist.setGroup(true);
                                String memberstxt = membersTextField.getText().trim();
                                String []members = memberstxt.split(",");
                                for(String member:members){
                                    artist.addMember(member);
                                }
                            }
                            MediaOperations.listOfArtists.add(artist);
                            JOptionPane.showMessageDialog(null, "Ο καλλιτέχνης καταχωρήθηκε");
                            nameTextField.setText("");
                            nationalityTextField.setText("");
                            birthTextField.setText("");
                            membersTextField.setText("");
                            MediaOperations.storeMedia(MediaOperations.listOfArtists, MediaOperations.MEDIA_FILE);
                        }
                    }
                } catch (ParseException e) {
                    JOptionPane.showMessageDialog( null, "Η ημερομηνία γέννησης πρέπει να έχει τη μορφή ηη/μμ/εεεε");
                    birthTextField.setText("");
                }


            }  else if (event.getSource() == backButton) {
                dispose();
                parent.setVisible(true);
            }
        }
    }
}
