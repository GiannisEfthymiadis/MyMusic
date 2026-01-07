package api;


import java.util.ArrayList;

/**
 * Η κλάση Song αναπαριστά ένα τραγούδι.
 */
public class Song extends Favourites {

    private String title;
    private String lyrics;
    private int year;
    private String duration;
    private Artist artist;
    private String composer;
    private String lyricist;
    private String filename;
    private Album album;
    private String url;
    // Ονόματα καλιτεχνών που συμμετέχουν στην εκτέλεση του τραγουδιού
    private ArrayList<String> participations = new ArrayList<>();

    // Λίστα με αξιολογήσεις
    private ArrayList<Ranking> rankings = new ArrayList<>();

    /**
     * Κατασκευαστής που δέχεται τίτλο, στίχους, έτος κυκλοφορίας και διάρκεια.
     * @param title Ο τίτλος του τραγουδιού.
     * @param lyrics Οι στίχοι του τραγουδιού.
     * @param year Το έτος κυκλοφορίας του τραγουδιού.
     * @param duration Η διάρκεια του τραγουδιού.
     * @param artist Ο καλλιτέχνης του τραγουδιού.
     * @param composer Ο συνθέτης του τραγουδιού.
     * @param lyricist Ο στιχουργός του τραγουδιού.
     * @param filename Το όνομα του αρχείου.
     * @param album Το άλμπουμ στο οποίο ανήκει το τραγούδι.
     */
    public Song(String title, String lyrics, int year, String duration,Artist artist,String composer,String lyricist, String filename, Album album) {
        this.title = title;
        this.lyrics = lyrics;
        this.year = year;
        this.duration = duration;
        this.artist = artist;
        this.composer = composer;
        this.lyricist = lyricist;
        this.filename = filename;
        this.album = album;
    }


    //Getters


    /**
     * Επιστρέφει τον τίτλο του τραγουδιού.
     * @return Ο τίτλος του τραγουδιού.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Επιστρέφει τους στίχους του τραγουδιού.
     * @return Οι στίχοι του τραγουδιού.
     */
    public String getLyrics() {
        return lyrics;
    }

    /**
     * Επιστρέφει το έτος κυκλοφορίας του τραγουδιού.
     * @return Το έτος κυκλοφορίας του τραγουδιού.
     */
    public int getYear() {
        return year;
    }

    /**
     * Επιστρέφει τη διάρκεια του τραγουδιού.
     * @return Η διάρκεια του τραγουδιού.
     */
    public String getDuration() {
        return duration;
    }

    /**
     * Επιστέφει τον καλλιτέχνη του τραγουδιού
     * @return Ο καλλιτέχνης του τραγουδιού
     */
    public Artist getArtist() {
        return artist;
    }

    /**
     * Επιστρέφει τον συνθέτη του τραγουδιού.
     * @return Ο συνθέτης του τραγουδιού.
     */
    public String getComposer() {
        return composer;
    }

    /**
     * Επιστρέφει τον στιχουργό του τραγουδιού.
     * @return Ο στιχουργός του τραγουδιού.
     */
    public String getLyricist() {
        return lyricist;
    }

    /**
     * Επιστρέφει το όνομα του αρχείου.
     * @return Το όνομα του αρχείου.
     */
    public String getFilename(){
        return filename;
    }
    /**
     * Επιστρέφει το άλμπουμ στο οποίο ανήκει το τραγούδι.
     * @return Το άλμπουμ στο οποίο ανήκει το τραγούδι.
     */
    public Album getAlbum() {
        return album;
    }

    public String getUrl() {
        return url;
    }

    //Setters


    /**
     * Θέτει τον τίτλο του τραγουδιού.
     * @param title Ο τίτλος του τραγουδιού.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Θέτει τους στίχους του τραγουδιού.
     * @param lyrics Οι στίχοι του τραγουδιού.
     */
    public void setLyrics(String lyrics) {
        this.lyrics = lyrics;
    }

    /**
     * Θέτει το έτος κυκλοφορίας του τραγουδιού.
     * @param year Το έτος κυκλοφορίας του τραγουδιού.
     */
    public void setYear(int year) {
        this.year = year;
    }

    /**
     * Θέτει τη διάρκεια του τραγουδιού.
     * @param duration Η διάρκεια του τραγουδιού.
     */
    public void setDuration(String duration) {
        this.duration = duration;
    }

    /**
     * Θέτει τον καλλιτέχνη του τραγουδιού.
     * @param artist Ο καλλιτέχνης του τραγουδιού.
     */
    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    /**
     * Θέτει τον συνθέτη του τραγουδιού.
     * @param Composer Ο συνθέτης του τραγουδιού.
     */
    public void setComposer(String Composer) {
        this.composer = composer;
    }

    /**
     * Θέτει τον στιχουργό του τραγουδιού.
     * @param Lyricist Ο στιχουργός του τραγουδιού.
     */
    public void setLyricist(String Lyricist) {
        this.lyricist = lyricist;
    }

    /**
     * Θέτει το όνομα του αρχείου.
     * @param filename Το όνομα του αρχείου που θα οριστεί.
     */
    public void setFilename(String filename) {
        this.filename = filename;
    }

    /**
     * Θέτει το άμπλουμ στο οποίο ανήκει το τραγούδι.
     * @param album Το άμπλουμ στο οποίο ανήκει το τραγούδι.
     */
    public void setAlbum(Album album) {
        this.album = album;
    }

    public void setUrl(String url) {
        this.url = url;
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

    // Προσθήκη άλλου τραγουδιστή που συμμετέχει στο τραγου΄δι
    public void addParticipant(String name){
        this.participations.add(name);
    }

    // Μέθοδος που επιστρέφει τους συμμετέχοντες
    public ArrayList<String> getParticipations(){
        return participations;
    }
}
