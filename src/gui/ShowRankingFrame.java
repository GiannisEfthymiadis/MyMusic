package gui;

import api.Ranking;
import api.Song;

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
 * Frame για την αξιολόγηση των τραγουδιών, των άλμπουμ και των καλλιτεχνών
 */
public class ShowRankingFrame extends JFrame  {

    private JButton backButton= new JButton("Πίσω");
    private JButton exportButton= new JButton("Εξαγωγή");
    private String FILENAME = "";
    // Πληροφορίες που αποθηκεύονται κατά την εξαγωγή αναφοράς
    private String infoString = "";
    private JPanel panel = new JPanel();
    // Αντικείμενο που θα αξιολογηθεί
    private Object object;
    private JFrame parent;
    private JLabel title = new JLabel("");
    private JLabel label3 = new JLabel("Σχόλια χρηστών:");
    private JTextArea otherCommentsArea = new JTextArea(4, 20);
    private JLabel labelRank = new JLabel("");
    private JTable jTableRankings;
    private DefaultTableModel model;
    ArrayList<Ranking> rankings = new ArrayList();
    /**
     * Κατασκευαστής του RankingFrame
     */
    public ShowRankingFrame(Object object, JFrame parent) {
        this.object = object;
        this.parent = parent;

        // Size
        this.setTitle("MyMusic-Ranking");
        this.setSize(700, 720); // Αυξήσαμε τις διαστάσεις του frame
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);

        // Τοποθετεί το παράθυρο στο κέντρο της οθόνης
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int centerX = (int) ((screenSize.getWidth() - this.getWidth()) / 2);
        int centerY = (int) ((screenSize.getHeight() - this.getHeight()) / 2);
        this.setLocation(centerX, centerY);

        // Ετικέτα με τον τίτλο τραγουδιού ή όνομα album ή καλλιτέχνη
        title.setSize(500, 60);
        title.setForeground(Color.GREEN); // Πράσινο χρώμα για την ετικέτα
        title.setFont(new Font("Serif", Font.BOLD, 30));
        if(object instanceof api.Song) {
            title.setText("Τραγούδι: " + ((Song) object).getTitle());
            rankings = ((Song) object).getRankings();
            infoString += "Τραγούδι: " + ((Song) object).getTitle();
            FILENAME += "Song_" + ((Song) object).getTitle();
        } else if(object instanceof api.Album) {
            title.setText("Album: " + ((api.Album) object).getName());
            rankings = ((api.Album) object).getRankings();
            infoString += "Album: " + ((api.Album) object).getName();
            FILENAME += "Album_" + ((api.Album) object).getName();
        } else {
            title.setText("Καλλιτέχνης: " + ((api.Artist) object).getName());
            rankings = ((api.Artist) object).getRankings();
            infoString += "Καλλιτέχνης: " + ((api.Artist) object).getName();
            FILENAME += "Artist_" + ((api.Artist) object).getName();
        }
        FILENAME += "_rankings.txt";
        infoString += "\n-----------------------------------\n";

        // Υπολογισμός κεντρικής θέσης για το titleLabel
        int frameWidth = this.getWidth();
        int labelWidth = title.getPreferredSize().width;
        int labelX = (frameWidth - labelWidth) / 2; // Υπολογισμός x για να είναι στη μέση
        title.setLocation(labelX, 10); // Οριζόντια κεντραρισμένο, 10 pixels από το πάνω μέρος

        labelRank.setLocation(250, 80);
        labelRank.setSize(280, 30);
        labelRank.setForeground(Color.GREEN); // Πράσινο χρώμα για την ετικέτα
        labelRank.setFont(new Font("Serif", Font.BOLD, 20));

