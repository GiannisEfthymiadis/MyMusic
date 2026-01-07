package gui;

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
public class ShowArtistFrame extends JFrame {
    private String FILENAME = "Artist_";
    public String infoString = "Όνομα Καλλιτέχνη: ";
    private JLabel nameLabel = new JLabel("");
    private JLabel nationalityLabel = new JLabel("Εθνικότητα:");
    private JLabel birthdateLabel = new JLabel("");
    private JButton showButton = new JButton("Προβολή");
    private JButton rankingButton = new JButton("Αξιολόγηση");
    private JButton backButton = new JButton("Πίσω");
    private JTable jTableResultsSongs; // Πίνακας για τα τραγούδια
    private JTable jTableResultsAlbums; // Πίνακας για τα άλμπουμ
    private DefaultTableModel modelSongs; // Μοντέλο για διαχείριση δεδομένων στον πίνακα τραγουδιών
    private DefaultTableModel modelAlbums; // Μοντέλο για διαχείριση δεδομένων στον πίνακα άλμπουμ
    private JLabel nembersLabel = new JLabel("");
    private JPanel panel = new JPanel();
    private JButton exportButton= new JButton("Εξαγωγή");

    // Ο τίτλος του τραγουδιού ή το όνομα του album ή του καλλιτέχνη
    private String value;

    private static api.Artist artist;

    private JFrame parent;
    /**
     * Κατασκευαστής του ShowArtistFrame
     */
    public ShowArtistFrame(String value, JFrame parent) {
        this.value = value;
        this.parent = parent;
        // Size
        this.setTitle("MyMusic-ShowArtist");
        this.setSize(820, 550); // Διαστάσεις του frame
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);

        // Τοποθετεί το παράθυρο στο κέντρο της οθόνης
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int centerX = (int) ((screenSize.getWidth() - this.getWidth()) / 2);
        int centerY = (int) ((screenSize.getHeight() - this.getHeight()) / 2);
        this.setLocation(centerX, centerY);

        // Label-Όνομα του καλλιτέχνη
        nameLabel.setSize(550, 40);
        //nameLabel.setLocation(20, 10); // Κέντρο πάνω από τον πίνακα
        nameLabel.setForeground(Color.GREEN);
        nameLabel.setFont(new Font("Serif", Font.BOLD, 30));
        nameLabel.setText(value);

        // Υπολογισμός κεντρικής θέσης για το titleLabel
        int frameWidth = this.getWidth();
        int labelWidth = nameLabel.getPreferredSize().width;
        int labelX = (frameWidth - labelWidth) / 2; // Υπολογισμός x για να είναι στη μέση
        nameLabel.setLocation(labelX, 10); // Οριζόντια κεντραρισμένο, 10 pixels από το πάνω μέρος

        // Αναζήτηση του καλλιτέχνη με βάση το όνομά του
        api.Search search = new api.Search(3, value);
        artist = (api.Artist) search.doSearch().get(0);
        infoString += artist.getName() + "\n";
        FILENAME += artist.getName() + ".txt";

        // Label-Εθνικότητα του καλλιτέχνη
        nationalityLabel.setSize(550, 30);
        nationalityLabel.setLocation(20, 50); // Κέντρο πάνω από τον πίνακα
        nationalityLabel.setForeground(Color.GREEN);
        nationalityLabel.setFont(new Font("Serif", Font.BOLD, 20));
        nationalityLabel.setText(nationalityLabel.getText() + " " + artist.getNationality());
        infoString += "Εθνικότητα: " + artist.getNationality() +"\n";

        // Label-Ημερομηνία γέννησης του καλλιτέχνη ή ίδρυσης του συγκροτήματος
        birthdateLabel.setSize(550, 30);
        birthdateLabel.setLocation(20, 80); // Κέντρο πάνω από τον πίνακα
        birthdateLabel.setForeground(Color.GREEN);
        birthdateLabel.setFont(new Font("Serif", Font.BOLD, 20));
        String birth = artist.getBirthDate().getDate() + "/" + artist.getBirthDate().getMonth() + "/" + artist.getBirthDate().getYear();

