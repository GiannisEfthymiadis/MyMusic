package gui;

import api.MediaOperations;
import api.Song;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;


/**
 * Frame για την προβολή άλμπουμ
 */
public class ShowTotalRankingsFrame extends JFrame {
    // Ονομασίες αρχείων για την εξαγωγή των αναφορών
    private String EXPORT_FILENAME1 = MainFrame.user.getName()+"_song_rankings.txt";
    private String EXPORT_FILENAME2 = MainFrame.user.getName()+"_album_rankings.txt";
    private String EXPORT_FILENAME3 = MainFrame.user.getName()+"_artist_rankings.txt";
    private JLabel rankingsLabel = new JLabel("Συνολικές αξιολογήσεις χρηστών:");

    private JButton showButton = new JButton("Προβολή");
    private JButton exportButton = new JButton("Εξαγωγή");
    private JButton backButton = new JButton("Πίσω");
    private JTable jTableSongs; // Πίνακας για τα τραγούδια
    private JTable jTableAlbums; // Πίνακας για τα άλμπουμ
    private JTable jTableArtists; // Πίνακας για τα τραγούδια
    private DefaultTableModel modelSongs; // Μοντέλο για διαχείριση δεδομένων στον πίνακα τραγουδιών
    private DefaultTableModel modelAlbums; // Μοντέλο για διαχείριση δεδομένων στον πίνακα άλμπουμ
    private DefaultTableModel modelArtists;
    private JPanel panel = new JPanel();
    private JFrame parent;
    // Οι αξιολογήσεις τραγουδιών σε μορφή λίστας
    private ArrayList<String> songRankings = new ArrayList<>();
    // Οι αξιολογήσεις albums σε μορφή λίστας
    private ArrayList<String> albumRankings = new ArrayList<>();
    // Οι αξιολογήσεις καλλιτεχνών σε μορφή λίστας
    private ArrayList<String> artistRankings = new ArrayList<>();

    /**
     * Κατασκευαστής του ShowArtistFrame
     */
    public ShowTotalRankingsFrame(JFrame parent) {
        this.parent = parent;
        // Size
        this.setTitle("MyMusic-ShowTotalRankings");
        this.setSize(1200, 500); // Διαστάσεις του frame
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);

        // Τοποθετεί το παράθυρο στο κέντρο της οθόνης
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int centerX = (int) ((screenSize.getWidth() - this.getWidth()) / 2);
        int centerY = (int) ((screenSize.getHeight() - this.getHeight()) / 2);
        this.setLocation(centerX, centerY);

        // Label-Εθνικότητα του καλλιτέχνη
        rankingsLabel.setSize(550, 70);
        rankingsLabel.setLocation(300, 10); // Κέντρο πάνω από τον πίνακα
        rankingsLabel.setForeground(Color.GREEN);
        rankingsLabel.setFont(new Font("Serif", Font.BOLD, 30));


        // ShowButton
        showButton.setSize(150, 60);
        showButton.setBackground(Color.GREEN);
        showButton.setFont(new Font("Serif", Font.BOLD, 20));
        showButton.setLocation(1000, 150);
        showButton.addActionListener(new ShowTotalRankingsFrame.ButtonListener());

        // ExportButton
        exportButton.setSize(150, 60);
        exportButton.setBackground(Color.GREEN);
        exportButton.setFont(new Font("Serif", Font.BOLD, 20));
        exportButton.setLocation(1000, 250);
        exportButton.addActionListener(new ShowTotalRankingsFrame.ButtonListener());

        // BackButton
        backButton.setSize(150, 60);
        backButton.setBackground(Color.GREEN);
        backButton.setFont(new Font("Serif", Font.BOLD, 20));
        backButton.setLocation(1000, 350);
        backButton.addActionListener(new ShowTotalRankingsFrame.ButtonListener());

        // Δημιουργία πίνακα (JTable) με τα τραγούδια
        String[] columnNamesSongs = {"Τραγούδια"}; // Στήλες πίνακα τραγουδιών
        Object[][] dataSongs = {}; // Κενό αρχικό περιεχόμενο
        modelSongs = new DefaultTableModel(dataSongs, columnNamesSongs) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        jTableSongs = new JTable(modelSongs);
        jTableSongs.setShowGrid(true);
        jTableSongs.setGridColor(Color.BLACK);
        jTableSongs.setBackground(Color.LIGHT_GRAY);
        jTableSongs.setFont(new Font("Serif", Font.BOLD, 16));

