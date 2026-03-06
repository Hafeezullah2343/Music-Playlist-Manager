public class PlaylistManager {

    private final Playlist playlist;
    private final MusicPlayer player;

    public PlaylistManager(Playlist playlist, MusicPlayer player) {
        this.playlist = playlist;
        this.player = player;
    }

    public void addSong(Song song , int position) {
        playlist.addSong(song, position);
    }

    public String searchSong(String title) {
        return playlist.searchSong(title);
    }

    public void deleteSong(String title) {
        playlist.deleteSong(title);
    }

    public void playSong(String title) {

        Song temp = playlist.getHead();

        while (temp != null) {

            if (temp.getTitle().equalsIgnoreCase(title)) {
                player.play(temp);
                return;
            }

            temp = temp.next;
        }

        System.out.println("Song not found");
    }

    public void pauseSong() {
        player.pause();
    }

    public void resumeSong() {
        player.resume();
    }

    public void nextSong() {
        player.next();
    }

    public void previousSong() {
        player.previous();
    }


}