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
public class NewSongFrame extends JFrame {
    private JLabel header=new JLabel("Δημιουργία νέου τραγουδιού");
    private JLabel titleLabel = new JLabel("Τίτλος:");
    private JTextField titleTextField = new JTextField();
    private JLabel durationLabel = new JLabel("Διάρκεια:");
    private JTextField durationTextField = new JTextField();
    private JLabel yearLabel = new JLabel("Έτος:");
    private JTextField yearTextField = new JTextField();
    private JLabel composerLabel = new JLabel("Συνθέτης:");
    private JTextField composerTextField = new JTextField();
    private JLabel lyricistLabel = new JLabel("Στιχουργός:");
    private JTextField lyricistTextField = new JTextField();
    private JLabel filenameLabel = new JLabel("Όνομα αρχείου:");
    private JTextField filenameTextField = new JTextField();
    private JTextArea lyricsArea = new JTextArea("");
    private JLabel participationsLabel = new JLabel("Συμμετοχές:");
    private JTextField participationsTextField = new JTextField();
    private JLabel lyricsLabel = new JLabel("Στίχοι:");
    private JButton saveButton = new JButton("Καταχώρηση");
    private JTable jTableAlbums; // Πίνακας για εμφάνιση των αποτελεσμάτων αναζήτησης
    private DefaultTableModel model; // Μοντέλο για διαχείριση δεδομένων στον πίνακα
    private JButton backButton = new JButton("Πίσω");
    private JLabel urlLabel =new JLabel("Web link:");
    private JTextField urlTextField = new JTextField();
    private JPanel panel = new JPanel();

    private static api.Album album;
    private static api.Artist artist;
    private JFrame parent;
    /**
     * Κατασκευαστής του NewSongFrame
     */
    public NewSongFrame(JFrame parent) {
        this.parent = parent;
        // Size
        this.setTitle("MyMusic-NewSong");
        this.setSize(1200, 750); // Διαστάσεις του frame
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);

        // Τοποθετεί το παράθυρο στο κέντρο της οθόνης
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int centerX = (int) ((screenSize.getWidth() - this.getWidth()) / 2);
        int centerY = (int) ((screenSize.getHeight() - this.getHeight()) / 2);
        this.setLocation(centerX, centerY);

        header.setSize(600, 60);
        header.setLocation(350, 20);
        header.setForeground(Color.GREEN);
        header.setFont(new Font("Serif", Font.BOLD, 40));

