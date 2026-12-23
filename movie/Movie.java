package movie;

class Movie {
    private String title;
    private int minutes;

    Movie(String title, int minutes) {

        if (minutes <= 0) {
            System.out.println("please enter valid runtime");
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