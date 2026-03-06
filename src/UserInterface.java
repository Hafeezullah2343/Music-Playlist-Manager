import java.util.Scanner;

public class UserInterface {

    private final PlaylistManager manager;
    private final Scanner scanner;

    public UserInterface(PlaylistManager manager) {
        this.manager = manager;
        scanner = new Scanner(System.in);
    }

    public  void start() {

        while (true) {

            System.out.println("\n==== Music Playlist Manager ====");
            System.out.println("1. Add Song");
            System.out.println("2. Search Song");
            System.out.println("3. Delete Song");
            System.out.println("4. Play Song");
            System.out.println("5. Pause");
            System.out.println("6. Resume");
            System.out.println("7. Next Song");
            System.out.println("8. Previous Song");
            System.out.println("9. Exit");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter Artist: ");
                    String artist = scanner.nextLine();

                    System.out.print("Enter Position: ");
                    int pos = scanner.nextInt();
                    scanner.nextLine();

                    Song song = new Song(title , artist);
                    manager.addSong(song , pos);
                    break;

                case 2:
                    System.out.print("Enter Title: ");
                    String searchTitle = scanner.nextLine();
                    System.out.println(manager.searchSong(searchTitle));
                    break;

                case 3:
                    System.out.print("Enter Title: ");
                    String deleteTitle = scanner.nextLine();
                    manager.deleteSong(deleteTitle);
                    break;

                case 4:
                    System.out.print("Enter Title: ");
                    String playTitle = scanner.nextLine();
                    manager.playSong(playTitle);
                    break;

                case 5:
                    manager.pauseSong();
                    break;

                case 6:
                    manager.resumeSong();
                    break;

                case 7:
                    manager.nextSong();
                    break;

                case 8:
                    manager.previousSong();
                    break;

                case 9:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    public static void main(String[] args) {

        Playlist playlist = new Playlist();
        MusicPlayer player = new MusicPlayer();

        PlaylistManager playlistManager = new PlaylistManager(playlist , player);
        UserInterface userInterface = new UserInterface(playlistManager);
        userInterface.start();
    }
}