
public class Playlist implements PlaylistService {

    private Song head;
    private Song tail;
    private int size;

    @Override
    public void addSong(Song song, int position) {

        if (head == null) {
            head = tail = song;
        }else {
            tail.next = song;
            song.previous = tail;
            tail = song;
        }
        size++;

        System.out.println("Song added to the playlist");
    }

    @Override
    public void deleteSong(String title) {

        if (head == null) {
            System.out.println("Playlist is empty");
            return;
        }

        Song temp = head;

        while (temp != null) {

            if (temp.getTitle().equalsIgnoreCase(title)) {

                if (temp.previous == null) {
                    head = temp.next;

                    if (head != null) {
                        head.previous = null;
                    }
                } else {
                    temp.previous.next = temp.next;

                    if (temp.next != null) {
                        temp.next.previous = temp.previous;
                    }
                }

                size--;
                System.out.println("Song deleted successfully");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Song not found");
    }

    @Override
    public String searchSong(String title) {

        if (head == null) {
            return "Playlist is empty";
        }

        Song temp = head;

        while (temp != null) {

            if (temp.getTitle().equalsIgnoreCase(title)) {
                return temp.getTitle() + " - " + temp.getArtist();
            }

            temp = temp.next;
        }

        return "Song not found";
    }

    @Override
    public void displaySong() {

        if (head == null) {
            System.out.println("Playlist is empty");
            return;
        }

        Song temp = head;

        while (temp != null) {
            System.out.println(temp.getTitle() + " - " + temp.getArtist());
            temp = temp.next;
        }
    }

    public Song getHead(){
        return head;
    }

    public int getSize(){
        return size;
    }
}