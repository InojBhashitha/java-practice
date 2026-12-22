package movie;

class Movie {
    private String title;
    private int minutes;

    Movie(String title, int minutes) {

        if (minutes <= 0) {
            this.minutes = Integer.valueOf("please enter correct runtime");
            return;

        }
        this.title = title;
        this.minutes = minutes;
    }

    public String getTitle() {
        return title;
    }

    public int getMinutes() {
        return minutes;
    }
}