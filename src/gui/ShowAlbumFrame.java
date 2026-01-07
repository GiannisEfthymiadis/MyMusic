package gui;

import javax.swing.*;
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
public class ShowAlbumFrame extends JFrame {
    private String FILENAME = "Album_";
    public String infoString = "Όνομα Album: ";
    private JLabel titleLabel=new JLabel("");
    private JLabel artistLabel=new JLabel("Καλλιτέχνης:");
    private JLabel yearLabel=new JLabel("Έτος κυκλοφορίας:");
    private JButton showButton=new JButton("Προβολή");
    private JButton rankingButton= new JButton("Αξιολόγηση");
    private JButton backButton= new JButton("Πίσω");
    private JTable jTableResults; // Πίνακας για εμφάνιση των αποτελεσμάτων αναζήτησης
    private DefaultTableModel model; // Μοντέλο για διαχείριση δεδομένων στον πίνακα
    private JPanel panel = new JPanel();
    private JButton exportButton= new JButton("Εξαγωγή");
    // Ο τίτλος του τραγουδιού ή το όνομα του album ή του καλλιτέχνη
    private String value;

    private static api.Album album;

    private api.Artist artist;

    private JFrame parent;
    /**
     * Κατασκευαστής του ShowAlbumFrame
     */
    public ShowAlbumFrame(String value, api.Artist artist, JFrame parent) {
        this.value = value;
        this.artist = artist;
        this.parent = parent;
        // Size
        this.setTitle("MyMusic-ShowAlbum");
        this.setSize(800, 550); // Διαστάσεις του frame
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);

        // Τοποθετεί το παράθυρο στο κέντρο της οθόνης
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int centerX = (int) ((screenSize.getWidth() - this.getWidth()) / 2);
        int centerY = (int) ((screenSize.getHeight() - this.getHeight()) / 2);
        this.setLocation(centerX, centerY);

        // Αναζήτηση του αλμπουμ με βάση την ονομασία του
        api.Search search = new api.Search(2, value);
        album = (api.Album) search.doSearch().get(0);

        //Label-Τίτλος άλμπουμ
        titleLabel.setSize(550, 40);
        titleLabel.setForeground(Color.GREEN);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 30));
        titleLabel.setText(value);
        infoString += album.getName() + "\n";
        FILENAME += album.getName() + ".txt";

        // Υπολογισμός κεντρικής θέσης για το titleLabel
        int frameWidth = this.getWidth();
        int labelWidth = titleLabel.getPreferredSize().width;
        int labelX = (frameWidth - labelWidth) / 2; // Υπολογισμός x για να είναι στη μέση
        titleLabel.setLocation(labelX, 10); // Οριζόντια κεντραρισμένο, 10 pixels από το πάνω μέρος


        //Label-Καλλιτέχνης του άλμπουμ
        artistLabel.setSize(550, 30);
        artistLabel.setLocation(30, 60); // Κέντρο πάνω από τον πίνακα
        artistLabel.setForeground(Color.GREEN);
        artistLabel.setFont(new Font("Serif", Font.BOLD, 20));
        artistLabel.setText(artistLabel.getText() + " " + album.getArtist().getName());
        infoString += "Καλλιτέχνης: " + album.getArtist().getName() + "\n";
        infoString += "Έτος Κυκλογορίας: " + album.getYear() + "\n";

        //Label-Έτος κυκλοφορίας του άλμπουμ
        yearLabel.setSize(550, 30);
        yearLabel.setLocation(30, 90); // Κέντρο πάνω από τον πίνακα
        yearLabel.setForeground(Color.GREEN);
        yearLabel.setFont(new Font("Serif", Font.BOLD, 20));
        yearLabel.setText(yearLabel.getText() + " " + album.getYear());

        // ExportButton
        exportButton.setSize(150, 60);
        exportButton.setBackground(Color.GREEN);
        exportButton.setFont(new Font("Serif", Font.BOLD, 20));
        exportButton.setLocation(600, 100);
        exportButton.addActionListener(new ShowAlbumFrame.ButtonListener());

        // ShowButton
        showButton.setSize(150, 60);
        showButton.setBackground(Color.GREEN);
        showButton.setFont(new Font("Serif", Font.BOLD, 20));
        showButton.setLocation(600, 200);
        showButton.addActionListener(new ShowAlbumFrame.ButtonListener()); // Σύνδεση κουμπιού με τον ActionListener

        // RankingButton
        rankingButton.setSize(150, 60);
        rankingButton.setBackground(Color.GREEN);
        rankingButton.setFont(new Font("Serif", Font.BOLD, 20));
        rankingButton.setLocation(600, 300);
        rankingButton.addActionListener(new ShowAlbumFrame.ButtonListener()); // Σύνδεση κουμπιού με τον ActionListener

        // BackButton
        backButton.setSize(150, 60);
        backButton.setBackground(Color.GREEN);
        backButton.setFont(new Font("Serif", Font.BOLD, 20));
        backButton.setLocation(600, 400);
        backButton.addActionListener(new ShowAlbumFrame.ButtonListener()); // Σύνδεση κουμπιού με τον ActionListener



        // Δημιουργία πίνακα (JTable) με τα αποτελέσματα της αναζήτησης
        String[] columnNames = {"Τραγούδια"}; // Στήλες πίνακα (μόνο μία στήλη για την ονομασία)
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
        scrollPane.setBounds(30, 150, 480, 310);
        scrollPane.getViewport().setBackground(Color.LIGHT_GRAY); // Φόντο του πίνακα μέσα στο JScrollPane

        // Προσθήκη τραγουδιών
        infoString += "\nΤραγούδια:\n";
        ArrayList<api.Song> list = album.getSongs();

        for (int i = 0; i < list.size(); i++) {
            Vector row = new Vector();
            api.Song song = (api.Song) list.get(i);
            row.add(song.getTitle());
            infoString += (i+1) + ". " + song.getTitle() + "\n";
            model.addRow(row);
        }

        // Panel
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        panel.add(titleLabel);
        panel.add(artistLabel);
        panel.add(yearLabel);
        panel.add(showButton);
        panel.add(rankingButton);
        panel.add(backButton);
        panel.add(exportButton);
        panel.add(scrollPane); // Προσθήκη του πίνακα στο panel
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
                int row = jTableResults.getSelectedRow();
                if(row==-1){
                    JOptionPane.showMessageDialog( null, "Πρέπει να επιλέξετε τραγούδι!");
                } else {
                    String str = (String)model.getValueAt(row, 0);
                    ShowSongFrame shf = new ShowSongFrame(str,  album, null, ShowAlbumFrame.this);
                    dispose();
                }
            } else if (event.getSource() == rankingButton) {
                RankingFrame rf = new RankingFrame(ShowAlbumFrame.album,ShowAlbumFrame.this);
                setVisible(false);
            } else if (event.getSource()==backButton) {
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
