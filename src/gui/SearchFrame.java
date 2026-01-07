package gui;

import api.MediaOperations;
import api.UserOperations;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Vector;

/**
 * Frame για την αναζήτηση τραγουδιών, άλμπουμ και καλλιτεχνών
 */
public class SearchFrame extends JFrame {

    // Δημιουργία των βασικών στοιχείων του GUI
    private JPanel panel = new JPanel(); // Το βασικό panel του frame
    private JRadioButton radioButton1 = new JRadioButton("Τραγούδια"); // Επιλογή για αναζήτηση τραγουδιών
    private JRadioButton radioButton2 = new JRadioButton("Άλμπουμ"); // Επιλογή για αναζήτηση άλμπουμ
    private JRadioButton radioButton3 = new JRadioButton("Καλλιτέχνες"); // Επιλογή για αναζήτηση καλλιτεχνών
    private ButtonGroup group = new ButtonGroup(); // Ομαδοποίηση των RadioButtons ώστε να επιλέγεται μόνο ένα
    private JLabel label = new JLabel("Εισάγετε κείμενο:"); // Ετικέτα για το πεδίο εισαγωγής κειμένου
    private JLabel searchLabel= new JLabel("Επιλογή αναζήτησης:"); //Ετικέτα για επιλογή αναζήτησης
    private JTextField textField = new JTextField(""); // Πεδίο για την εισαγωγή κειμένου αναζήτησης
    private JButton button = new JButton("Αναζήτηση"); // Κουμπί για την εκτέλεση της αναζήτησης
    private JButton exitButton = new JButton("Πίσω"); // Κουμπί για επιστροφή (έξοδο από το frame)
    private JButton showButton = new JButton("Προβολή"); // Κουμπί για προβολή της επιλεγμένης γραμμής στον πίνακα
    private JButton favButton = new JButton("Αγαπημένα"); // (Δεν χρησιμοποιείται στον κώδικα)
    private JTable jTableResults; // Πίνακας για εμφάνιση των αποτελεσμάτων αναζήτησης
    private DefaultTableModel model; // Μοντέλο για διαχείριση δεδομένων στον πίνακα
    private JButton delButton = new JButton("Διαγραφή");
    private JButton newSongButton = new JButton("Νέο τραγούδι");
    private JButton newAlbumButton = new JButton("Νέο άλμπουμ");
    private JButton newArtistButton = new JButton("Νέος καλλιτέχνης");

