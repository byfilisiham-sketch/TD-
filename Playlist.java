import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Playlist {
    private String name;
    private List<String> tracks;

    public Playlist(String name) {
        this.name = name;
        this.tracks = new ArrayList<>();
    }

    public void addTrack(String track) {
        tracks.add(track);
    }

    public int size() {
        return tracks.size();
    }

    public List<String> getTracks() {
        return Collections.unmodifiableList(tracks);
    }

    public static void main(String[] args) {
        Playlist playlist = new Playlist("Mes chansons");
        playlist.addTrack("Chanson 1");
        playlist.addTrack("Chanson 2");

        System.out.println("Nombre de morceaux : " + playlist.size());
        System.out.println("Liste des morceaux : " + playlist.getTracks());

        List<String> tracks = playlist.getTracks();
        try {
            
            tracks.add("Chanson interdite");
        } catch (UnsupportedOperationException e) {
            System.out.println("Impossible de modifier la liste externe !");
        }
    }
}