        if(artist.getGroup()){
            birthdateLabel.setText("Ημερομηνία ίδρυσης:");
            infoString += "Ημερομηνία ίδρυσης: ";
        } else {
            birthdateLabel.setText("Ημερομηνία γέννησης:");
            infoString += "Ημερομηνία γέννησης: ";
        }
        birthdateLabel.setText(birthdateLabel.getText() + " " + birth);
        infoString += birth + "\n";

        // Label-Μέλη συγκροτήματος
        nembersLabel.setSize(1000, 30);
        nembersLabel.setLocation(20, 110); // Κέντρο πάνω από τον πίνακα
        nembersLabel.setForeground(Color.GREEN);
        nembersLabel.setFont(new Font("Serif", Font.BOLD, 20));
        if(artist.getGroup()) {
            ArrayList<String> members = artist.getMembers();
            infoString += "Μέλη του συγκροτήματος: ";
            if(!members.isEmpty()) {
                nembersLabel.setText("Μέλη: " + members.get(0));
                infoString += members.get(0);
                for (int i=1;i<members.size();i++) {
                    nembersLabel.setText(nembersLabel.getText() + ", " + members.get(i) );
                    infoString += ", " + members.get(i);
                }
                infoString += "\n";
            }

        }

        // ExportButton
        exportButton.setSize(150, 60);
        exportButton.setBackground(Color.GREEN);
        exportButton.setFont(new Font("Serif", Font.BOLD, 20));
        exportButton.setLocation(600, 150);
        exportButton.addActionListener(new ShowArtistFrame.ButtonListener());

        // ShowButton
        showButton.setSize(150, 60);
        showButton.setBackground(Color.GREEN);
        showButton.setFont(new Font("Serif", Font.BOLD, 20));
        showButton.setLocation(600, 230);
        showButton.addActionListener(new ShowArtistFrame.ButtonListener());

        // RankingButton
        rankingButton.setSize(150, 60);
        rankingButton.setBackground(Color.GREEN);
        rankingButton.setFont(new Font("Serif", Font.BOLD, 20));
        rankingButton.setLocation(600, 310);
        rankingButton.addActionListener(new ShowArtistFrame.ButtonListener());

        // BackButton
        backButton.setSize(150, 60);
        backButton.setBackground(Color.GREEN);
        backButton.setFont(new Font("Serif", Font.BOLD, 20));
        backButton.setLocation(600, 390);
        backButton.addActionListener(new ShowArtistFrame.ButtonListener());

        // Δημιουργία πίνακα (JTable) με τα τραγούδια
        String[] columnNamesSongs = {"Τραγούδια"}; // Στήλες πίνακα τραγουδιών
        Object[][] dataSongs = {}; // Κενό αρχικό περιεχόμενο
        modelSongs = new DefaultTableModel(dataSongs, columnNamesSongs) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        jTableResultsSongs = new JTable(modelSongs);
        jTableResultsSongs.setShowGrid(true);
        jTableResultsSongs.setGridColor(Color.BLACK);
        jTableResultsSongs.setBackground(Color.LIGHT_GRAY);
        jTableResultsSongs.setFont(new Font("Serif", Font.BOLD, 16));

        JTableHeader tableHeaderSongs = jTableResultsSongs.getTableHeader();
        tableHeaderSongs.setFont(new Font("Serif", Font.BOLD, 20));
        tableHeaderSongs.setBackground(Color.GREEN);

        JScrollPane scrollPaneSongs = new JScrollPane(jTableResultsSongs);
        scrollPaneSongs.setBounds(20, 150, 260, 300);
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

        jTableResultsAlbums = new JTable(modelAlbums);
        jTableResultsAlbums.setShowGrid(true);
        jTableResultsAlbums.setGridColor(Color.BLACK);
        jTableResultsAlbums.setBackground(Color.LIGHT_GRAY);
        jTableResultsAlbums.setFont(new Font("Serif", Font.BOLD, 16));

