package gui;

import api.MediaOperations;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;


/**
 * Frame για την προβολή άλμπουμ
 */
public class NewAlbumFrame extends JFrame {

    private JLabel nameLabel = new JLabel("Όνομα:");
    private JTextField nameTextField = new JTextField();
    private JLabel yearLabel = new JLabel("Έτος:");
    private JTextField yearTextField = new JTextField();
    private JLabel creationLabel = new JLabel("Δημιουργία νέου άλμπουμ");
    private JButton saveButton = new JButton("Καταχώρηση");
    private JTable jTableArtists; // Πίνακας για εμφάνιση των αποτελεσμάτων αναζήτησης
    private DefaultTableModel model; // Μοντέλο για διαχείριση δεδομένων στον πίνακα
    private JButton backButton = new JButton("Πίσω");

    private JPanel panel = new JPanel();

    private static api.Artist artist;

    private JFrame parent;
    /**
     * Κατασκευαστής του NewAlbumFrame
     */
    public NewAlbumFrame(JFrame parent) {
        this.parent = parent;
        // Size
        this.setTitle("MyMusic-NewAlbum");
        this.setSize(800, 550); // Διαστάσεις του frame
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);

        // Τοποθετεί το παράθυρο στο κέντρο της οθόνης
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int centerX = (int) ((screenSize.getWidth() - this.getWidth()) / 2);
        int centerY = (int) ((screenSize.getHeight() - this.getHeight()) / 2);
        this.setLocation(centerX, centerY);


        nameLabel.setSize(150, 40);
        nameLabel.setLocation(60, 90);
        nameLabel.setForeground(Color.GREEN);
        nameLabel.setFont(new Font("Serif", Font.BOLD, 20));

        nameTextField.setSize(450, 30);
        nameTextField.setLocation(130, 100); // Κέντρο πάνω από τον πίνακα
        nameTextField.setForeground(Color.BLACK);
        nameTextField.setFont(new Font("Serif", Font.BOLD, 18));
        nameTextField.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα


        yearLabel.setSize(150, 40);
        yearLabel.setLocation(70, 130); // Κέντρο πάνω από τον πίνακα
        yearLabel.setForeground(Color.GREEN);
        yearLabel.setFont(new Font("Serif", Font.BOLD, 20));

        yearTextField.setSize(450, 30);
        yearTextField.setLocation(130, 140); // Κέντρο πάνω από τον πίνακα
        yearTextField.setForeground(Color.BLACK);
        yearTextField.setFont(new Font("Serif", Font.BOLD, 18));
        yearTextField.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα



        // Υπολογισμός κεντρικής θέσης για το titleLabel
        int frameWidth = this.getWidth();
        int labelWidth = nameLabel.getPreferredSize().width;
        int labelX = (frameWidth - labelWidth) / 2; // Υπολογισμός x για να είναι στη μέση


        // Label-
        creationLabel.setSize(550, 70);
        creationLabel.setLocation(200, 15); // Κέντρο πάνω από τον πίνακα
        creationLabel.setForeground(Color.GREEN);
        creationLabel.setFont(new Font("Serif", Font.BOLD, 30));

        // SaveButton
        saveButton.setSize(150, 60);
        saveButton.setBackground(Color.GREEN);
        saveButton.setFont(new Font("Serif", Font.BOLD, 20));
        saveButton.setLocation(600, 200);
        saveButton.addActionListener(new NewAlbumFrame.ButtonListener());

        // BackButton
        backButton.setSize(150, 60);
        backButton.setBackground(Color.GREEN);
        backButton.setFont(new Font("Serif", Font.BOLD, 20));
        backButton.setLocation(600, 420);
        backButton.addActionListener(new NewAlbumFrame.ButtonListener());

