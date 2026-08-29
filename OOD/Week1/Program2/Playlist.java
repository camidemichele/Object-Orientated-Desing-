import java.util.ArrayList;

public abstract class Playlist {

    protected String name; // name of the playlist
    protected ArrayList<Song> songs; // songs in the playlist

    public Playlist(String name) {
        this.name = name;
        songs = new ArrayList<>();
    }

    public void addSong(Song song) {
        songs.add(song);
    }

    public void removeSong(Song song) {
        songs.remove(song);
    }

    public abstract void playAllSongs();

    public abstract String getVibe();
}