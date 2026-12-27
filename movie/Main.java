
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        Watchlist watchlist = new Watchlist();

        watchlist.addMovie(new Movie("Tenet", 110));
        watchlist.addMovie(new Movie("Titanic", 120));
        watchlist.addMovie(new Movie("DeathNote", 190));

        for (Movie m : watchlist.getMovies()) {
    System.out.println(m);
}

    }

}
