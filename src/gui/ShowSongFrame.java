package gui;

import api.UserOperations;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javazoom.jl.player.*;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;

/**
 * Frame για την προβολή τραγουδιών
 */
public class ShowSongFrame extends JFrame {
    private String FILENAME = "Song_";
    public String infoString = "Τίτλος τραγουδιού: ";
    private JLabel titleLabel=new JLabel("");
    private JLabel yearLabel=new JLabel("Έτος κυκλοφορίας:");
    private JLabel durationLabel=new JLabel("Διάρκεια:");
    private JLabel artistLabel=new JLabel("Καλλιτέχνης:");
    private static Player playMP3 = null;
    private static boolean playing = false;
    private JLabel composerLabel=new JLabel("Συνθέτης:");
    private JLabel lyricistLabel=new JLabel("Στιχουργός:");
    private JLabel albumLabel=new JLabel("Άλμπουμ:");
    private JLabel lyricisLabel=new JLabel("Στίχοι:");
    private JButton listenButton=new JButton("Play");
    private JLabel urlLabel=new JLabel("URL: ");

    private JButton rankingButton= new JButton("Αξιολόγηση");
    private JButton backButton= new JButton("Πίσω");
    private JButton exportButton= new JButton("Εξαγωγή");
    private JPanel panel = new JPanel();

    private JTextArea lyricsArea = new JTextArea("");


    // Ο τίτλος του τραγουδιού ή το όνομα του album ή του καλλιτέχνη
    private String value;

    private JFrame parent;

    private api.Artist artist;
    private api.Album album;

    private static api.Song song;

    /**
     * Κατασκευαστής του ShowSongFrame
     */
    public ShowSongFrame(String value, api.Album album, api.Artist artist, JFrame parent) {
        this.value = value;

        this.artist = artist;
        this.album = album;
        this.parent = parent;
        // Size
        this.setTitle("MyMusic-ShowSong");
        this.setSize(800, 600); // Διαστάσεις του frame
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);

        // Τοποθετεί το παράθυρο στο κέντρο της οθόνης
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int centerX = (int) ((screenSize.getWidth() - this.getWidth()) / 2);
        int centerY = (int) ((screenSize.getHeight() - this.getHeight()) / 2);
        this.setLocation(centerX, centerY);

        // Αναζήτηση του τραγουδιού με βάση τον τίτλο
        api.Search search = new api.Search(1, value);

        ArrayList<Object> listOfObjects = search.doSearch();
        for(Object object: listOfObjects){
            if(((api.Song)object).getTitle().equals(value)){
                song = (api.Song)object;
            }
        }

