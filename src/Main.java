


import api.MediaOperations;
import api.UserOperations;
import gui.MainFrame;




public class Main {


    public static void main(String[] args) {
        //Η μέθοδος storeInitialUsers καλείται μόνο στην αρχή για εισαγωγή αρχικών δεδομένων
        //ΤΡΕΧΩ ΤΟ ΠΡΟΓΡΑΜΜΑ ΜΙΑ ΦΟΡΑ ΚΑΙ ΜΕΤΑ ΤΗΝ ΑΠΟ ΚΑΤΩ ΓΡΑΜΜΗ ΤΗΝ ΚΑΝΩ ΣΧΟΛΙΟ
        //UserOperations.storeInitialUsers(UserOperations.USER_FILE);
        UserOperations.listOfUsers=UserOperations.readListOfUsers(UserOperations.USER_FILE);
        System.out.println("Αριθμός των χρηστών:"+UserOperations.listOfUsers.size());

        //Η μέθοδος storeInitialMedia καλείται μόνο στην αρχή για εισαγωγή αρχικών δεδομένων
        //ΤΡΕΧΩ ΤΟ ΠΡΟΓΡΑΜΜΑ ΜΙΑ ΦΟΡΑ ΚΑΙ ΜΕΤΑ ΤΗΝ ΑΠΟ ΚΑΤΩ ΓΡΑΜΜΗ ΤΗΝ ΚΑΝΩ ΣΧΟΛΙΟ
        //MediaOperations.storeInitialSongs(MediaOperations.MEDIA_FILE);
        MediaOperations.readMedia(MediaOperations.MEDIA_FILE);
        System.out.println("Αριθμός των τραγουδιών:"+ MediaOperations.listOfSongs.size());
        System.out.println("Αριθμός των άλμπουμ:"+ MediaOperations.listOfAlbums.size());
        System.out.println("Αριθμός καλλιτεχνών:"+ MediaOperations.listOfArtists.size());
        System.out.println("Αριθμός των αγαπημένων τραγουδιών του χρήστη Μάριου Παπαϊωάννου:"+UserOperations.listOfUsers.get(0).getFavourites().getFavouriteSongs().size());
        System.out.println("Αριθμός των αγαπημένων τραγουδιών του Administrator:"+UserOperations.listOfUsers.get(2).getFavourites().getFavouriteSongs().size());

        MainFrame mf = new MainFrame();




    }
}
