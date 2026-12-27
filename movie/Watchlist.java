import java.util.ArrayList;
import java.util.List;

public class Watchlist {

    private final List<Movie> movies = new ArrayList<>();

    public void addMovie(Movie movie) {
        if (movie == null) {
            throw new IllegalArgumentException("Movie cannot be null");
        }
        movies.add(movie);
    }

    public List<Movie> getMovies() {
        return List.copyOf(movies);
    }
}