        //Label-Τίτλος τραγουδιού
        titleLabel.setText(value);
        titleLabel.setSize(550, 40);
        titleLabel.setForeground(Color.GREEN);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 30));

        // Υπολογισμός κεντρικής θέσης για το titleLabel
        int frameWidth = this.getWidth();
        int labelWidth = titleLabel.getPreferredSize().width;
        int labelX = (frameWidth - labelWidth) / 2; // Υπολογισμός x για να είναι στη μέση
        titleLabel.setLocation(labelX, 10); // Οριζόντια κεντραρισμένο, 10 pixels από το πάνω μέρος

        FILENAME += song.getTitle() + ".txt";
        infoString += song.getTitle() + "\n";
        infoString += "Καλλιτέχνης: " + song.getArtist().getName() + "\n";

        //Label-Καλλιτέχνης του τραγουδιού
        artistLabel.setSize(550, 30);
        artistLabel.setLocation(30, 50); // Κέντρο πάνω από τον πίνακα
        artistLabel.setForeground(Color.GREEN);
        artistLabel.setFont(new Font("Serif", Font.BOLD, 20));
        artistLabel.setText(artistLabel.getText() + " " + song.getArtist().getName());
        for (String name:song.getParticipations()){
            artistLabel.setText(artistLabel.getText() + ", "+name);
            infoString += artistLabel.getText() + ", "+name + "\n";
        }

        //Label-Διάρκεια του τραγουδιού
        durationLabel.setSize(550, 30);
        durationLabel.setLocation(30, 80); // Κέντρο πάνω από τον πίνακα
        durationLabel.setForeground(Color.GREEN);
        durationLabel.setFont(new Font("Serif", Font.BOLD, 20));
        durationLabel.setText(durationLabel.getText() + " " + song.getDuration());
        infoString += "Διάρκεια: " + song.getDuration() + "\n";

        //Label-Έτος κυκλοφορίας τραγουδιού
        yearLabel.setSize(550, 30);
        yearLabel.setLocation(30, 110); // Κέντρο πάνω από τον πίνακα
        yearLabel.setForeground(Color.GREEN);
        yearLabel.setFont(new Font("Serif", Font.BOLD, 20));
        yearLabel.setText(yearLabel.getText() + " " + song.getYear());
        infoString += "Έτος κυκλοφορίας: " + song.getYear() + "\n";

        //Label-Συνθέτης του τραγουδιού
        composerLabel.setSize(750, 30);
        composerLabel.setLocation(30, 140); // Κέντρο πάνω από τον πίνακα
        composerLabel.setForeground(Color.GREEN);
        composerLabel.setFont(new Font("Serif", Font.BOLD, 20));
        composerLabel.setText(composerLabel.getText() + " " + song.getComposer());
        infoString += "Συνθέτης: " + song.getComposer() + "\n";

        //Label-Στιχουργός του τραγουδιού
        lyricistLabel.setSize(750, 30);
        lyricistLabel.setLocation(30, 170); // Κέντρο πάνω από τον πίνακα
        lyricistLabel.setForeground(Color.GREEN);
        lyricistLabel.setFont(new Font("Serif", Font.BOLD, 20));
        lyricistLabel.setText(lyricistLabel.getText() + " " + song.getLyricist());
        infoString += "Στιχουργός: " + song.getLyricist() + "\n";

        urlLabel.setSize(550, 30);
        urlLabel.setLocation(30, 530); // Κέντρο πάνω από τον πίνακα
        urlLabel.setForeground(Color.GREEN);
        urlLabel.setFont(new Font("Serif", Font.BOLD, 20));
        if(song.getUrl() == null) {
            urlLabel.setText(urlLabel.getText() + "-");
            infoString += "URL: -\n";
        } else {
            urlLabel.setText(urlLabel.getText() + " " + song.getUrl());
            infoString += "URL: " + song.getUrl() + "\n";
        }

        urlLabel.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    Desktop.getDesktop().browse(new URI(song.getUrl()));
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Το URL δεν λειτουργεί");
                }
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                if(song.getUrl() != null) {
                    urlLabel.setText("<html>URL: " + "<a href='' style='color:red'>" + song.getUrl() + "</a></html>");
                }
                Cursor cursor = new Cursor(Cursor.HAND_CURSOR);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                // the mouse has exited the label
                urlLabel.setText("URL: " + song.getUrl());
            }


        });

        //Label-Άλμπουμ του τραγουδιού
        albumLabel.setSize(550, 30);
        albumLabel.setLocation(30, 200); // Κέντρο πάνω από τον πίνακα
        albumLabel.setForeground(Color.GREEN);
        albumLabel.setFont(new Font("Serif", Font.BOLD, 20));
        if(song.getAlbum() == null){
            albumLabel.setText(albumLabel.getText() + " Single");
            infoString += "Άλμπουμ: Single\n";
        } else {
            albumLabel.setText(albumLabel.getText() + " " + song.getAlbum().getName());
            infoString += "Άλμπουμ: " + song.getAlbum().getName() + "\n";
        }

        //Label-Στίχοι του τραγουδιού
        lyricisLabel.setSize(550, 30);
        lyricisLabel.setLocation(30, 230); // Κέντρο πάνω από τον πίνακα
        lyricisLabel.setForeground(Color.GREEN);
        lyricisLabel.setFont(new Font("Serif", Font.BOLD, 20));
        infoString += "\nΣτίχοι:\n" + song.getLyrics();

        //Lyrics Area
        lyricsArea.setText(song.getLyrics());
        JScrollPane scrollPane = new JScrollPane( lyricsArea,
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS ,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        scrollPane.setBounds(30,270, 500,250);
        lyricsArea.setCaretPosition(0);
        lyricsArea.setEditable(false);
        lyricsArea.setFont(new Font("Serif", Font.BOLD, 18));
        lyricsArea.setBackground(Color.LIGHT_GRAY); // Χρώμα φόντου πίνακα
        // Βάζει αποστάσεις στο κείμενο μέσα στο text area
        lyricsArea.setBorder(BorderFactory.createCompoundBorder(
                lyricsArea.getBorder(),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));

        // ListenButton
        listenButton.setSize(150, 60);
        listenButton.setBackground(Color.GREEN);
        listenButton.setFont(new Font("Serif", Font.BOLD, 20));
        listenButton.setLocation(600, 270);
        listenButton.addActionListener(new ButtonListener());

        // RankingButton
        rankingButton.setSize(150, 60);
        rankingButton.setBackground(Color.GREEN);
        rankingButton.setFont(new Font("Serif", Font.BOLD, 20));
        rankingButton.setLocation(600, 365);
        rankingButton.addActionListener(new ButtonListener());

        // BackButton
        backButton.setSize(150, 60);
        backButton.setBackground(Color.GREEN);
        backButton.setFont(new Font("Serif", Font.BOLD, 20));
        backButton.setLocation(600, 460);
        backButton.addActionListener(new ButtonListener()); // Σύνδεση κουμπιού με τον ActionListener

        // ExportButton
        exportButton.setSize(150, 60);
        exportButton.setBackground(Color.GREEN);
        exportButton.setFont(new Font("Serif", Font.BOLD, 20));
        exportButton.setLocation(600, 170);
        exportButton.addActionListener(new ButtonListener());

        // Panel
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        panel.add(titleLabel);
        panel.add(artistLabel);
        // panel.add(artistNameLabel);
        panel.add(yearLabel);
        panel.add(durationLabel);
        panel.add(composerLabel);
        panel.add(lyricistLabel);
        panel.add(albumLabel);
        panel.add(lyricisLabel);
        panel.add(listenButton);
        panel.add(rankingButton);
        panel.add(backButton);
        panel.add(scrollPane);
        panel.add(exportButton);
        panel.add(urlLabel);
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

            if (event.getSource() == listenButton) {
                System.out.println("Playing "+song.getFilename());
                try{
                    if(!playing) {
                        FileInputStream fis = new FileInputStream(song.getFilename());
                        playMP3 = new Player(fis);
                        // Δημιουργία thread για να παίζει στο background
                        new Thread() {
                            @Override
                            public void run() {
                                try {
                                    playMP3.play();

                                } catch (Exception ex) {
                                    JOptionPane.showMessageDialog(null, "Σφάλμα κατά την αναπαραγωγή.");
                                }
                            }
                        }.start();
                        listenButton.setText("Stop");
                        backButton.setVisible(false);
                        playing = true;
                    } else {
                        playMP3.close();
                        listenButton.setText("Play");
                        playing = false;
                        backButton.setVisible(true);
                    }

                }  catch(Exception e){
                    System.out.println(e);
                }

            } else if (event.getSource() == rankingButton) {
                RankingFrame rf = new RankingFrame(ShowSongFrame.song,ShowSongFrame.this);
                setVisible(false);
            } else if (event.getSource()==backButton) {
                playing = false;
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
