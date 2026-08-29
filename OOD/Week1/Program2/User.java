import java.util.ArrayList;

public class User {

    private String username; // stores the username
    private ArrayList<Playlist> playlists; // stores the user's playlists

    public User(String username) {
        this.username = username;
        playlists = new ArrayList<>();
    }

    public Playlist createPlaylist(String name, String type) {

        Playlist playlist = null; // starts with no playlist

        if (type.equalsIgnoreCase("reggaeton")) {
        playlist = new ReggaetonPlaylist(name);
        } else if (type.equalsIgnoreCase("techno")) {
        playlist = new TechnoPlaylist(name);
        } else if (type.equalsIgnoreCase("pop")) {
        playlist = new PopPlaylist(name);
        } else if (type.equalsIgnoreCase("rock")) {
        playlist = new RockPlaylist(name);
        } else if (type.equalsIgnoreCase("jazz")) {
        playlist = new JazzPlaylist(name);
        }

        if (playlist != null) {
            playlists.add(playlist); // adds the playlist to the user's list
        }

        return playlist;
    }

    public void deletePlaylist(Playlist playlist) {
        playlists.remove(playlist); // removes a playlist
    }

    public void addSongToPlaylist(Playlist playlist, Song song) {
        playlist.addSong(song); // adds a song to a playlist
    }

    public void removeSongFromPlaylist(Playlist playlist, Song song) {
        playlist.removeSong(song); // removes a song from a playlist
    }

    public ArrayList<Playlist> getPlaylists() {
        return playlists;
    }
}