        // Δημιουργία πίνακα (JTable) με τα αποτελέσματα της αναζήτησης
        String[] columnNames = {"Καλλιτέχνης"}; // Στήλες πίνακα (μόνο μία στήλη για την ονομασία)
        Object[][] data = {}; // Κενό αρχικό περιεχόμενο
        model = new DefaultTableModel(data, columnNames) {
            // Απενεργοποίηση επεξεργασίας από τον χρήστη για τα κελιά του πίνακα
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        jTableArtists = new JTable(model);
        jTableArtists.setShowGrid(true); // Εμφάνιση γραμμών πλέγματος
        jTableArtists.setGridColor(Color.BLACK); // Μαύρες γραμμές στο πλέγμα
        jTableArtists.setBackground(Color.LIGHT_GRAY); // Ανοιχτό γκρι χρώμα για το φόντο του πίνακα
        jTableArtists.setFont(new Font("Serif",Font.BOLD,16));

        // Προσαρμογές στην κεφαλίδα του πίνακα
        JTableHeader tableHeader = jTableArtists.getTableHeader();
        tableHeader.setFont(new Font("Serif", Font.BOLD, 20)); // Γραμματοσειρά κεφαλίδας
        tableHeader.setBackground(Color.GREEN); // Πράσινο χρώμα κεφαλίδας

        // Απενεργοποίηση δυνατότητας μεταβολής μεγέθους στηλών και αλλαγής θέσης στηλών
        jTableArtists.getTableHeader().setResizingAllowed(false);
        jTableArtists.getTableHeader().setReorderingAllowed(false);
        jTableArtists.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(jTableArtists); // Προσθήκη JScrollPane για να μπορεί ο πίνακας να έχει scrollbar
        scrollPane.setBounds(130, 200, 450, 280);
        scrollPane.getViewport().setBackground(Color.LIGHT_GRAY); // Φόντο του πίνακα μέσα στο JScrollPane

        // Προσθήκη καλλιτεχνών στον πίνακα με τους καλλιτέχνες
        for (int i = 0; i < MediaOperations.listOfArtists.size(); i++) {
            Vector row = new Vector();
            api.Artist artist = (api.Artist) MediaOperations.listOfArtists.get(i);
            row.add(artist.getName());
            model.addRow(row);
        }
        // Panel
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        panel.add(nameLabel);
        panel.add(yearLabel);
        panel.add(creationLabel);
        panel.add(saveButton);
        panel.add(backButton);

        panel.add(nameTextField);
        panel.add(yearTextField);
        panel.add(scrollPane); // Προσθήκη του πίνακα στο panel
        this.setContentPane(panel);
        this.setVisible(true);
    }

    class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {
            if (event.getSource() == saveButton) {
                String albumName = nameTextField.getText().trim();
                String yeartxt = yearTextField.getText().trim();
                try {
                    if(albumName.isEmpty() || yeartxt.isEmpty()){
                        JOptionPane.showMessageDialog( null, "Πρέπει να συμπληρώσετε όλα τα πεδία");
                        // Θα μπορούσε να γίνει και έλεγχος του format της ημερομνηνίας γέννησης
                    } else {
                        int year = Integer.parseInt(yeartxt);
                        if(year<1000 || year>9999){
                            throw new NumberFormatException();
                        }
                        int row = jTableArtists.getSelectedRow();
                        if(row==-1){
                            JOptionPane.showMessageDialog( null, "Πρέπει να επιλέξετε καλλιτέχνη!");
                        } else {
                            String artistName = (String)model.getValueAt(row,0);

                            // Αναζήτηση του καλλιτέχνη με βάση το όνομά του
                            api.Search search = new api.Search(3, artistName);
                            artist = (api.Artist) search.doSearch().get(0);

                            api.Album album = new api.Album(albumName, artist, year);
                            MediaOperations.listOfAlbums.add(album);
                            artist.addAlbum(album);
                            JOptionPane.showMessageDialog(null, "Το album καταχωρήθηκε");
                            nameTextField.setText("");
                            yearTextField.setText("");
                            jTableArtists.clearSelection();
                            MediaOperations.storeMedia(MediaOperations.listOfArtists, MediaOperations.MEDIA_FILE);
                        }
                    }
                } catch (NumberFormatException  e) {
                    JOptionPane.showMessageDialog( null, "Το έτος για το album θα πρέπει να είναι τετραψήφιος ακέραιος");
                    yearTextField.setText("");
                }


            }  else if (event.getSource() == backButton) {
                dispose();
                parent.setVisible(true);
            }
        }
    }
}
