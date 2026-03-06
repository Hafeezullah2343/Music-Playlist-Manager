public class MusicPlayer implements Player {

    private Song currentSong;

    @Override
    public void play(Song song) {

        if (song == null) {
            System.out.println("No song found");
            return;
        }

        currentSong = song;
        System.out.println("▶ Playing: " + song.getTitle() + " - " + song.getArtist());
    }

    @Override
    public void pause() {

        if (currentSong == null) {
            System.out.println("No song is playing");
            return;
        }

        System.out.println("⏸ Music Paused: " + currentSong.getTitle());
    }

    @Override
    public void resume() {

        if (currentSong == null) {
            System.out.println("No song to resume");
            return;
        }

        System.out.println("▶ Music Resumed: " + currentSong.getTitle());
    }

    @Override
    public void next() {

        if (currentSong == null || currentSong.next == null) {
            System.out.println("No next song available");
            return;
        }

        currentSong = currentSong.next;

        System.out.println("⏭ Next: " + currentSong.getTitle() + " - " + currentSong.getArtist());
    }

    @Override
    public void previous() {

        if (currentSong == null || currentSong.previous == null) {
            System.out.println("No previous song available");
            return;
        }

        currentSong = currentSong.previous;

        System.out.println("⏮ Previous: " + currentSong.getTitle() + " - " + currentSong.getArtist());
    }
}