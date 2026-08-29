public class PopPlaylist extends Playlist {

    // constructor
    public PopPlaylist(String name) {
        super(name);
    }

    @Override
    public void playAllSongs() {

        System.out.println("Now playing " + name + " (Pop):");

        for (Song song : songs) { // goes through each song
            System.out.println(">> " + song.getTitle() + " - " + song.getArtist());
        }

        System.out.println("Vibe: " + getVibe()); // shows the vibe
        System.out.println(); // leaves a space
    }

    @Override
    public String getVibe() {
        return "Fun and upbeat";
    }
}