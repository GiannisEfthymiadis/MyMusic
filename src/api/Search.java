package api;

import java.util.ArrayList;

public class Search {
    private String searchText; // Το κείμενο αναζήτησης που εισάγεται από τον χρήστη
    // type=1 για αναζήτηση τραγουδιών,
    // type=2 για αναζήτηση άλμπουμ,
    // type=3 για αναζήτηση καλλιτεχνών
    private int type;

    // Constructor: Αρχικοποιεί τα πεδία searchText και type
    public Search(int type, String searchText) {
        this.searchText = processText(searchText); // Ορισμός του κειμένου αναζήτησης
        this.type = type; // Ορισμός του τύπου αναζήτησης (τραγούδια, άλμπουμ, καλλιτέχνες)
    }

    // Μέθοδος που παίρνει ένα κέιμενο και μετατρέπει τα γράμματα σε μικρά
    // και αφαιρεί τους τόνους
    private String processText(String str){
        // Μετατροπή σε μικρά γράμματα
        String newStr = str.toLowerCase();
        // Αφαίρεση τόνων
        newStr = newStr.replace('ά', 'α');
        newStr = newStr.replace('έ', 'ε');
        newStr = newStr.replace('ό', 'ο');
        newStr = newStr.replace('ί', 'ι');
        newStr = newStr.replace('ή', 'η');
        newStr = newStr.replace('ύ', 'υ');
        newStr = newStr.replace('ώ', 'ω');
        return newStr;
    }

    /**
     * Μέθοδος αναζήτησης που βασίζεται στο κείμενο που εισήγαγε ο χρήστης και τον τύπο αντικειμένου.
     * @return Επιστρέφει μια λίστα αντικειμένων που αντιστοιχούν στην αναζήτηση
     */
    public ArrayList<Object> doSearch() {
        ArrayList<Object> list = new ArrayList(); // Δημιουργία κενής λίστας για αποθήκευση αποτελεσμάτων

        // Έλεγχος για αναζήτηση τραγουδιών
        if (type == 1) {
            // Διατρέχουμε τη λίστα τραγουδιών
            for (Song song : MediaOperations.listOfSongs) {
                // Αν το κείμενο αναζήτησης είναι κενό ή αν ο τίτλος του τραγουδιού περιέχει το κείμενο αναζήτησης
                if (searchText.isEmpty() || processText(song.getTitle()).contains(searchText)) {
                    list.add(song); // Προσθήκη του τραγουδιού στη λίστα αποτελεσμάτων
                }
            }
        }
        // Έλεγχος για αναζήτηση άλμπουμ
        else if (type == 2) {
            // Διατρέχουμε τη λίστα άλμπουμ
            for (Album album : MediaOperations.listOfAlbums) {
                // Αν το κείμενο αναζήτησης είναι κενό ή αν το όνομα του άλμπουμ περιέχει το κείμενο αναζήτησης
                if (searchText.isEmpty() || processText(album.getName()).contains(searchText)) {
                    list.add(album); // Προσθήκη του άλμπουμ στη λίστα αποτελεσμάτων
                }
            }
        }
        // Έλεγχος για αναζήτηση καλλιτεχνών
        else {    // type=3
            // Διατρέχουμε τη λίστα καλλιτεχνών
            for (Artist artist : MediaOperations.listOfArtists) {
                // Αν το κείμενο αναζήτησης είναι κενό ή αν το όνομα του καλλιτέχνη περιέχει το κείμενο αναζήτησης
                if (searchText.isEmpty() || processText(artist.getName()).contains(searchText)) {
                    list.add(artist); // Προσθήκη του καλλιτέχνη στη λίστα αποτελεσμάτων
                }
            }
        }

        return list; // Επιστρέφει τη λίστα με τα αποτελέσματα αναζήτησης
    }

}
