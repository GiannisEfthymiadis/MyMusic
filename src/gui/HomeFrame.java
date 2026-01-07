package gui;

import api.UserOperations;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;


/**
 * Frame για την αρχική σελίδα του MyMusic
 */
public class HomeFrame extends JFrame {
    private String FILENAME = MainFrame.user.getName()+"_Αγαπημένα.txt";
    public String infoString = "";
    private JPanel panel = new JPanel();
    private JButton searchButton = new JButton("Αναζήτηση");
    private JButton showButton = new JButton("Προβολή");
    private JButton rankingButton = new JButton("Αξιολόγηση");
    private JButton disconnectButton = new JButton("Αποσύνδεση");
    private JButton favButton= new JButton("Αφαίρεση Αγαπημένου");
    private JTable jTableFavorites;
    private JLabel favoritesLabel = new JLabel();
    private JLabel nameLabel=new JLabel();
    private DefaultTableModel model;
    private JButton rankingsButton = new JButton("Αξιολογήσεις χρηστών");
    private JButton exportButton= new JButton("Εξαγωγή");
    /**
     * Κατασκευαστής του HomeFrame
     */
    public HomeFrame() {
        // Size
        this.setTitle("MyMusic-Home");
        this.setSize(800, 600); // Αυξήσαμε τις διαστάσεις του frame
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);

        // Τοποθετεί το παράθυρο στο κέντρο της οθόνης
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int centerX = (int) ((screenSize.getWidth() - this.getWidth()) / 2);
        int centerY = (int) ((screenSize.getHeight() - this.getHeight()) / 2);
        this.setLocation(centerX, centerY);

        // ActionListeners
        searchButton.addActionListener(new HomeFrame.ButtonListener());
        showButton.addActionListener(new HomeFrame.ButtonListener());
        rankingButton.addActionListener(new HomeFrame.ButtonListener());
        disconnectButton.addActionListener(new HomeFrame.ButtonListener());
        favButton.addActionListener(new HomeFrame.ButtonListener());
        rankingsButton.addActionListener(new HomeFrame.ButtonListener());

        //Label-Όνομα χρήστη
        nameLabel.setSize(550, 40);
        nameLabel.setLocation(20, 30); // Κέντρο πάνω από τον πίνακα
        nameLabel.setForeground(Color.GREEN);
        nameLabel.setFont(new Font("Serif", Font.BOLD, 26));
        nameLabel.setText(UserOperations.loginUser.getName());

        // FavoritesLabel- "Αγαπημένα"
        favoritesLabel.setSize(550, 40);
        favoritesLabel.setLocation(400, 60); // Κέντρο πάνω από τον πίνακα
        favoritesLabel.setForeground(Color.GREEN);
        favoritesLabel.setFont(new Font("Serif", Font.BOLD, 30));
        favoritesLabel.setText("Αγαπημένα");

        // SearchButton
        searchButton.setSize(150, 60);
        searchButton.setBackground(Color.GREEN);
        searchButton.setFont(new Font("Serif", Font.BOLD, 20));
        searchButton.setLocation(20, 100);

        // ShowButton
        showButton.setSize(150, 60);
        showButton.setBackground(Color.GREEN);
        showButton.setFont(new Font("Serif", Font.BOLD, 20));
        showButton.setLocation(20, 200);

        // RankingButton
        rankingButton.setSize(150, 60);
        rankingButton.setBackground(Color.GREEN);
        rankingButton.setFont(new Font("Serif", Font.BOLD, 20));
        rankingButton.setLocation(20, 300);

        // TotalRankingsButton
        rankingsButton.setSize(250, 60);
        rankingsButton.setBackground(Color.GREEN);
        rankingsButton.setFont(new Font("Serif", Font.BOLD, 20));
        rankingsButton.setLocation(500, 480);

        // ExportButton
        exportButton.setSize(150, 60);
        exportButton.setBackground(Color.GREEN);
        exportButton.setFont(new Font("Serif", Font.BOLD, 20));
        exportButton.setLocation(20, 480);
        exportButton.addActionListener(new ButtonListener());

        if(!MainFrame.user.isAdmin()){
            rankingsButton.setText("Οι αξιολογήσεις μου");

        }

        // DisconnectButton
        disconnectButton.setSize(150, 60);
        disconnectButton.setBackground(Color.GREEN);
        disconnectButton.setFont(new Font("Serif", Font.BOLD, 20));
        disconnectButton.setLocation(20, 400);

        // FavButton
        favButton.setSize(250, 60);
        favButton.setBackground(Color.GREEN);
        favButton.setFont(new Font("Serif", Font.BOLD, 20));
        favButton.setLocation(200, 480);

