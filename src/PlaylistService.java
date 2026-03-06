public interface PlaylistService {

    void addSong(Song song , int position);
    void deleteSong(String title);
    String searchSong(String title);
    void displaySong();
}
