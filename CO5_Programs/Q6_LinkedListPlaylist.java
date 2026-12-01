import java.util.LinkedList;

public class Q6_LinkedListPlaylist {
    public static void main(String[] args) {
        LinkedList<String> playlist = new LinkedList<>();

        playlist.add("Song B");
        playlist.add("Song C");
        System.out.println("Playlist: " + playlist);

        playlist.addFirst("Song A");
        System.out.println("After insertion at head: " + playlist);

        playlist.addLast("Song D");
        System.out.println("After insertion at tail: " + playlist);

        playlist.removeFirst();
        System.out.println("After removing first song: " + playlist);
    }
}
