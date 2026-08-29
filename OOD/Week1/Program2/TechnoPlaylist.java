public class TechnoPlaylist extends Playlist {

    public TechnoPlaylist(String name) {
        super(name); // sends the name to Playlist
    }

    @Override
    public void playAllSongs() {
        System.out.println("Now playing " + name + " (Techno):");

        for (Song song : songs) {
            System.out.println(">> " + song.getTitle() + " - " + song.getArtist());
        }

        System.out.println("Vibe: " + getVibe());
        System.out.println();
    }

    @Override
    public String getVibe() {
        return "Electronic and intense";
    }
}