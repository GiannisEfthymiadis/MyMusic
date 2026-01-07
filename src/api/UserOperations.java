package api;

import java.io.*;
import java.util.ArrayList;

public class UserOperations {
    public static ArrayList<User> listOfUsers; // Μια λίστα που περιέχει όλους τους χρήστες της εφαρμογής
    public static final String USER_FILE = "user.dat"; // Το όνομα του αρχείου που αποθηκεύει τους χρήστες.
    public static  User loginUser = null; // Ο χρήστης που είναι αυτή τη στιγμή συνδεδεμένος στην εφαρμογή.

    /**
     * Μέθοδος για την αποθήκευση ενός χρήστη.
     * @param user Ο χρήστης.
     */
    public static void addUser(User user){
        listOfUsers.add(user);
    }

    /**
     * Μέθοδος που γράφει σε ένα αρχείο μία λίστα με Users.
     * @param list η λίστα με τους χρήστες.
     * @param filename το όνομα του αρχείου.
     */
    public static void storeListOfUsers(ArrayList<User> list, String filename){
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(filename))) {
            for(User user:list){
                out.writeObject(user);
            }
        } catch(FileNotFoundException e){
            System.out.println("Δεν ήταν δυνατή η εύρεση του αρχείου...");
        }catch(IOException e){
            System.out.println("Δεν ήταν δυνατή η εγγραφή...");
            e.printStackTrace();
        }
    }

    /**
     * Μέθοδος για την ανάγνωση των Users από ένα αρχείο.
     * @param filename Το όνομα του αρχείου.
     * @return Η λίστα με τους Users που διαβάστηκε από το αρχείο.
     */
    public static ArrayList<User> readListOfUsers(String filename){
        ArrayList<User> list = new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(filename))) {
            User user;
            while((user = (User)in.readObject()) != null){
                    list.add((User)user);
            }
        }catch(FileNotFoundException e){
            System.out.println("Δεν ήταν δυνατή η εύρεση του αρχείου...");
        } catch(EOFException e){

        } catch(IOException e){
            System.out.println("Δεν ήταν δυνατή η ανάγνωση...");
            e.printStackTrace();
        }  catch(ClassNotFoundException e){
            System.out.println("Δεν βρέθηκε ο επιθυμητός τύπος αντικειμένου στο αρχείο...");
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Δημιουργεί μία λίστα με Users και την αποθηκεύει σε αρχείο.
     * @param filename Το όνομα του αρχείου.
     */
    public static void storeInitialUsers(String filename){
        ArrayList<User> list = new ArrayList<>();

        User user1 = new User("Μάριος Παπαϊωάννου","a","a", new Favourites());
        User user2 = new User("Νικόλαος Παπαδόπουλος","user2@mail.gr","password2", new Favourites());
        User user3 = new User("Administrator","x","x", new Favourites());
        user3.setAdmin();
        // Προσθήκη των συνδρομητών στη λίστα με τους Users
        list.add(user1);
        list.add(user2);
        list.add(user3);
        // Αποθήκευση στο αρχείο
        UserOperations.storeListOfUsers(list, filename);
    }

    /**
     *
     * @param email Το email του χρήστη.
     * @param password Ο κωδικός του χρήστη.
     * @return Επιστρέφει 0 αν δεν υπάρχει ο χρήστης και 1 αν υπάρχει ο χρήστης.
     */
    public static User checkUser(String email, String password){
            for(User user:listOfUsers){
                if(user.getEmail().equals(email) && user.getPassword().equals(password) ){
                    loginUser = user;
                    return user;
                }
        }
        return null;
    }
}

