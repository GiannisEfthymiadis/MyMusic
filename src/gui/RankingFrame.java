package gui;

import api.Ranking;
import api.Song;
import api.MediaOperations;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Frame για την αξιολόγηση των τραγουδιών, των άλμπουμ και των καλλιτεχνών
 */
public class RankingFrame extends JFrame  {

    private JButton backButton= new JButton("Πίσω");
    private JButton addButton= new JButton("Καταχώρηση");

    private JPanel panel = new JPanel();
    // Αντικείμενο που θα αξιολογηθεί
    private Object object;
    private JFrame parent;
    private JLabel title = new JLabel("");
    private JLabel label1 = new JLabel("Βαθμολογήστε:");
    //☆☆☆☆☆
    //★★★★★
    private String values[]={"★","★★","★★★","★★★★","★★★★★"};
    private JComboBox rankSelect = new JComboBox(values);
    private JLabel label2 = new JLabel("Αφήστε σχόλιο:");
    private JTextArea commentArea = new JTextArea(4, 20);
    private JLabel label3 = new JLabel("Σχόλια χρηστών:");
    private JTextArea otherCommentsArea = new JTextArea(4, 20);
    private JLabel labelAvg = new JLabel("");


    /**
     * Κατασκευαστής του RankingFrame
     */
    public RankingFrame(Object object, JFrame parent) {
        this.object = object;
        this.parent = parent;

        // Size
        this.setTitle("MyMusic-Ranking");
        this.setSize(800, 600); // Αυξήσαμε τις διαστάσεις του frame
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);

        // Τοποθετεί το παράθυρο στο κέντρο της οθόνης
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int centerX = (int) ((screenSize.getWidth() - this.getWidth()) / 2);
        int centerY = (int) ((screenSize.getHeight() - this.getHeight()) / 2);
        this.setLocation(centerX, centerY);

        // Ετικέτα με τον τίτλο τραγουδιού ή όνομα album ή καλλιτέχνη
        title.setSize(500, 60);
        //title.setLocation(40, 30);
        title.setForeground(Color.GREEN); // Πράσινο χρώμα για την ετικέτα
        title.setFont(new Font("Serif", Font.BOLD, 30));
        if(object instanceof api.Song) {
            title.setText("Τραγούδι: " + ((Song) object).getTitle());
        } else if(object instanceof api.Album) {
            title.setText("Album: " + ((api.Album) object).getName());
        } else {
            title.setText("Καλλιτέχνης: " + ((api.Artist) object).getName());
        }

        // Υπολογισμός κεντρικής θέσης για το titleLabel
        int frameWidth = this.getWidth();
        int labelWidth = title.getPreferredSize().width;
        int labelX = (frameWidth - labelWidth) / 2; // Υπολογισμός x για να είναι στη μέση
        title.setLocation(labelX, 10); // Οριζόντια κεντραρισμένο, 10 pixels από το πάνω μέρος

        label1.setLocation(40, 70);
        label1.setSize(180, 30);
        label1.setForeground(Color.GREEN); // Πράσινο χρώμα για την ετικέτα
        label1.setFont(new Font("Serif", Font.BOLD, 20));

        labelAvg.setLocation(500, 100);
        labelAvg.setSize(280, 30);
        labelAvg.setForeground(Color.GREEN); // Πράσινο χρώμα για την ετικέτα
        labelAvg.setFont(new Font("Serif", Font.BOLD, 20));


        rankSelect.setLocation(180, 75);
        rankSelect.setSize(180, 30);
        rankSelect.setForeground(Color.BLACK); // Mαύρο χρώμα για την ετικέτα
        rankSelect.setBackground(Color.LIGHT_GRAY); // Ανοιχτό γκρι χρώμα για το φόντο του πίνακα
        rankSelect.setFont(new Font("Serif", Font.BOLD, 26));

        label2.setLocation(40, 120);
        label2.setSize(180, 30);
        label2.setForeground(Color.GREEN); // Πράσινο χρώμα για την ετικέτα
        label2.setFont(new Font("Serif", Font.BOLD, 20));