    /**
     * Κατασκευαστής του SearchFrame
     */
    public SearchFrame() {
        // Καθορισμός τίτλου και βασικών ιδιοτήτων παραθύρου
        this.setTitle("MyMusic-Search");
        this.setSize(800, 650); // Μέγεθος παραθύρου
        this.setDefaultCloseOperation(EXIT_ON_CLOSE); // Τερματισμός της εφαρμογής όταν κλείσει το παράθυρο
        this.setResizable(false); // Δεν επιτρέπεται αλλαγή μεγέθους

        // Τοποθέτηση του παραθύρου στο κέντρο της οθόνης
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int centerX = (int) ((screenSize.getWidth() - this.getWidth()) / 2);
        int centerY = (int) ((screenSize.getHeight() - this.getHeight()) / 2);
        this.setLocation(centerX, centerY);

        // Ρύθμιση των RadioButtons και προσθήκη τους στο group (ώστε να είναι αμοιβαία αποκλειόμενα)
        radioButton1.setLocation(40, 80);
        radioButton1.setSize(170, 30);
        radioButton1.setSelected(true); // Προεπιλεγμένο το radioButton1 (Τραγούδια)
        radioButton2.setLocation(40, 110);
        radioButton2.setSize(170, 30);
        radioButton3.setLocation(40, 140);
        radioButton3.setSize(170, 30);
        radioButton1.setBackground(Color.LIGHT_GRAY);
        radioButton2.setBackground(Color.LIGHT_GRAY);
        radioButton3.setBackground(Color.LIGHT_GRAY);
        radioButton1.setBackground(Color.GREEN);
        radioButton1.setForeground(Color.BLACK);
        radioButton1.setFont(new Font("Serif", Font.BOLD, 20));
        radioButton2.setBackground(Color.GREEN);
        radioButton2.setForeground(Color.BLACK);
        radioButton2.setFont(new Font("Serif", Font.BOLD, 20));
        radioButton3.setBackground(Color.GREEN);
        radioButton3.setForeground(Color.BLACK);
        radioButton3.setFont(new Font("Serif", Font.BOLD, 20));
        group.add(radioButton1);
        group.add(radioButton2);
        group.add(radioButton3);

        //Ετικέτα για επιλογή αναζήτησης
        searchLabel.setLocation(40,50);
        searchLabel.setSize(190, 30);
        searchLabel.setForeground(Color.GREEN); // Πράσινο χρώμα για την ετικέτα
        searchLabel.setFont(new Font("Serif", Font.BOLD, 18));

        //Ετικέτα και πεδίο κειμένου για την αναζήτηση
        label.setLocation(260, 50);
        label.setSize(180, 30);
        label.setForeground(Color.GREEN); // Πράσινο χρώμα για την ετικέτα
        label.setFont(new Font("Serif", Font.BOLD, 20));

        //TextField
        textField.setLocation(260, 80);
        textField.setSize(475, 30); // Μέγεθος του πεδίου κειμένου
        textField.setBackground(Color.LIGHT_GRAY);
        textField.setFont(new Font("Serif",Font.BOLD,20));

        // Κουμπί αναζήτησης
        button.setLocation(585, 110);
        button.setSize(150, 40);
        button.setBackground(Color.GREEN);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Serif", Font.BOLD, 20));
        button.addActionListener(new ButtonListener()); // Σύνδεση κουμπιού με τον ActionListener

        // Κουμπί αγαπημένων
        favButton.setLocation(40, 220);
        favButton.setSize(170, 70);
        favButton.setBackground(Color.GREEN);
        favButton.setForeground(Color.BLACK);
        favButton.setFont(new Font("Serif", Font.BOLD, 20));
        favButton.addActionListener(new ButtonListener()); // Σύνδεση κουμπιού με τον ActionListener

        // Κουμπί προβολής
        showButton.setLocation(40, 330);
        showButton.setSize(170, 70);
        showButton.setBackground(Color.GREEN);
        showButton.setForeground(Color.BLACK);
        showButton.setFont(new Font("Serif", Font.BOLD, 20));
        showButton.addActionListener(new ButtonListener()); // Σύνδεση κουμπιού με τον ActionListener

        // Κουμπί πίσω (έξοδος)
        exitButton.setLocation(40, 440);
        exitButton.setSize(170, 70);
        exitButton.setBackground(Color.GREEN);
        exitButton.setForeground(Color.BLACK);
        exitButton.setFont(new Font("Serif", Font.BOLD, 20));
        exitButton.addActionListener(new ButtonListener()); // Σύνδεση κουμπιού με τον ActionListener



        // Κουμπί διαγραφής
        delButton.setLocation(40, 540);
        delButton.setSize(150, 50);
        delButton.setBackground(Color.GREEN);
        delButton.setForeground(Color.BLACK);
        delButton.setFont(new Font("Serif", Font.BOLD, 20));
        delButton.addActionListener(new ButtonListener()); // Σύνδεση κουμπιού με τον ActionListener

        // Κουμπί νέου τραγουδιού
        newSongButton.setLocation(210, 540);
        newSongButton.setSize(150, 50);
        newSongButton.setBackground(Color.GREEN);
        newSongButton.setForeground(Color.BLACK);
        newSongButton.setFont(new Font("Serif", Font.BOLD, 20));
        newSongButton.addActionListener(new ButtonListener()); // Σύνδεση κουμπιού με τον ActionListener

        // Κουμπί νέου άλμπουμ
        newAlbumButton.setLocation(380, 540);
        newAlbumButton.setSize(150, 50);
        newAlbumButton.setBackground(Color.GREEN);
        newAlbumButton.setForeground(Color.BLACK);
        newAlbumButton.setFont(new Font("Serif", Font.BOLD, 20));
        newAlbumButton.addActionListener(new ButtonListener()); // Σύνδεση κουμπιού με τον ActionListener

        // Κουμπί νέου καλλιτέχνη
        newArtistButton.setLocation(550, 540);
        newArtistButton.setSize(185, 50);
        newArtistButton.setBackground(Color.GREEN);
        newArtistButton.setForeground(Color.BLACK);
        newArtistButton.setFont(new Font("Serif", Font.BOLD, 20));
        newArtistButton.addActionListener(new ButtonListener()); // Σύνδεση κουμπιού με τον ActionListener



        // Τα κουμπάκια διαγραφής και εισαγωγής είναι ορατά μόνο για τον admin
        if(!MainFrame.user.isAdmin()){
            delButton.setVisible(false);
            newSongButton.setVisible(false);
            newAlbumButton.setVisible(false);
            newArtistButton.setVisible(false);
        }


        // Δημιουργία πίνακα (JTable) με τα αποτελέσματα της αναζήτησης
        String[] columnNames = {"Αποτελέσματα"}; // Στήλες πίνακα (μόνο μία στήλη για την ονομασία)
        Object[][] data = {}; // Κενό αρχικό περιεχόμενο
        model = new DefaultTableModel(data, columnNames) {
            // Απενεργοποίηση επεξεργασίας από τον χρήστη για τα κελιά του πίνακα
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        jTableResults = new JTable(model);
        jTableResults.setShowGrid(true); // Εμφάνιση γραμμών πλέγματος
        jTableResults.setGridColor(Color.BLACK); // Μαύρες γραμμές στο πλέγμα
        jTableResults.setBackground(Color.LIGHT_GRAY); // Ανοιχτό γκρι χρώμα για το φόντο του πίνακα
        jTableResults.setFont(new Font("Serif",Font.BOLD,16));

        // Προσαρμογές στην κεφαλίδα του πίνακα
        JTableHeader tableHeader = jTableResults.getTableHeader();
        tableHeader.setFont(new Font("Serif", Font.BOLD, 20)); // Γραμματοσειρά κεφαλίδας
        tableHeader.setBackground(Color.GREEN); // Πράσινο χρώμα κεφαλίδας

        // Απενεργοποίηση δυνατότητας μεταβολής μεγέθους στηλών και αλλαγής θέσης στηλών
        jTableResults.getTableHeader().setResizingAllowed(false);
        jTableResults.getTableHeader().setReorderingAllowed(false);
        jTableResults.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(jTableResults); // Προσθήκη JScrollPane για να μπορεί ο πίνακας να έχει scrollbar
        scrollPane.setBounds(260, 190, 475, 320);
        scrollPane.getViewport().setBackground(Color.LIGHT_GRAY); // Φόντο του πίνακα μέσα στο JScrollPane

        // Ρυθμίσεις Panel
        panel.setBackground(Color.DARK_GRAY); // Σκούρο γκρι χρώμα για το φόντο του panel
        panel.setLayout(null); // Χρήση απόλυτης διάταξης (null layout) για να τοποθετήσουμε χειροκίνητα τα components
        panel.add(radioButton1);
        panel.add(radioButton2);
        panel.add(radioButton3);
        panel.add(label);
        panel.add(textField);
        panel.add(button);
        panel.add(exitButton);
        panel.add(scrollPane); // Προσθήκη του πίνακα στο panel
        panel.add(showButton);
        panel.add(favButton);
        panel.add(searchLabel);
        panel.add(delButton);
        panel.add(newSongButton);
        panel.add(newAlbumButton);
        panel.add(newArtistButton);
        this.setContentPane(panel);
        this.setVisible(true);
    }

    // Μέθοδος διαγραφής τραγουδιού
    private void deleteSong(api.Song song){
        // Αφαιρούμε το τραγούδι από τον καλλιτέχνη
        song.getArtist().removeSong(song);
        // Αφαιρούμε το τραγούδι από το album
        song.getAlbum().removeSong(song);
        // Διαγράφουμε το τραγούδι από τη λίστα τραγουδιών
        MediaOperations.listOfSongs.remove(song);
        // Αφαίρεση από τα αγαπημένα των χρηστών
        for(api.User user:UserOperations.listOfUsers){
            user.removeFavouriteSong(song);
        }

        MediaOperations.storeMedia(MediaOperations.listOfArtists, MediaOperations.MEDIA_FILE);
    }

    // Μέθοδος διαγραφής αλμπουμ
    private void deleteAlbum(api.Album album){
        // Αφαιρούμε το album από τον καλλιτέχνη
        album.getArtist().removeAlbum(album);
        // Αφαιρούμε τα τραγούδια του album
        System.out.println(album.getSongs().size());
        ArrayList<api.Song> list = album.getSongs();
        int n = list.size();
        for(int i=0;i<n;i++){
            deleteSong(list.get(0));
        }
        // Διαγράφουμε το album από τη λίστα των albums
        MediaOperations.listOfAlbums.remove(album);
        // Αφαίρεση από τα αγαπημένα των χρηστών
        for(api.User user:UserOperations.listOfUsers){
            user.removeFavouriteAlbum(album);
        }
        MediaOperations.storeMedia(MediaOperations.listOfArtists, MediaOperations.MEDIA_FILE);

    }

    // Μέθοδος διαγραφής αλμπουμ
    private void deleteArtist(api.Artist artist){

        // Αφαιρούμε τα albums του καλλιτέχνη
        ArrayList<api.Album> list = artist.getAlbums();
        int n = list.size();
        for(int i=0;i<n;i++){
            deleteAlbum(list.get(0));
        }
        // Διαγράφουμε τον καλλιτέχνη από τη λίστα των καλλιτεχνών
        MediaOperations.listOfArtists.remove(artist);
        // Αφαίρεση από τα αγαπημένα των χρηστών
        for(api.User user:UserOperations.listOfUsers){
            user.removeFavouriteArtist(artist);
        }
        MediaOperations.storeMedia(MediaOperations.listOfArtists, MediaOperations.MEDIA_FILE);
        //SongOperations.storeListOfSongs(SongOperations.listOfSongs, SongOperations.SONGS_FILE);
    }

    // Κλάση που υλοποιεί τον ActionListener για τα κουμπιά
    class ButtonListener implements ActionListener {
        private static int type = 1;
        @Override
        public void actionPerformed(ActionEvent event) {
            // Αν πατηθεί το κουμπί αναζήτησης
            if (event.getSource() == button) {
                String text = textField.getText(); // Λήψη του κειμένου που εισήγαγε ο χρήστης
                int n = model.getRowCount(); // Αφαίρεση των προηγούμενων αποτελεσμάτων από τον πίνακα
                for (int i = 0; i < n; i++)
                    model.removeRow(0);

                // Έλεγχος ποιο RadioButton είναι επιλεγμένο και αντίστοιχη αναζήτηση
                if (radioButton1.isSelected()) {
                    type = 1;
                    // Αναζήτηση τραγουδιών
                    api.Search search = new api.Search(1, text);
                    ArrayList<Object> list = search.doSearch();
                    for (int i = 0; i < list.size(); i++) {
                        Vector row = new Vector();
                        api.Song song = (api.Song) list.get(i);
                        if(MainFrame.user.checkFavouriteSong(song)) {
                            row.add(song.getTitle() + " ❤");
                        }else {
                            row.add(song.getTitle());
                        }
                        model.addRow(row);
                    }
                } else if (radioButton2.isSelected()) {
                    type = 2;
                    // Αναζήτηση άλμπουμ
                    api.Search search = new api.Search(2, text);
                    ArrayList<Object> list = search.doSearch();
                    for (int i = 0; i < list.size(); i++) {
                        Vector row = new Vector();
                        api.Album album = (api.Album) list.get(i);
                        if(MainFrame.user.checkFavouriteAlbum(album)) {
                            row.add(album.getName()+" ❤");
                        } else {
                            row.add(album.getName());
                        }
                        model.addRow(row);
                    }
                } else {
                    type = 3;
                    // Αναζήτηση καλλιτεχνών
                    api.Search search = new api.Search(3, text);
                    ArrayList<Object> list = search.doSearch();
                    for (int i = 0; i < list.size(); i++) {
                        Vector row = new Vector();
                        api.Artist artist = (api.Artist) list.get(i);
                        if(MainFrame.user.checkFavouriteArtist(artist)) {
                            row.add(artist.getName()+" ❤");
                        } else {
                            row.add(artist.getName());
                        }
                        model.addRow(row);
                    }
                }
            } else if (event.getSource() == exitButton) {
                // Αν πατηθεί το κουμπί πίσω, κλείνει το παράθυρο και επιστρέφει στο αρχικό frame
                dispose();
                HomeFrame hf = new HomeFrame(); // Δημιουργία του HomeFrame
            } else if (event.getSource() == showButton) {
                // Αν πατηθεί το κουμπί προβολής
                int selectedRow = jTableResults.getSelectedRow(); // Λήψη της επιλεγμένης γραμμής στον πίνακα
                if (selectedRow == -1) {
                    // Εμφάνιση μηνύματος αν δεν έχει επιλεγεί καμία γραμμή
                    JOptionPane.showMessageDialog(null, "Πρέπει να επιλέξετε μία γραμμή του πίνακα");
                } else {
                    if (type==1){
                        String songTitle = (String) model.getValueAt(selectedRow, 0);
                        if(songTitle.charAt(songTitle.length()-1) == '❤'){
                            songTitle = songTitle.substring(0, songTitle.length()-2);
                        }

                        ShowSongFrame shf = new ShowSongFrame(songTitle,  null, null, SearchFrame.this );

                        dispose();
                    } else if (type==2) {
                        String albumName = (String) model.getValueAt(selectedRow, 0);
                        if(albumName.charAt(albumName.length()-1) == '❤'){
                            albumName = albumName.substring(0, albumName.length()-2);
                        }
                        ShowAlbumFrame salf = new ShowAlbumFrame(albumName, null, SearchFrame.this);
                        //System.out.println(albumName);
                        dispose();
                    }else if (type==3){
                        String artistName = (String) model.getValueAt(selectedRow, 0);
                        if(artistName.charAt(artistName.length()-1) == '❤'){
                            artistName = artistName.substring(0, artistName.length()-2);
                        }
                        ShowArtistFrame sf = new ShowArtistFrame(artistName, SearchFrame.this);

                        dispose();
                    }
                }
            } else if (event.getSource() == favButton) {
                // Αν πατηθεί το κουμπί προβολής
                int selectedRow = jTableResults.getSelectedRow(); // Λήψη της επιλεγμένης γραμμής στον πίνακα

                if (selectedRow == -1) {
                    // Εμφάνιση μηνύματος αν δεν έχει επιλεγεί καμία γραμμή
                    JOptionPane.showMessageDialog(null, "Πρέπει να επιλέξετε μία γραμμή του πίνακα");
                } else {
                    // Δράση όταν έχει επιλεγεί γραμμή (δεν υπάρχει υλοποίηση)
                    String str = (String)model.getDataVector().get(selectedRow).get(0);

                    if (type == 1) {

                        if(str.charAt(str.length()-1) == '❤'){
                            // Αφαίρεση από τα αγαπημένα τραγούδια
                            str = str.substring(0, str.length()-2);
                            api.Search search = new api.Search(1, str);
                            ArrayList<Object> listOfObjects = search.doSearch();
                            api.Song song = null;
                            for(Object object: listOfObjects){
                                if(((api.Song)object).getTitle().equals(str)){
                                    song = (api.Song)object;
                                }
                            }

                            MainFrame.user.removeFavouriteSong(song);
                            model.removeRow(selectedRow);
                            model.insertRow(selectedRow, new Object[] { song.getTitle()});
                        } else {
                            // Προσθήκη στα αγαπημένα
                            api.Search search = new api.Search(1, str);
                            ArrayList<Object> listOfObjects = search.doSearch();
                            api.Song song = null;
                            for(Object object: listOfObjects){
                                if(((api.Song)object).getTitle().equals(str)){
                                    song = (api.Song)object;
                                }
                            }

                            MainFrame.user.addFavouriteSong(song);
                            model.removeRow(selectedRow);
                            model.insertRow(selectedRow, new Object[] { song.getTitle()+" ❤" });
                        }
                        UserOperations.storeListOfUsers(UserOperations.listOfUsers, UserOperations.USER_FILE);

                    } else if (type == 2) {
                        if(str.charAt(str.length()-1) == '❤'){
                            // Αφαίρεση από τα αγαπημένα albums
                            str = str.substring(0, str.length()-2);
                            api.Search search = new api.Search(2, str);
                            ArrayList<Object> listOfObjects = search.doSearch();
                            api.Album album = null;
                            for(Object object: listOfObjects){
                                if(((api.Album)object).getName().equals(str)){
                                    album = (api.Album)object;
                                }
                            }

                            MainFrame.user.removeFavouriteAlbum(album);
                            model.removeRow(selectedRow);
                            model.insertRow(selectedRow, new Object[] { album.getName()});
                        } else {
                            // Προσθήκη στα αγαπημένα
                            api.Search search = new api.Search(2, str);
                            ArrayList<Object> listOfObjects = search.doSearch();
                            api.Album album = null;
                            for(Object object: listOfObjects){
                                if(((api.Album)object).getName().equals(str)){
                                    album = (api.Album)object;
                                }
                            }

                            MainFrame.user.addFavouriteAlbum(album);
                            model.removeRow(selectedRow);
                            model.insertRow(selectedRow, new Object[] { album.getName()+" ❤" });
                        }
                        UserOperations.storeListOfUsers(UserOperations.listOfUsers, UserOperations.USER_FILE);

                    } else {
                        if(str.charAt(str.length()-1) == '❤'){
                            // Αφαίρεση από τους αγαπημένους καλλιτέχνες
                            str = str.substring(0, str.length()-2);
                            api.Search search = new api.Search(3, str);
                            api.Artist artist = (api.Artist) search.doSearch().get(0);
                            MainFrame.user.removeFavouriteArtist(artist);
                            model.removeRow(selectedRow);
                            model.insertRow(selectedRow, new Object[] { artist.getName()});
                        } else {
                            // Προσθήκη στα αγαπημένα
                            api.Search search = new api.Search(3, str);
                            api.Artist artist = (api.Artist) search.doSearch().get(0);
                            MainFrame.user.addFavouriteArtist(artist);
                            model.removeRow(selectedRow);
                            model.insertRow(selectedRow, new Object[] { artist.getName()+" ❤" });
                        }
                        UserOperations.storeListOfUsers(UserOperations.listOfUsers, UserOperations.USER_FILE);
                    }
                }
            } else if (event.getSource() == delButton) {
                // Αν πατηθεί το κουμπί διαγραφής
                int selectedRow = jTableResults.getSelectedRow(); // Λήψη της επιλεγμένης γραμμής στον πίνακα

                if (selectedRow == -1) {
                    // Εμφάνιση μηνύματος αν δεν έχει επιλεγεί καμία γραμμή
                    JOptionPane.showMessageDialog(null, "Πρέπει να επιλέξετε μία γραμμή του πίνακα");
                } else {
                    // Δράση όταν έχει επιλεγεί γραμμή (δεν υπάρχει υλοποίηση)
                    String str = (String)model.getDataVector().get(selectedRow).get(0);
                    int answer = JOptionPane.showConfirmDialog(null, "Είσαστε σίγουρος ότι θέλετε να κάνετε τη διαγραφή;");
                    if(answer == 0)
                        if (type == 1) { // Διαγραφή τραγουδιού
                            // Αν είναι αγαπημένο τραγούδι
                            if(str.charAt(str.length()-1) == '❤'){
                                // Αφαιρούμε το σύμβολο της καρδούλας
                                str = str.substring(0, str.length()-2);
                            }
                            // Αναζητούμε το τραγούδι
                            api.Search search = new api.Search(1, str);
                            ArrayList<Object> listOfObjects = search.doSearch();
                            api.Song song = null;
                            for(Object object: listOfObjects){
                                if(((api.Song)object).getTitle().equals(str)){
                                    song = (api.Song)object;
                                }
                            }
                            model.removeRow(selectedRow);
                            // Οριστική διαγραφή του τραγουδιού
                            deleteSong(song);

                        } else if (type == 2) { // Διαγραφή Album
                            // Αν είναι αγαπημένο αλμπουμ
                            if(str.charAt(str.length()-1) == '❤'){
                                // Αφαιρούμε το σύμβολο της καρδούλας
                                str = str.substring(0, str.length()-2);
                            }
                            // Αναζητούμε το αλμπουμ
                            api.Search search = new api.Search(2, str);
                            ArrayList<Object> listOfObjects = search.doSearch();
                            api.Album album = null;
                            for(Object object: listOfObjects){
                                if(((api.Album)object).getName().equals(str)){
                                    album = (api.Album)object;
                                }
                            }
                            model.removeRow(selectedRow);
                            // Οριστική διαγραφή του αλμπουμ
                            deleteAlbum(album);

                        } else { // Διαγραφή καλλιτέχνη
                            // Αν είναι αγαπημένος καλλιτέχνης
                            if(str.charAt(str.length()-1) == '❤'){
                                // Αφαιρούμε το σύμβολο της καρδούλας
                                str = str.substring(0, str.length()-2);
                            }
                            // Αναζητούμε τον καλλιτέχνη
                            api.Search search = new api.Search(3, str);
                            ArrayList<Object> listOfObjects = search.doSearch();
                            api.Artist artist = null;
                            for(Object object: listOfObjects){
                                if(((api.Artist)object).getName().equals(str)){
                                    artist = (api.Artist)object;
                                }
                            }
                            model.removeRow(selectedRow);
                            // Οριστική διαγραφή του αλμπουμ
                            deleteArtist(artist);
                        }
                }
            } else if (event.getSource() == newArtistButton) {
                NewArtistFrame naf = new NewArtistFrame(SearchFrame.this);
                dispose();
            } else if (event.getSource() == newAlbumButton) {
                NewAlbumFrame naf = new NewAlbumFrame(SearchFrame.this);
                dispose();
            } else if (event.getSource() == newSongButton) {
                NewSongFrame nsf = new NewSongFrame(SearchFrame.this);
                dispose();
            }
        }
    }

}
