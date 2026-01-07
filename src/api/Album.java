package api;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Η κλάση Album αναπαριστά ένα άλμπουμ.
 */
public class Album implements Serializable {

    private String name;
    private Artist artist;
    private int year;
    private ArrayList<Song> songs;
    // Λίστα με αξιολογήσεις
    private ArrayList<Ranking> rankings = new ArrayList<>();
    /**
     * Κατασκευαστής που δημιουργεί ένα νέο άλμπουμ με κενή λίστα τραγουδιών.
     * @param name Το όνομα του άλμπουμ.
     * @param artist Ο καλλιτέχνης του άλμπουμ.
     * @param year Το έτος κυκλοφορίας του άλμπουμ.
     */
    public Album(String name, Artist artist, int year) {
        this.name = name;
        this.artist = artist;
        this.year = year;
        this.songs = new ArrayList<>(); //Λίστα με τα τραγούδια του άλμπουμ
    }


    //Getters


    /**
     * Επιστρέφει το όνομα του άλμπουμ.
     * @return Το όνομα του άλμπουμ.
     */
    public String getName() {
        return name;
    }

    /**
     * Επιστρέφει τον καλλιτέχνη του άλμπουμ.
     * @return Ο καλλιτέχνης του άλμπουμ.
     */
    public Artist getArtist() {
        return artist;
    }

    /**
     * Επιστρέφει το έτος κυκλοφορίας του άλμπουμ.
     * @return Το έτος κυκλοφορίας του άλμπουμ.
     */
    public int getYear() {
        return year;
    }

    /**
     * Επιστρέφει τα τραγούδια του άλμπουμ.
     * @return Τα τραγούδια του άλμπουμ.
     */
    public ArrayList<Song> getSongs() {
        return songs;
    }

    /**
     * Θέτει το όνομα του άλμπουμ.
     * @param name Το όνομα του άλμπουμ.
     */


    //Setters


    public void setName(String name) {
        this.name = name;
    }

    /**
     * Θέτει τον καλλιτέχνη του άλμπουμ.
     * @param artist Ο καλλιτέχνης του άλμπουμ.
     */
    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    /**
     * Θέτει το έτος κυκλοφορίας του άλμπουμ.
     * @param year Το έτος κυκλοφορίας του άλμπουμ.
     */
    public void setYear(int year) {
        this.year = year;
    }

    /**
     * Θέτει τα τραγούδια του άλμπουμ.
     * @param songs Τα τραγούδια του άλμπουμ.
     */
    public void setSongs(ArrayList<Song> songs) {
        this.songs = songs;
    }


    //Others


    /**
     * Προσθέτει ένα τραγούδι στο άλμπουμ.
     * @param song Το τραγούδι που θα προστεθεί στο άλμπουμ.
     */
    public void addSong(Song song) {
        this.songs.add(song);
    }

    public ArrayList<Ranking> getRankings(){
        return rankings;
    }

    public void addRanking(Ranking ranking){
        for(Ranking r:rankings){
            if(r.getUser().getName().equals(ranking.getUser().getName())){
                r.setRank(ranking.getRank());
            }
        }
        rankings.add(ranking);
    }

    public float getAverage(){
        float sum = 0;
        for(Ranking ranking:rankings){
            sum += ranking.getRank();
        }
        if(rankings.size() != 0)
            return sum / rankings.size();
        else
            return 0;
    }

    // Μέθοδος που αφαιρεί ένα τραγούδι από τη λίστα των τραγουδιών του αλμπουμ
    public void removeSong(Song song){
        songs.remove(song);
    }
}

