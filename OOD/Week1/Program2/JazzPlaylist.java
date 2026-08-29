public class JazzPlaylist extends Playlist {

    // constructor
    public JazzPlaylist(String name) {
        super(name);
    }

    @Override
    public void playAllSongs() {

        System.out.println("Now playing " + name + " (Jazz):");

        for (Song song : songs) { // it tgoes through each song
            System.out.println(">> " + song.getTitle() + " - " + song.getArtist());
        }

        System.out.println("Vibe: " + getVibe()); // shows the vibe
        System.out.println(); // leaves a space
    }

    @Override
    public String getVibe() {
        return "Relaxed and calm";
    }
}