        // Table
        String[] columnNames = {"Τραγούδια", "Άλμπουμ", "Καλλιτέχνες"};
        Object[][] data = {}; // Κενό περιεχόμενο για αρχή
        model = new DefaultTableModel(data, columnNames) {
            // Απενεργοποίηση επεξεργασίας από τον χρήστη
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        jTableFavorites = new JTable(model);
        jTableFavorites.setShowGrid(true); // Εμφάνιση γραμμών
        jTableFavorites.setGridColor(Color.BLACK); // Χρώμα γραμμών
        jTableFavorites.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα
        jTableFavorites.setCellSelectionEnabled(true);
        jTableFavorites.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        jTableFavorites.setFont(new Font("Serif",Font.BOLD,14));


        // Ρυθμίσεις JTableHeader
        JTableHeader tableHeader = jTableFavorites.getTableHeader();
        tableHeader.setFont(new Font("Serif", Font.BOLD, 20));
        tableHeader.setBackground(Color.GREEN); // Χρώμα φόντου κεφαλίδας

        // Απενεργοποίηση μεταβολής μεγέθους στηλών και γραμμών
        jTableFavorites.getTableHeader().setResizingAllowed(false);
        jTableFavorites.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(jTableFavorites);
        scrollPane.setBounds(200, 100, 550, 360);
        scrollPane.getViewport().setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα

       fillTable();

        // Panel
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        panel.add(this.searchButton);
        panel.add(this.showButton);
        panel.add(this.favButton);
        panel.add(this.rankingButton);
        panel.add(this.disconnectButton);
        panel.add(favoritesLabel);
        panel.add(nameLabel);
        panel.add(scrollPane);
        panel.add(rankingsButton);
        panel.add(exportButton);
        this.setContentPane(panel);
        this.setVisible(true);
    }

    private void fillTable(){

        int maxRows = MainFrame.user.getFavourites().getFavouriteSongs().size();
        if(MainFrame.user.getFavourites().getFavouriteAlbums().size() > maxRows){
            maxRows = MainFrame.user.getFavourites().getFavouriteAlbums().size();
        }
        if(MainFrame.user.getFavourites().getFavouriteArtists().size() > maxRows){
            maxRows = MainFrame.user.getFavourites().getFavouriteArtists().size();
        }
        for(int i=0;i<maxRows;i++) {
            model.addRow(new Object[]{"", "", ""});
        }

        // Προσθήκη τίτλων των αγαπημένων τραγουδιών
        infoString += "Αγαπημένα τραγούδια:\n";
        for(int i=0;i<MainFrame.user.getFavourites().getFavouriteSongs().size();i++){
            String title = MainFrame.user.getFavourites().getFavouriteSongs().get(i).getTitle();
            model.setValueAt(title, i,0);
            infoString += (i+1) + ". " + title + "\n";
        }
        // Προσθήκη τίτλων των αγαπημένων albums
        infoString += "\nΑγαπημένα Albums:\n";
        for(int i=0;i<MainFrame.user.getFavourites().getFavouriteAlbums().size();i++){
            String name = MainFrame.user.getFavourites().getFavouriteAlbums().get(i).getName();
            model.setValueAt(name, i,1);
            infoString += (i+1) + ". " + name + "\n";
        }
        // Προσθήκη τίτλων των αγαπημένων καλλιτεχνών
        infoString += "\nΑγαπημένοι καλλιτέχνες:\n";
        for(int i=0;i<MainFrame.user.getFavourites().getFavouriteArtists().size();i++){
            String name = MainFrame.user.getFavourites().getFavouriteArtists().get(i).getName();
            model.setValueAt(name, i,2);
            infoString += (i+1) + ". " + name + "\n";
        }
    }

    private void emptyTable(){
        int n = model.getRowCount();
        for(int i=0;i<n;i++) {
            model.removeRow(0);
        }
    }

    // Μέθοδος για την εξαγωγή των πληροφοριών σε αρχείο
    private void exportToFile(String filename, String info) throws IOException {
        FileWriter fw = new FileWriter(filename, false);
        BufferedWriter writer = new BufferedWriter(fw);
        writer.write(info);
        writer.close();
        fw.close();
    }