        titleLabel.setSize(150, 40);
        titleLabel.setLocation(80, 80);
        titleLabel.setForeground(Color.GREEN);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 20));

        titleTextField.setSize(450, 30);
        titleTextField.setLocation(150, 90); // Κέντρο πάνω από τον πίνακα
        titleTextField.setForeground(Color.BLACK);
        titleTextField.setFont(new Font("Serif", Font.BOLD, 18));
        titleTextField.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα


        durationLabel.setSize(150, 40);
        durationLabel.setLocation(60, 130);
        durationLabel.setForeground(Color.GREEN);
        durationLabel.setFont(new Font("Serif", Font.BOLD, 20));

        durationTextField.setSize(450, 30);
        durationTextField.setLocation(150, 140); // Κέντρο πάνω από τον πίνακα
        durationTextField.setForeground(Color.BLACK);
        durationTextField.setFont(new Font("Serif", Font.BOLD, 18));
        durationTextField.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα


        yearLabel.setSize(150, 40);
        yearLabel.setLocation(95, 180); // Κέντρο πάνω από τον πίνακα
        yearLabel.setForeground(Color.GREEN);
        yearLabel.setFont(new Font("Serif", Font.BOLD, 20));

        yearTextField.setSize(450, 30);
        yearTextField.setLocation(150, 190); // Κέντρο πάνω από τον πίνακα
        yearTextField.setForeground(Color.BLACK);
        yearTextField.setFont(new Font("Serif", Font.BOLD, 18));
        yearTextField.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα


        composerLabel.setSize(150, 40);
        composerLabel.setLocation(60, 230);
        composerLabel.setForeground(Color.GREEN);
        composerLabel.setFont(new Font("Serif", Font.BOLD, 20));

        composerTextField.setSize(450, 30);
        composerTextField.setLocation(150, 240); // Κέντρο πάνω από τον πίνακα
        composerTextField.setForeground(Color.BLACK);
        composerTextField.setFont(new Font("Serif", Font.BOLD, 18));
        composerTextField.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα


        lyricistLabel.setSize(150, 40);
        lyricistLabel.setLocation(45, 280);
        lyricistLabel.setForeground(Color.GREEN);
        lyricistLabel.setFont(new Font("Serif", Font.BOLD, 20));

        lyricistTextField.setSize(450, 30);
        lyricistTextField.setLocation(150, 290); // Κέντρο πάνω από τον πίνακα
        lyricistTextField.setForeground(Color.BLACK);
        lyricistTextField.setFont(new Font("Serif", Font.BOLD, 18));
        lyricistTextField.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα


        filenameLabel.setSize(150, 40);
        filenameLabel.setLocation(15, 330);
        filenameLabel.setForeground(Color.GREEN);
        filenameLabel.setFont(new Font("Serif", Font.BOLD, 20));

        filenameTextField.setSize(450, 30);
        filenameTextField.setLocation(150, 340); // Κέντρο πάνω από τον πίνακα
        filenameTextField.setForeground(Color.BLACK);
        filenameTextField.setFont(new Font("Serif", Font.BOLD, 18));
        filenameTextField.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα

        urlLabel.setSize(150, 40);
        urlLabel.setLocation(65, 665);
        urlLabel.setForeground(Color.GREEN);
        urlLabel.setFont(new Font("Serif", Font.BOLD, 20));

        urlTextField.setSize(450, 30);
        urlTextField.setLocation(150, 670); // Κέντρο πάνω από τον πίνακα
        urlTextField.setForeground(Color.BLACK);
        urlTextField.setFont(new Font("Serif", Font.BOLD, 18));
        urlTextField.setBackground(Color.LIGHT_GRAY);


        participationsLabel.setSize(150, 40);
        participationsLabel.setLocation(40, 380); // Κέντρο πάνω από τον πίνακα
        participationsLabel.setForeground(Color.GREEN);
        participationsLabel.setFont(new Font("Serif", Font.BOLD, 20));

        participationsTextField.setSize(450, 30);
        participationsTextField.setLocation(150, 390); // Κέντρο πάνω από τον πίνακα
        participationsTextField.setForeground(Color.BLACK);
        participationsTextField.setFont(new Font("Serif", Font.BOLD, 18));
        participationsTextField.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα


        lyricsLabel.setSize(150, 40);
        lyricsLabel.setLocation(85, 435);
        lyricsLabel.setForeground(Color.GREEN);
        lyricsLabel.setFont(new Font("Serif", Font.BOLD, 20));

        JScrollPane scrollPane1 = new JScrollPane( lyricsArea,
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS ,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        // HORIZONTAL_SCROLLBAR_NEVER για να μην έχει οριζόντια μπάρα

        scrollPane1.setBounds(150,450, 450,200);
        lyricsArea.setCaretPosition(0);
        lyricsArea.setWrapStyleWord(true);
        lyricsArea.setLineWrap(true);
        lyricsArea.setFont(new Font("Serif", Font.BOLD, 18));
        lyricsArea.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα
        // Βάζει αποστάσεις στο κείμενο μέσα στο text area
        lyricsArea.setBorder(BorderFactory.createCompoundBorder(
                lyricsArea.getBorder(),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));

        // Υπολογισμός κεντρικής θέσης για το titleLabel
        //int frameWidth = this.getWidth();
        //int labelWidth = titleLabel.getPreferredSize().width;
        //int header = (frameWidth - labelWidth) / 2; // Υπολογισμός x για να είναι στη μέση


        // ShowButton
        saveButton.setSize(150, 60);
        saveButton.setBackground(Color.GREEN);
        saveButton.setFont(new Font("Serif", Font.BOLD, 20));
        saveButton.setLocation(675, 500);
        saveButton.addActionListener(new NewSongFrame.ButtonListener());

        // BackButton
        backButton.setSize(150, 60);
        backButton.setBackground(Color.GREEN);
        backButton.setFont(new Font("Serif", Font.BOLD, 20));
        backButton.setLocation(975, 500);
        backButton.addActionListener(new NewSongFrame.ButtonListener());

        // Δημιουργία πίνακα (JTable) με τα αποτελέσματα της αναζήτησης
        String[] columnNames = {"Album", "Καλλιτέχνης"}; // Στήλες πίνακα
        Object[][] data = {}; // Κενό αρχικό περιεχόμενο
        model = new DefaultTableModel(data, columnNames) {
            // Απενεργοποίηση επεξεργασίας από τον χρήστη για τα κελιά του πίνακα
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        jTableAlbums = new JTable(model);
        jTableAlbums.setShowGrid(true); // Εμφάνιση γραμμών πλέγματος
        jTableAlbums.setGridColor(Color.BLACK); // Μαύρες γραμμές στο πλέγμα
        jTableAlbums.setBackground(Color.LIGHT_GRAY); // Ανοιχτό γκρι χρώμα για το φόντο του πίνακα
        jTableAlbums.setFont(new Font("Serif",Font.BOLD,16));

        // Προσαρμογές στην κεφαλίδα του πίνακα
        JTableHeader tableHeader = jTableAlbums.getTableHeader();
        tableHeader.setFont(new Font("Serif", Font.BOLD, 20)); // Γραμματοσειρά κεφαλίδας
        tableHeader.setBackground(Color.GREEN); // Πράσινο χρώμα κεφαλίδας

        // Απενεργοποίηση δυνατότητας μεταβολής μεγέθους στηλών και αλλαγής θέσης στηλών
        jTableAlbums.getTableHeader().setResizingAllowed(false);
        jTableAlbums.getTableHeader().setReorderingAllowed(false);
        jTableAlbums.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(jTableAlbums); // Προσθήκη JScrollPane για να μπορεί ο πίνακας να έχει scrollbar
        scrollPane.setBounds(650, 90, 500, 305);
        scrollPane.getViewport().setBackground(Color.LIGHT_GRAY); // Φόντο του πίνακα μέσα στο JScrollPane

        // Προσθήκη καλλιτεχνών στον πίνακα με τους καλλιτέχνες
        Vector row= new Vector();
        for (int i = 0; i < MediaOperations.listOfAlbums.size(); i++) {
            row = new Vector();
            api.Album album = (api.Album) MediaOperations.listOfAlbums.get(i);
            row.add(MediaOperations.listOfAlbums.get(i).getName());
            row.add(MediaOperations.listOfAlbums.get(i).getArtist().getName());
            model.addRow(row);
        }

        for (int i = 0; i < MediaOperations.listOfArtists.size(); i++) {
            row = new Vector();
            api.Artist artist = (api.Artist) MediaOperations.listOfArtists.get(i);
            row.add("Single");
            row.add(MediaOperations.listOfArtists.get(i).getName());

            model.addRow(row);
        }


        // Panel
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        panel.add(titleLabel);
        panel.add(yearLabel);
        panel.add(participationsLabel);
        panel.add(participationsTextField);
        panel.add(saveButton);
        panel.add(backButton);
        panel.add(header);

        panel.add(titleTextField);
        panel.add(yearTextField);
        panel.add(scrollPane); // Προσθήκη του πίνακα στο panel
        panel.add(durationLabel);
        panel.add(durationTextField);
        panel.add(composerTextField);
        panel.add(composerLabel);
        panel.add(lyricistTextField);
        panel.add(lyricistLabel);
        panel.add(filenameTextField);
        panel.add(filenameLabel);
        panel.add(lyricsLabel);
        panel.add(scrollPane1);
        panel.add(urlLabel);
        panel.add(urlTextField);

        this.setContentPane(panel);
        this.setVisible(true);
    }

    class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {
            if (event.getSource() == saveButton) {
                String songTitle = titleTextField.getText().trim();
                String duration = durationTextField.getText().trim();
                String yeartxt = yearTextField.getText().trim();
                String composer = composerTextField.getText().trim();
                String lyricist = lyricistTextField.getText().trim();
                String filename = filenameTextField.getText().trim();
                //String album = albumTextField.getText().trim();
                String lyrics = lyricsArea.getText().trim();
                String url = urlTextField.getText().trim();

                try {
                    if(songTitle.isEmpty() || yeartxt.isEmpty()){
                        JOptionPane.showMessageDialog( null, "Πρέπει να συμπληρώσετε όλα τα πεδία");
                        // Θα μπορούσε να γίνει και έλεγχος του format της ημερομνηνίας γέννησης
                    } else {
                        int year = Integer.parseInt(yeartxt);
                        if(year<1000 || year>9999){
                            throw new NumberFormatException();
                        }
                        int row = jTableAlbums.getSelectedRow();
                        if(row==-1){
                            JOptionPane.showMessageDialog( null, "Πρέπει να επιλέξετε Album!");
                        } else {
                            String albumName = (String)model.getValueAt(row,0);
                            String artistName = (String)model.getValueAt(row,1);
                            api.Search search;
                            // Αναζήτηση του καλλιτέχνη και του album με βάση το όνομά του
                            if(albumName.equals("Single")){
                                album = null;
                            } else {
                                search = new api.Search(2, albumName);
                                album = (api.Album) search.doSearch().get(0);
                            }
                            search = new api.Search(3, artistName);
                            artist = (api.Artist) search.doSearch().get(0);

                            api.Song song = new api.Song(songTitle, lyrics, year, duration, artist, composer, lyricist, filename, album);
                            if(!url.isEmpty()){
                                song.setUrl(url);
                            }
                            // Πιθανά ονόματα τραγουδιστών που συμμετέχουν, χωρισμένα με κόμα
                            String namestxt = participationsTextField.getText().trim();
                            String []names = namestxt.split(",");
                            for(int i=0;i<names.length;i++){
                                song.addParticipant(names[i].trim());
                            }
                            MediaOperations.listOfSongs.add(song);
                            artist.addSong(song);
                            if(!albumName.equals("Single")) {
                                album.addSong(song);
                            }
                            JOptionPane.showMessageDialog(null, "Το τραγούδι καταχωρήθηκε");
                            titleTextField.setText("");
                            yearTextField.setText("");
                            durationTextField.setText("");
                            composerTextField.setText("");
                            lyricistTextField.setText("");
                            filenameTextField.setText("");
                            lyricsArea.setText("");
                            jTableAlbums.clearSelection();
                            participationsTextField.setText("");
                            urlTextField.setText("");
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
