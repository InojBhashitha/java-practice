package movie;

import java.util.Objects;

class Movie {
    private final String title;
    private final int minutes;

    Movie(String title, int minutes) {

        if (minutes <= 0) {
            throw new IllegalArgumentException("Please enter a valid runtime");
        }
        this.title = title;
        this.minutes = minutes;
    }

    @Override
    public String toString() {
        return title + " - " + minutes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Movie other = (Movie) o;
        return title == other.title && Objects.equals(minutes, other.minutes);
    }
}