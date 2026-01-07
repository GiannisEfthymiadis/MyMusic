package api;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
/**
 * Η κλάση Artist aναπαριστά έναν καλλιτέχνη.
 */
public class Artist implements Serializable {

    private String name;
    private String nationality;
    private Date birthDate;
    private ArrayList<Song> songs;
    private ArrayList<Album> albums;
    // Ιδιότητα που δηλώνει αν πρόκειται για group ή όχι
    private boolean isGroup = false;
    // Τα μέλη του συγκροτήματος, αν είναι συγκρότημα
    private ArrayList<String> members = new ArrayList<>();

    // Λίστα με αξιολογήσεις
    private ArrayList<Ranking> rankings = new ArrayList<>();
    /**
     * Κατασκευαστής που δημιουργεί έναν νέο καλλιτέχνη με κενές λίστες τραγουδιών και άλμπουμ.
     * @param name Το όνομα του καλλιτέχνη.
     * @param nationality Η υπηκοότητα του καλλιτέχνη.
     * @param birthDate Η ημερομηνία γέννησης του καλλιτέχνη.
     */
    public Artist(String name, String nationality, Date birthDate) {
        this.name = name;
        this.nationality = nationality;
        this.birthDate = birthDate;
        this.songs = new ArrayList<>(); //Λίστα με τα τραγούδια του καλλιτέχνη
        this.albums = new ArrayList<>(); //Λίστα με τα άλμπουμ του καλλιτέχνη
    }


    //Getters


    /**
     * Επιστρέφει το όνομα του καλλιτέχνη.
     * @return Το όνομα του καλλιτέχνη.
     */
    public String getName() {
        return name;
    }

    /**
     * Επιστρέφει την υπηκοότητα του καλλιτέχνη.
     * @return Η υπηκοότητα του καλλιτέχνη.
     */
    public String getNationality() {
        return nationality;
    }

    /**
     * Επιστρέφει την ημερομηνία γέννησης του καλλιτέχνη.
     * @return Η ημερομηνία γέννησης του καλλιτέχνη.
     */
    public Date getBirthDate() {
        return birthDate;
    }

    /**
     * Επιστρέφει τα τραγούδια του καλλιτέχνη.
     * @return Τα τραγούδια του καλλιτέχνη.
     */
    public ArrayList<Song> getSongs() {
        return songs;
    }

    /**
     * Επιστρέφει τα άλμπουμ του καλλιτέχνη.
     * @return Τα άλμπουμ του καλλιτέχνη.
     */
    public ArrayList<Album> getAlbums() {
        return albums;
    }


    //Setters


    /**
     * Θέτει το όνομα του καλλιτέχνη.
     * @param name Το όνομα του καλλιτέχνη.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Θέτει την υπηκοότητα του καλλιτέχνη.
     * @param nationality Η υπηκοότητα του καλλιτέχνη.
     */
    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    /**
     * Θέτει την ημερομηνία γέννησης του καλλιτέχνη.
     * @param birthDate
     */
    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    /**
     * Θέτει τα τραγούδια του καλλιτέχνη.
     * @param songs Τα τραγούδια του καλλιτέχνη.
     */
    public void setSongs(ArrayList<Song> songs) {
        this.songs = songs;
    }

    /**
     * Θέτει τα άλμπουμ του καλλιτέχνη.
     * @param albums Τα άλμπουμ του καλλιτέχνη.
     */
    public void setAlbums(ArrayList<Album> albums) {
        this.albums = albums;
    }


    //Others


    /**
     * Προσθέτει ένα τραγούδι στη λίστα με τα τραγούδια.
     * @param song Το τραγούδι που θα προστεθεί στη λίστα με τα τραγούδια.
     */
    public void addSong(Song song) {
        this.songs.add(song);
    }

    /**
     * Προσθέτει ένα άλμπουμ στη λίστα με τα άλμπουμ.
     * @param album Το άλμπουμ που θα προστεθεί στη λίστα με τα άλμπουμ.
     */
    public void addAlbum(Album album){
        this.albums.add(album);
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

    // Μέθοδος που αφαιρεί ένα τραγούδι από τη λίστα των τραγουδιών του καλλιτέχνη
    public void removeSong(Song song){
        songs.remove(song);
    }

    // Μέθοδος που αφαιρεί ένα album από τη λίστα των albums του καλλιτέχνη
    public void removeAlbum(Album album){
        albums.remove(album);
    }

    // Μέθοδος για τη δήλωση συγκροτήματος (group)
    public void setGroup(boolean value){
        isGroup = value;
    }

    // Μέθοδος για τον έλεγχο αν πρόκειται για συγκρότημα
    public boolean getGroup(){
        return isGroup;
    }

    // Μέθοδος που επιστρέφει τα μέλη ενός group
    public ArrayList<String> getMembers(){
        return members;
    }

    public void addMember(String member){
        members.add(member);
    }
}

