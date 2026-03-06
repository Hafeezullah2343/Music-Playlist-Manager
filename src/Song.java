public class Song {

    private String title;
    private final String artist;

    Song next;
    Song previous;

    public Song(String title , String artist) {
        this.title = title;
        this.artist = artist;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public void setTitle(String title) {
        if (title != null && !title.isEmpty()) {
            this.title = title;
        }
    }

    public String toString(){
        return "Title: " + title + "\nArtist: " + artist;
    }
}