        JTableHeader tableHeaderSongs = jTableSongs.getTableHeader();
        tableHeaderSongs.setFont(new Font("Serif", Font.BOLD, 20));
        tableHeaderSongs.setBackground(Color.GREEN);

        JScrollPane scrollPaneSongs = new JScrollPane(jTableSongs);
        scrollPaneSongs.setBounds(20, 100, 290, 310);
        scrollPaneSongs.getViewport().setBackground(Color.LIGHT_GRAY);

        // Δημιουργία πίνακα (JTable) με τα άλμπουμ
        String[] columnNamesAlbums = {"Άλμπουμ"}; // Στήλες πίνακα άλμπουμ
        Object[][] dataAlbums = {}; // Κενό αρχικό περιεχόμενο
        modelAlbums = new DefaultTableModel(dataAlbums, columnNamesAlbums) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        jTableAlbums = new JTable(modelAlbums);
        jTableAlbums.setShowGrid(true);
        jTableAlbums.setGridColor(Color.BLACK);
        jTableAlbums.setBackground(Color.LIGHT_GRAY);
        jTableAlbums.setFont(new Font("Serif", Font.BOLD, 16));

        JTableHeader tableHeaderAlbums = jTableAlbums.getTableHeader();
        tableHeaderAlbums.setFont(new Font("Serif", Font.BOLD, 20));
        tableHeaderAlbums.setBackground(Color.GREEN);

        JScrollPane scrollPaneAlbums = new JScrollPane(jTableAlbums);
        scrollPaneAlbums.setBounds(350, 100, 290, 310);
        scrollPaneAlbums.getViewport().setBackground(Color.LIGHT_GRAY);


        // Δημιουργία πίνακα (JTable) με τα τραγούδια
        String[] columnNamesArtists = {"Καλλιτέχνες"}; // Στήλες πίνακα τραγουδιών
        Object[][] dataArtists = {}; // Κενό αρχικό περιεχόμενο
        modelArtists = new DefaultTableModel(dataArtists, columnNamesArtists) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        jTableArtists = new JTable(modelArtists);
        jTableArtists.setShowGrid(true);
        jTableArtists.setGridColor(Color.BLACK);
        jTableArtists.setBackground(Color.LIGHT_GRAY);
        jTableArtists.setFont(new Font("Serif", Font.BOLD, 16));

        JTableHeader tableHeaderArtists = jTableArtists.getTableHeader();
        tableHeaderArtists.setFont(new Font("Serif", Font.BOLD, 20));
        tableHeaderArtists.setBackground(Color.GREEN);

        JScrollPane scrollPaneArtists = new JScrollPane(jTableArtists);
        scrollPaneArtists.setBounds(680, 100, 290, 310);
        scrollPaneArtists.getViewport().setBackground(Color.LIGHT_GRAY);

        // Εμφάνιση αξιολογήσεων τραγουδιών
        ArrayList<Song> list1 = MediaOperations.listOfSongs;
        int rank;
        for (int i = 0; i < list1.size(); i++) {
            rank = 0;
            Vector row = new Vector();
            Song song = (Song) list1.get(i);
            // Εμφάνιση αξιολόγησης
            if(!MainFrame.user.isAdmin()){
                // Αν είναι απλός χρήστης εμφανίζει τη δική του αξιολόγηση
                ArrayList<api.Ranking> rankings = song.getRankings();
                for(api.Ranking ranking:rankings){
                    if(ranking.getUser().getName().equals(MainFrame.user.getName())){
                        rank = ranking.getRank();
                    }
                }
            } else {
                // Αν είναι admin εμφανίζει τον μέσο όρο
                rank = (int)song.getAverage();
            }
            String str = "";
            for(int j=0;j<rank;j++){
                str += "★";
            }
            if(rank>0) {
                row.add(song.getTitle() + " - " + str);
                songRankings.add(song.getTitle() + " - Αξιολόγηση: " + str);
            } else {
                row.add(song.getTitle());
                songRankings.add(song.getTitle());
            }
            modelSongs.addRow(row);
        }

