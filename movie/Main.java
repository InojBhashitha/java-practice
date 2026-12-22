package movie;

public class Main {

    public static void main(String[] args) {

        Movie movie = new Movie("tenet", 0);

        Movie movie2 = new Movie("smile", 180);

        System.out.println(movie.getTitle() + " - " + movie.getMinutes());
        System.out.println(movie2.getTitle() + " - " + movie2.getMinutes());

    }

}
