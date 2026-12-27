
record Movie(String title, int minutes) {
    Movie {
        if (minutes <= 0) {
            throw new IllegalArgumentException("Please enter a valid runtime");
        }
    }
}