        commentArea.setLocation(40, 130);
        commentArea.setForeground(Color.BLACK); // Mαύρο χρώμα για τα γράμματα
        commentArea.setBackground(Color.LIGHT_GRAY); // Ανοιχτό γκρι χρώμα για το φόντο του πίνακα
        commentArea.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 20));
        commentArea.setLineWrap(true);

        JScrollPane scrollPane = new JScrollPane(commentArea, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS ,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        scrollPane.setBounds(40, 150, 470, 150);
        scrollPane.getViewport().setBackground(Color.LIGHT_GRAY);

        // Βάζει αποστάσεις στο κείμενο μέσα στο text area
        commentArea.setBorder(BorderFactory.createCompoundBorder(
                commentArea.getBorder(),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));


        label3.setLocation(40, 320);
        label3.setSize(180, 30);
        label3.setForeground(Color.GREEN); // Πράσινο χρώμα για την ετικέτα
        label3.setFont(new Font("Serif", Font.BOLD, 20));

        otherCommentsArea.setLocation(40, 350);
        otherCommentsArea.setForeground(Color.BLACK); // Mαύρο χρώμα για τα γράμματα
        otherCommentsArea.setBackground(Color.LIGHT_GRAY); // Ανοιχτό γκρι χρώμα για το φόντο του πίνακα
        otherCommentsArea.setFont(new Font("Serif",Font.BOLD | Font.ITALIC , 20));
        otherCommentsArea.setLineWrap(true);
        otherCommentsArea.setEditable(false); // Απενεργοποίηση της δυνατότητας επεξεργασίας

        JScrollPane scrollPane2 = new JScrollPane(otherCommentsArea, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS ,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        scrollPane2.setBounds(40, 350, 470, 150);
        scrollPane2.getViewport().setBackground(Color.LIGHT_GRAY);

        // Βάζει αποστάσεις στο κείμενο μέσα στο text area
        otherCommentsArea.setBorder(BorderFactory.createCompoundBorder(
                otherCommentsArea.getBorder(),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));

        // BackButton
        backButton.setSize(150, 60);
        backButton.setBackground(Color.GREEN);
        backButton.setFont(new Font("Serif", Font.BOLD, 20));
        backButton.setLocation(590, 440);
        backButton.addActionListener(new RankingFrame.ButtonListener()); // Σύνδεση κουμπιού με τον ActionListener

        // Κουμπάκι καταχώρησης αξιολόγησης
        addButton.setSize(150, 60);
        addButton.setBackground(Color.GREEN);
        addButton.setFont(new Font("Serif", Font.BOLD, 20));
        addButton.setLocation(590, 240);
        addButton.addActionListener(new RankingFrame.ButtonListener()); // Σύνδεση κουμπιού με τον ActionListener

        // Panel
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        panel.add(title);
        panel.add(label1);
        panel.add(labelAvg);
        panel.add(label2);
        panel.add(rankSelect);
        panel.add(backButton);
        panel.add(label3);
        panel.add(scrollPane);
        this.setContentPane(panel);
        panel.add(scrollPane2);
        panel.add(addButton);
        this.setVisible(true);

        showOtherComments();
    }

    private void showOtherComments(){
        int mo = 0;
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
        String allComments = "";
        for(Ranking ranking:rankings){
            if(!ranking.getComment().isEmpty()) {
                allComments += "➼ Ο χρήστης " + ranking.getUser().getName() + " σχολίασε:\n";
                allComments += ranking.getComment() + "\n";
            }
        }
        // Ο μέσος όρος βαθμολογίας
        showAvg(mo);
        otherCommentsArea.setText(allComments);

    }

    private void showAvg(int x){
        labelAvg.setText("Μέση βαθμολογία:");
        if(x==0) {
            labelAvg.setText(labelAvg.getText() + " -");
        } else {
            for (int i = 0; i < x; i++) {
                labelAvg.setText(labelAvg.getText() + "★");
            }
        }
    }



    class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {

            if (event.getSource() == backButton) {
                dispose();
                parent.setVisible(true);
            } else if (event.getSource() == addButton) {
                // Τα σχόλια του χρήστη
                String comment = commentArea.getText();
                // H βαθμολογία του χρήστη
                int rank = rankSelect.getSelectedIndex() + 1;
                // Δημιουργία του ranking
                Ranking ranking = new Ranking(MainFrame.user, object, rank);
                ranking.setComment(comment);
                // Προσθήκη του ranking στο τραγούδι ή καλλιτέχνη ή αλμπουμ
                if (object instanceof Song){
                    ((Song)object).addRanking(ranking);

                } else  if (object instanceof api.Artist){
                    ((api.Artist)object).addRanking(ranking);
                } else  if (object instanceof api.Album){
                    ((api.Album)object).addRanking(ranking);
                }
                MediaOperations.storeMedia(MediaOperations.listOfArtists, MediaOperations.MEDIA_FILE);

                showOtherComments();
                // Καθαρισμός σχολίου
                commentArea.setText("");
            }

        }
    }

}