        ArrayList<api.Album> list2 = MediaOperations.listOfAlbums;
        for (int i = 0; i < list2.size(); i++) {
            rank = 0;
            Vector row = new Vector();
            api.Album album = (api.Album) list2.get(i);
            // Εμφάνιση αξιολόγησης
            if(!MainFrame.user.isAdmin()){
                // Αν είναι απλός χρήστης εμφανίζει τη δική του αξιολόγηση
                ArrayList<api.Ranking> rankings = album.getRankings();
                for(api.Ranking ranking:rankings){
                    if(ranking.getUser().getName().equals(MainFrame.user.getName())){
                        rank = ranking.getRank();
                    }
                }
            } else {
                // Αν είναι admin εμφανίζει τον μέσο όρο
                rank = (int)album.getAverage();
            }

            String str = "";
            for(int j=0;j<rank;j++){
                str += "★";
            }
            if(rank>0) {
                row.add(album.getName() + " - " + str);
                albumRankings.add(album.getName() + " - Αξιολόγηση: " + str);
            } else {
                row.add(album.getName());
                albumRankings.add(album.getName());
            }
            modelAlbums.addRow(row);
        }

        ArrayList<api.Artist> list3 = MediaOperations.listOfArtists;
        for (int i = 0; i < list3.size(); i++) {
            rank = 0;
            Vector row = new Vector();
            api.Artist artist = (api.Artist) list3.get(i);
            // Εμφάνιση αξιολόγησης
            if(!MainFrame.user.isAdmin()){
                // Αν είναι απλός χρήστης εμφανίζει τη δική του αξιολόγηση
                ArrayList<api.Ranking> rankings = artist.getRankings();
                for(api.Ranking ranking:rankings){
                    if(ranking.getUser().getName().equals(MainFrame.user.getName())){
                        rank = ranking.getRank();
                    }
                }
            } else {
                // Αν είναι admin εμφανίζει τον μέσο όρο
                rank = (int)artist.getAverage();
            }
            String str = "";
            for(int j=0;j<rank;j++){
                str += "★";
            }
            if(rank>0) {
                row.add(artist.getName() + " - " + str);
                artistRankings.add(artist.getName() + " - Αξιολόγηση: " + str);
            } else {
                row.add(artist.getName());
                artistRankings.add(artist.getName());
            }
            modelArtists.addRow(row);
        }

