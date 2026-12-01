interface Playable {
    void play();
}

class MusicPlayer implements Playable {
    public void play() {
        System.out.println("Music is playing");
    }
}

public class Program10 {
    public static void main(String[] args) {
        Playable p = new MusicPlayer();
        p.play();
    }
}