    /**
     * Buttonlistener για τα κουμπάκια του frame
     */
    class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {
            // Αν πατηθεί το κουμπί "Αναζήτηση"
            if (event.getSource() == searchButton) {
                SearchFrame sf = new SearchFrame();
                dispose();
            } else if (event.getSource() == showButton) {

                int row = jTableFavorites.getSelectedRow();
                int column = jTableFavorites.getSelectedColumn();
                if(row == -1){
                    JOptionPane.showMessageDialog(null, "Πρέπει να επιλέξετε μία καταχώρηση του πίνακα");
                } else {
                    String str = (String) model.getValueAt(row, column);
                    if (str.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Πρέπει να επιλέξετε μία καταχώρηση του πίνακα");
                    } else {
                        // Αν πατηθεί το κουμπί "Προβολή"
                        if (column+1==1){
                            ShowSongFrame shf = new ShowSongFrame(str, null, null, HomeFrame.this);
                            HomeFrame.this.setVisible(false);
                        } else if (column+1==2) {
                            ShowAlbumFrame salf = new ShowAlbumFrame(str, null, HomeFrame.this);
                            HomeFrame.this.setVisible(false);
                        }else{
                            ShowArtistFrame sarf=new ShowArtistFrame(str, HomeFrame.this);
                            HomeFrame.this.setVisible(false);
                        }

                    }
                }

            } else if (event.getSource() == rankingButton) {
                int row = jTableFavorites.getSelectedRow();
                int column = jTableFavorites.getSelectedColumn();
                if(row == -1){
                    JOptionPane.showMessageDialog(null, "Πρέπει να επιλέξετε μία καταχώρηση του πίνακα");
                } else {
                    String str = (String)model.getValueAt(row, column);
                    if(str.isEmpty()){
                        JOptionPane.showMessageDialog(null, "Πρέπει να επιλέξετε μία καταχώρηση του πίνακα");
                    } else {
                        if (column == 0) {
                            // Αξιολόγηση τραγουδιού
                            api.Search search = new api.Search(1, str);
                            api.Song song = (api.Song) search.doSearch().get(0);
                            RankingFrame rf = new RankingFrame(song, HomeFrame.this);
                        } else if (column == 1) {
                            // Αξιολόγηση album
                            api.Search search = new api.Search(2, str);
                            api.Album album = (api.Album) search.doSearch().get(0);
                            RankingFrame rf = new RankingFrame(album, HomeFrame.this);
                        } else {
                            // Αξιολόγηση καλλιτέχνη
                            api.Search search = new api.Search(3, str);
                            api.Artist artist = (api.Artist) search.doSearch().get(0);
                            RankingFrame rf = new RankingFrame(artist, HomeFrame.this);

                        }
                        HomeFrame.this.setVisible(false);
                    }

                }

            } else if (event.getSource() == disconnectButton) {
                // Αν πατηθεί το κουμπί "Αποσύνδεση"
                MainFrame mf = new MainFrame();
                dispose();
            } else if (event.getSource() == favButton) {

                int row = jTableFavorites.getSelectedRow();
                int column = jTableFavorites.getSelectedColumn();
                if(row == -1){
                    JOptionPane.showMessageDialog(null, "Πρέπει να επιλέξετε μία καταχώρηση του πίνακα");
                } else {
                    String str = (String)model.getValueAt(row, column);

                    if(str.isEmpty()){
                        JOptionPane.showMessageDialog(null, "Πρέπει να επιλέξετε μία καταχώρηση του πίνακα");
                    } else {
                        if(column == 0){
                            // Αφαίρεση αγαπημένου τραγουδιού
                            api.Search search = new api.Search(1, str);
                            api.Song song = (api.Song) search.doSearch().get(0);
                            MainFrame.user.removeFavouriteSong(song);
                        } else if(column == 1){
                            // Αφαίρεση αγαπημένου album
                            api.Search search = new api.Search(2, str);
                            api.Album album = (api.Album) search.doSearch().get(0);
                            MainFrame.user.removeFavouriteAlbum(album);
                        } else {
                            // Αφαίρεση αγαπημένου καλλιτέχνη
                            api.Search search = new api.Search(3, str);
                            api.Artist artist = (api.Artist) search.doSearch().get(0);
                            MainFrame.user.removeFavouriteArtist(artist);

                        }
                        UserOperations.storeListOfUsers(UserOperations.listOfUsers, UserOperations.USER_FILE);
                        emptyTable();
                        infoString = "";
                        fillTable();
                    }
                }

            } else if (event.getSource() == rankingsButton) {
                ShowTotalRankingsFrame strf = new ShowTotalRankingsFrame(HomeFrame.this);
                dispose();
            } else if (event.getSource() == exportButton) {
                try {
                    exportToFile(FILENAME, infoString);
                    JOptionPane.showMessageDialog( null, "Η αναφορά δημιουργήθηκε με επιτυχία!");
                } catch (IOException e) {
                    JOptionPane.showMessageDialog( null, "Σφάλμα κατά την εξαγωγή αναφοράς!");
                }
            }
        }
    }

}