        JTableHeader tableHeaderAlbums = jTableResultsAlbums.getTableHeader();
        tableHeaderAlbums.setFont(new Font("Serif", Font.BOLD, 20));
        tableHeaderAlbums.setBackground(Color.GREEN);

        JScrollPane scrollPaneAlbums = new JScrollPane(jTableResultsAlbums);
        scrollPaneAlbums.setBounds(300, 150, 260, 300);
        scrollPaneAlbums.getViewport().setBackground(Color.LIGHT_GRAY);

        ArrayList<Song> list = artist.getSongs();
        infoString += "\nΤραγούδια:\n";
        for (int i = 0; i < list.size(); i++) {
            Vector row = new Vector();
            api.Song song = (api.Song) list.get(i);
            row.add(song.getTitle());
            infoString += (i+1) + ". " + song.getTitle() + "\n";
            modelSongs.addRow(row);
        }

        ArrayList<api.Album> list1 = artist.getAlbums();
        infoString += "\nΆλμπουμ:\n";
        for (int i = 0; i < list1.size(); i++) {
            Vector row = new Vector();
            api.Album album = (api.Album) list1.get(i);
            row.add(album.getName());
            infoString += (i+1) + ". " + album.getName() + "\n";
            modelAlbums.addRow(row);
        }

        jTableResultsAlbums.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent lse) {
                if (!lse.getValueIsAdjusting()) {

                    if(jTableResultsAlbums.getSelectedRow() != -1 &&  jTableResultsSongs.getSelectedRow() != -1) {
                        jTableResultsSongs.removeRowSelectionInterval(jTableResultsSongs.getSelectedRow(), jTableResultsSongs.getSelectedRow());
                    }

                }

            }
        });

        jTableResultsSongs.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent lse) {
                if (!lse.getValueIsAdjusting()) {

                    if(jTableResultsSongs.getSelectedRow() != -1 && jTableResultsAlbums.getSelectedRow() != -1) {
                        jTableResultsAlbums.removeRowSelectionInterval(jTableResultsAlbums.getSelectedRow(), jTableResultsAlbums.getSelectedRow());
                    }
                }
            }
        });



        // Panel
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        panel.add(nameLabel);
        panel.add(nationalityLabel);
        panel.add(birthdateLabel);
        panel.add(showButton);
        panel.add(rankingButton);
        panel.add(backButton);
        panel.add(nembersLabel);
        panel.add(exportButton);
        panel.add(scrollPaneSongs); // Προσθήκη του πίνακα τραγουδιών στο panel
        panel.add(scrollPaneAlbums); // Προσθήκη του πίνακα άλμπουμ στο panel
        this.setContentPane(panel);
        this.setVisible(true);
    }

    // Μέθοδος για την εξαγωγή των πληροφοριών σε αρχείο
    private void exportToFile(String filename, String info) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(filename));
        writer.write(info);
        writer.close();
    }

    class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {
            if (event.getSource() == showButton) {
                // Λειτουργία για το κουμπί "Προβολή"
                int row1 = jTableResultsSongs.getSelectedRow();
                int row2 = jTableResultsAlbums.getSelectedRow();
                if(row1==-1 && row2==-1){
                    JOptionPane.showMessageDialog( null, "Πρέπει να επιλέξετε τραγούδι ή album!");
                } else if (row1 != -1){
                    String str = (String)modelSongs.getValueAt(row1, 0);
                    ShowSongFrame shf = new ShowSongFrame(str,  null, artist, ShowArtistFrame.this);
                    ShowArtistFrame.this.setVisible(false);
                } else {
                    String str = (String)modelAlbums.getValueAt(row2, 0);
                    ShowAlbumFrame shf = new ShowAlbumFrame(str, artist, ShowArtistFrame.this);
                    ShowArtistFrame.this.setVisible(false);
                }
            } else if (event.getSource() == rankingButton) {
                RankingFrame rf = new RankingFrame(ShowArtistFrame.artist, ShowArtistFrame.this);
                setVisible(false);
                //parent.setVisible(true);
            } else if (event.getSource() == backButton) {
                dispose();
                parent.setVisible(true);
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