        jTableAlbums.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        jTableArtists.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        jTableSongs.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        jTableAlbums.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent lse) {
                if (!lse.getValueIsAdjusting()) {

                    if(jTableAlbums.getSelectedRow() != -1 &&  (jTableSongs.getSelectedRow() != -1 ||  jTableArtists.getSelectedRow() != -1)) {
                        if(jTableSongs.getSelectedRow() != -1)
                            jTableSongs.removeRowSelectionInterval(jTableSongs.getSelectedRow(), jTableSongs.getSelectedRow());
                        if(jTableArtists.getSelectedRow() != -1)
                            jTableArtists.removeRowSelectionInterval(jTableArtists.getSelectedRow(), jTableArtists.getSelectedRow());
                    }
                }
            }
        });

        jTableSongs.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent lse) {
                if (!lse.getValueIsAdjusting()) {

                    if(jTableSongs.getSelectedRow() != -1 && (jTableAlbums.getSelectedRow() != -1 || jTableArtists.getSelectedRow() != -1)) {
                        if(jTableAlbums.getSelectedRow() != -1)
                            jTableAlbums.removeRowSelectionInterval(jTableAlbums.getSelectedRow(), jTableAlbums.getSelectedRow());
                        if(jTableArtists.getSelectedRow() != -1)
                            jTableArtists.removeRowSelectionInterval(jTableArtists.getSelectedRow(), jTableArtists.getSelectedRow());
                    }
                }
            }
        });

        jTableArtists.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent lse) {
                if (!lse.getValueIsAdjusting()) {

                    if(jTableArtists.getSelectedRow() != -1 && (jTableSongs.getSelectedRow() != -1 || jTableAlbums.getSelectedRow() != -1)) {
                        if(jTableAlbums.getSelectedRow() != -1)
                            jTableAlbums.removeRowSelectionInterval(jTableAlbums.getSelectedRow(), jTableAlbums.getSelectedRow());
                        if(jTableSongs.getSelectedRow() != -1)
                            jTableSongs.removeRowSelectionInterval(jTableSongs.getSelectedRow(), jTableSongs.getSelectedRow());
                    }
                }
            }
        });

        if(!MainFrame.user.isAdmin()){
            rankingsLabel.setText("Οι αξιολογήσεις μου");
            showButton.setVisible(false);
        }

        // Panel
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);

        panel.add(rankingsLabel);

        panel.add(showButton);
        panel.add(exportButton);
        panel.add(backButton);
        panel.add(scrollPaneSongs); // Προσθήκη του πίνακα τραγουδιών στο panel
        panel.add(scrollPaneAlbums); // Προσθήκη του πίνακα άλμπουμ στο panel
        panel.add(scrollPaneArtists);
        this.setContentPane(panel);
        this.setVisible(true);
    }

    // Μέθοδος για την εξαγωγή των αξιολογήσεων σε αρχείο
    // Είναι type=1 για εξαγωγή των τραγουδιών, type=2 για albums, type=3 για καλλιτέχνες
    private void exportToFile(String filename, int type) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(filename));
        if(type == 1){
            if(MainFrame.user.isAdmin()) {
                writer.write("Τραγούδια και οι μέσοι όροι αξιολόγησης\n");
            } else {
                writer.write("Τραγούδια και οι αξιολόγεις του χρήστη " + MainFrame.user.getName() +"\n");
            }
            writer.write("---------------------------------------\n");
            for(String line:songRankings){
                writer.write(line+"\n");
            }
        } else if(type == 2){
            if(MainFrame.user.isAdmin()) {
                writer.write("Albums και οι μέσοι όροι αξιολόγησης\n");
            } else {
                writer.write("Albums και οι αξιολόγεις του χρήστη " + MainFrame.user.getName() +"\n");
            }
            writer.write("---------------------------------------\n");
            for(String line:albumRankings){
                writer.write(line+"\n");
            }
        } else {
            if(MainFrame.user.isAdmin()) {
                writer.write("Καλλιτέχνες και οι μέσοι όροι αξιολόγησης\n");
            } else {
                writer.write("Καλλιτέχνες και οι αξιολόγεις του χρήστη " + MainFrame.user.getName() +"\n");
            }
            writer.write("---------------------------------------\n");
            for(String line:artistRankings){
                writer.write(line+"\n");
            }
        }
        writer.close();
    }

    class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {
            if (event.getSource() == showButton) {
                // Λειτουργία για το κουμπί "Προβολή"
                int row1 = jTableSongs.getSelectedRow();
                int row2 = jTableAlbums.getSelectedRow();
                int row3 = jTableArtists.getSelectedRow();
                if(row1==-1 && row2==-1 && row3==-1){
                    JOptionPane.showMessageDialog( null, "Πρέπει να επιλέξετε τραγούδι ή album ή καλλιτέχνη!");
                } else if (row1 != -1){
                    String str = (String)modelSongs.getValueAt(row1, 0);
                    int pos = str.indexOf(" - ");
                    if(pos>0){
                        str = str.substring(0, pos);
                    }

                    api.Search search = new api.Search(1, str);
                    api.Song song = (api.Song) search.doSearch().get(0);
                    ShowRankingFrame srf = new ShowRankingFrame(song,ShowTotalRankingsFrame.this);
                    ShowTotalRankingsFrame.this.setVisible(false);
                } else if (row2 != -1){
                    String str = (String)modelAlbums.getValueAt(row2, 0);
                    int pos = str.indexOf(" - ");
                    if(pos>0){
                        str = str.substring(0, pos);
                    }
                    api.Search search = new api.Search(2, str);
                    api.Album album = (api.Album) search.doSearch().get(0);
                    ShowRankingFrame srf = new ShowRankingFrame(album,ShowTotalRankingsFrame.this);
                    ShowTotalRankingsFrame.this.setVisible(false);
                } else {
                    String str = (String)modelArtists.getValueAt(row3, 0);
                    int pos = str.indexOf(" - ");
                    if(pos>0){
                        str = str.substring(0, pos);
                    }
                    api.Search search = new api.Search(3, str);
                    api.Artist artist = (api.Artist) search.doSearch().get(0);
                    ShowRankingFrame srf = new ShowRankingFrame(artist,ShowTotalRankingsFrame.this);
                    ShowTotalRankingsFrame.this.setVisible(false);
                }
            } else if (event.getSource() == exportButton) {
                // Εξαγωγή των αξιολογήσεων σε αρχείο
                try {
                    exportToFile(EXPORT_FILENAME1, 1);
                    exportToFile(EXPORT_FILENAME2, 2);
                    exportToFile(EXPORT_FILENAME3, 3);
                    JOptionPane.showMessageDialog( null, "Έγινε επιτυχής δημιουργία αναφορών!");
                } catch (IOException e) {
                    JOptionPane.showMessageDialog( null, "Σφάλμα κατά τη δημιουργία αναφορών!");
                }

            }else if (event.getSource() == backButton) {
                dispose();
                parent.setVisible(true);
            }
        }
    }
}
