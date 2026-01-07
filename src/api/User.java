package api;

import java.io.Serializable;

/**
 * Αναπαριστά έναν χρήστη.
 */
public class User implements Serializable {

    private String name;
    private String email;
    private String password;
    private Favourites favourites;
    // Ιδιότητα που δηλώνει αν ένας χρήστης είναι admin
    private boolean admin = false;

    /**
     * Κατασκευαστής που δημιουργεί έναν νέο χρήστη.

     * @param name Το όνομα του χρήστη.
     * @param email Το email του χρήστη.
     * @param password Ο κωδικός πρόσβασης του χρήστη.
     * @param favourites Τα αγαπημένα του χρήστη.
     */
    public User(String name,String email, String password, Favourites favourites) {
        this.name=name;
        this.email = email;
        this.password = password;
        this.favourites = favourites;
    }

    // Μέθοδος για να δηλώσουμε ότι κάποιος είναι admin
    public void setAdmin(){
        admin = true;
    }
    //Getters
    public boolean isAdmin(){
        return admin;
    }

    /**
     * Επιστρέφει το όνομα του χρήστη.
     * @return Το όνομα του χρήστη.
     */
    public String getName() {
        return name;
    }

    /**
     * Επιστρέφει το email του χρήστη.
     * @return Το email του χρήστη.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Επιστρέφει τον κωδικό πρόσβασης του χρήστη.
     * @return Ο κωδικός πρόσβασης του χρήστη.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Επιστρέφει τα αγαπημένα του χρήστη.
     * @return Τα αγαπημένα του χρήστη.
     */
    public Favourites getFavourites() {
        return favourites;
    }


    //Setters


    /**
     * Θέτει το όνομα του χρήστη.
     * @param name Το όνομα του χρήστη.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Θέτει το email του χρήστη.
     * @param email Το email του χρήστη.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Θέτει τον κωδικό πρόσβασης του χρήστη.
     * @param password Ο κωδικός πρόσβασης του χρήστη.
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Θέτει τα αγαπημένα του χρήστη.
     * @param favourites Τα αγαπημένα του χρήστη.
     */
    public void setFavourites(Favourites favourites) {
        this.favourites = favourites;
    }

    // Λειτουργία για την προσθήκη αγαπημένου τραγουδιού
    public void addFavouriteSong(Song song){
        favourites.addFavouriteSong(song);
    }

    // Λειτουργία για την αφαίρεση αγαπημένου τραγουδιού
    public void removeFavouriteSong(Song song){
        favourites.removeFavouriteSong(song);
    }

    // Λειτουργία για την προσθήκη αγαπημένου album
    public void addFavouriteAlbum(Album album){
        favourites.addFavouriteAlbum(album);
    }

    // Λειτουργία για την αφαίρεση αγαπημένου album
    public void removeFavouriteAlbum(Album album){
        favourites.removeFavouriteAlbum(album);
    }

    // Λειτουργία για την προσθήκη αγαπημένου καλλιτέχνη
    public void addFavouriteArtist(Artist artist){
        favourites.addFavouriteArtist(artist);
    }

    // Λειτουργία για την αφαίρεση αγαπημένου καλλιτέχνη
    public void removeFavouriteArtist(Artist artist){
        favourites.removeFavouriteArtist(artist);
    }

    // Έλεγχος για αγαπημένο τραγούδι
    public boolean checkFavouriteSong(Song song){
        return favourites.checkFavouriteSong(song);
    }

    // Έλεγχος για αγαπημένο αλμπουμ
    public boolean checkFavouriteAlbum(Album album){
        return favourites.checkFavouriteAlbum(album);
    }

    // Έλεγχος για αγαπημένο καλλιτέχνη
    public boolean checkFavouriteArtist(Artist artist){
        return favourites.checkFavouriteArtist(artist);
    }
}