        // Table
        String[] columnNames = {"Χρήστης", "Αξιολόγηση", };
        Object[][] data = {}; // Κενό περιεχόμενο για αρχή
        model = new DefaultTableModel(data, columnNames) {
            // Απενεργοποίηση επεξεργασίας από τον χρήστη
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        jTableRankings = new JTable(model);
        jTableRankings.setShowGrid(true); // Εμφάνιση γραμμών
        jTableRankings.setGridColor(Color.BLACK); // Χρώμα γραμμών
        jTableRankings.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα
        jTableRankings.setCellSelectionEnabled(true);
        jTableRankings.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        jTableRankings.setFont(new Font("Serif",Font.BOLD,16));


        // Ρυθμίσεις JTableHeader
        JTableHeader tableHeader = jTableRankings.getTableHeader();
        tableHeader.setFont(new Font("Serif", Font.BOLD, 20));
        tableHeader.setBackground(Color.GREEN); // Χρώμα φόντου κεφαλίδας

        // Απενεργοποίηση μεταβολής μεγέθους στηλών και γραμμών
        jTableRankings.getTableHeader().setResizingAllowed(false);
        jTableRankings.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(jTableRankings);
        scrollPane.setBounds(100, 120, 500, 210);
        scrollPane.getViewport().setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα

        ArrayList<String> names = new ArrayList<>();
        for(Ranking ranking:rankings){
            Vector row = new Vector();
            if (!names.contains(ranking.getUser().getName())){
                names.add(ranking.getUser().getName());
                row.add(ranking.getUser().getName());

                int rank = ranking.getRank();

                String str = "";
                for(int i=0;i<rank;i++){
                    str += "★";
                }
                infoString += ranking.getUser().getName() + " -> " + str + "\n";
                row.add(str);
                model.addRow(row);
            }
        }

        label3.setLocation(100, 350);
        label3.setSize(180, 30);
        label3.setForeground(Color.GREEN); // Πράσινο χρώμα για την ετικέτα
        label3.setFont(new Font("Serif", Font.BOLD, 20));

        otherCommentsArea.setLocation(100, 330);
        otherCommentsArea.setForeground(Color.BLACK); // Mαύρο χρώμα για τα γράμματα
        otherCommentsArea.setBackground(Color.LIGHT_GRAY); // Ανοιχτό γκρι χρώμα για το φόντο του πίνακα
        otherCommentsArea.setFont(new Font("Serif",Font.BOLD | Font.ITALIC , 20));
        otherCommentsArea.setLineWrap(true);
        otherCommentsArea.setEditable(false); // Απενεργοποίηση της δυνατότητας επεξεργασίας

        JScrollPane scrollPane2 = new JScrollPane(otherCommentsArea, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS ,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        scrollPane2.setBounds(100, 380, 500, 200);
        scrollPane2.getViewport().setBackground(Color.LIGHT_GRAY);

        // Βάζει αποστάσεις στο κείμενο μέσα στο text area
        otherCommentsArea.setBorder(BorderFactory.createCompoundBorder(
                otherCommentsArea.getBorder(),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));

        // BackButton
        backButton.setSize(150, 60);
        backButton.setBackground(Color.GREEN);
        backButton.setFont(new Font("Serif", Font.BOLD, 20));
        backButton.setLocation(450, 600);
        backButton.addActionListener(new ShowRankingFrame.ButtonListener()); // Σύνδεση κουμπιού με τον ActionListener

        // ExportButton
        exportButton.setSize(150, 60);
        exportButton.setBackground(Color.GREEN);
        exportButton.setFont(new Font("Serif", Font.BOLD, 20));
        exportButton.setLocation(250, 600);
        exportButton.addActionListener(new ShowRankingFrame.ButtonListener()); // Σύνδεση κουμπιού με τον ActionListener

        // Panel
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        panel.add(title);
        panel.add(labelRank);
        panel.add(backButton);
        panel.add(label3);
        panel.add(exportButton);
        this.setContentPane(panel);
        panel.add(scrollPane);
        panel.add(scrollPane2);
        this.setVisible(true);

        showOtherComments();

    }

    // Μέθοδος για την εξαγωγή των πληροφοριών σε αρχείο
    private void exportToFile(String filename, String info) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(filename));
        writer.write(info);
        writer.close();
    }

    private void showOtherComments(){
        int mo = 0;
        int myRanking = 0;
        ArrayList<Ranking> rankings = new ArrayList<>();
        if (object instanceof Song){
            rankings = ((Song)object).getRankings();
            mo = (int)((Song)object).getAverage();
        } else  if (object instanceof api.Artist){
            rankings = ((api.Artist)object).getRankings();
            mo = (int)((api.Artist)object).getAverage();
        } else  if (object instanceof api.Album){
            rankings = ((api.Album)object).getRankings();
            mo = (int)((api.Album)object).getAverage();
        }
        // Εύρεση της βαθμολογίας του συγκεκριμένου χρήστη
        for(api.Ranking ranking:rankings){
            if(ranking.getUser().getName().equals(MainFrame.user.getName())){
                myRanking = ranking.getRank();
            }
        }

        String allComments = "";
        for(Ranking ranking:rankings){
            if(!ranking.getComment().isEmpty()) {
                allComments += "➼ Ο χρήστης " + ranking.getUser().getName() + " σχολίασε:\n";
                allComments += ranking.getComment() + "\n";
            }
        }
        otherCommentsArea.setText(allComments);
        infoString += "\n\nΣχόλια Χρηστών\n--------------------------\n" + allComments;
        // Ο μέσος όρος βαθμολογίας
        int rank;
        if(MainFrame.user.isAdmin()) {
            rank = mo;
        } else {
            rank = myRanking;
        }
        showRanking(rank);
    }

    // Εμφάνιση βαθμολογίας
    private void showRanking(int x){
        if(MainFrame.user.isAdmin()) {
            labelRank.setText("Μέση βαθμολογία:");
        } else {
            labelRank.setText("Η βαθμολογία μου:");
        }
        if(x==0) {
            labelRank.setText(labelRank.getText() + " -");
        } else {
            for (int i = 0; i < x; i++) {
                labelRank.setText(labelRank.getText() + "★");
            }
        }
    }

    class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {
            if (event.getSource() == backButton) {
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
