package api;
import java.io.Serializable;
import java.util.ArrayList;

/**
 * Η κλάση Favourites αναπαριστά τα αγαπημένα τραγούδια, τους αγαπημένους καλλιτέχνες και τα αγαπημένα άλμπουμ.
 */
public  class Favourites implements Serializable {

    protected ArrayList<Song> favouriteSongs;
    protected ArrayList<Artist> favouriteArtists;
    protected ArrayList<Album> favouriteAlbums;

    /**
     * Κατασκευαστής που δημιουργεί κενές λίστες αγαπημένων τραγουδιών, καλλιτεχνών και άλμπουμ.
     */
    public Favourites() {
        this.favouriteSongs = new ArrayList<>(); //Λίστα με τα αγαπημένα τραγούδια
        this.favouriteArtists = new ArrayList<>(); //Λίστα με τους αγαπημένους καλλιτέχνες
        this.favouriteAlbums = new ArrayList<>(); //Λίστα με τα αγαπημένα άλμπουμ
    }


    //Getters


    /**
     * Επιστρέφει τα αγαπημένα τραγούδια.
     * @return Τα αγαπημένα τραγούδιa.
     */
    public ArrayList<Song> getFavouriteSongs() {
        return favouriteSongs;
    }

    /**
     * Επιστρέφει τους αγαπημένους καλλιτέχνες.
     * @return Τους αγαπημένους καλλιτέχνες.
     */
    public ArrayList<Artist> getFavouriteArtists() {
        return favouriteArtists;
    }

    /**
     * Επιστρέφει τα αγαπημένα άλμπουμ.
     * @return Τα αγαπημένα άλμπουμ.
     */
    public ArrayList<Album> getFavouriteAlbums() {
        return favouriteAlbums;
    }


    //Setters


    /**
     * Θέτει τα αγαπημένα τραγούδιa.
     * @param favouriteSongs Τα αγαπημένα τραγούδια.
     */

    public void setFavouriteSongs(ArrayList<Song> favouriteSongs) {
        this.favouriteSongs = favouriteSongs;
    }

    /**
     * Θέτει τους αγαπημένους καλλιτέχνες.
     * @param favouriteArtists Οι αγαπημένοι καλλιτέχνες.
     */
    public void setFavouriteArtists(ArrayList<Artist> favouriteArtists) {
        this.favouriteArtists = favouriteArtists;
    }

    /**
     * Θέτει τα αγαπημένα άλμπουμ.
     * @param favouriteAlbums Τα αγαπημένα άλμπουμ.
     */
    public void setFavouriteAlbums(ArrayList<Album> favouriteAlbums) {
        this.favouriteAlbums = favouriteAlbums;
    }

    // Λειτουργία για την προσθήκη αγαπημένου τραγουδιού
    public void addFavouriteSong(Song song){
        favouriteSongs.add(song);
    }

    // Λειτουργία για την αφαίρεση αγαπημένου τραγουδιού
    public void removeFavouriteSong(Song song){
        for(int i=0;i<favouriteSongs.size();i++){
            if(favouriteSongs.get(i).getTitle().equals(song.getTitle())){
                favouriteSongs.remove(i);
            }
        }
    }

    // Λειτουργία για την προσθήκη αγαπημένου αλμπουμ
    public void addFavouriteAlbum(Album album){
        favouriteAlbums.add(album);
    }

    // Λειτουργία για την αφαίρεση αγαπημένου αλμπουμ
    public void removeFavouriteAlbum(Album album){
        for(int i=0;i<favouriteAlbums.size();i++){
            if(favouriteAlbums.get(i).getName().equals(album.getName())){
                favouriteAlbums.remove(i);
            }
        }
    }

    // Λειτουργία για την προσθήκη αγαπημένου καλλιτέχνη
    public void addFavouriteArtist(Artist artist){
        favouriteArtists.add(artist);
    }

    // Λειτουργία για την αφαίρεση αγαπημένου καλλιτέχνη
    public void removeFavouriteArtist(Artist artist){
        for(int i=0;i<favouriteArtists.size();i++){
            if(favouriteArtists.get(i).getName().equals(artist.getName())){
                favouriteArtists.remove(i);
            }
        }
    }

    // Έλεγχος για την ύπαρξη αγαπημένου τραγουδιού
    public boolean checkFavouriteSong(Song song){
        for(Song s:favouriteSongs){
            if(s.getTitle().equals(song.getTitle()))
                return true;
        }
        return false;
    }

    // Έλεγχος για την ύπαρξη αγαπημένου αλμπουμ
    public boolean checkFavouriteAlbum(Album album){
        for(Album a:favouriteAlbums){
            if(a.getName().equals(album.getName()))
                return true;
        }
        return false;

    }// Έλεγχος για την ύπαρξη αγαπημένου καλλιτέχνη
    public boolean checkFavouriteArtist(Artist artist){
        for(Artist a:favouriteArtists){
            if(a.getName().equals(artist.getName()))
                return true;
        }
        return false;
    }
}
