public class ReggaetonPlaylist extends Playlist {

    public ReggaetonPlaylist(String name) {
        super(name); // sends the name to Playlist
    }

    @Override
    public void playAllSongs() {
        System.out.println("Now playing " + name + " (Reggaeton):");

        for (Song song : songs) {
            System.out.println(">> " + song.getTitle() + " - " + song.getArtist());
        }

        System.out.println("Vibe: " + getVibe());
        System.out.println();
    }

    @Override
    public String getVibe() {
        return "Latin and energetic";
    }
}