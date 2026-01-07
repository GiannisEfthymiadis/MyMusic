package api;

import java.io.Serializable;
import java.util.ArrayList;

public class Ranking  implements Serializable{
    // βαθμολογία από 1 ως 5
    int rank;
    // Το rank πάει σε Song ή Artist ή Album
    Object object;
    // Ο χρήστης του ranking
    User user;
    // Λίστα με σχόλια του χρήστη
    String comment;

    public Ranking(User user, Object object, int rank){
        this.user = user;
        this.object = object;
        this.rank = rank;
    }

    public void setComment(String comment){
        this.comment = comment;
    }

    public String getComment(){
        return comment;
    }

    public int getRank(){
        return rank;
    }

    public void setRank(int rank){
        this.rank = rank;
    }

    public User getUser(){
        return user;
    }
}
