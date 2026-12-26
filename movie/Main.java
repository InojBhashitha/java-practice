package movie;

public class Main {

    public static void main(String[] args) {

        Movie movie = new Movie("tenet", 100);

        Movie movie2 = new Movie("tenet", 100);

        System.out.println(movie);
        System.out.println(movie2);

        System.out.println(movie.equals(movie2));

    }

}
