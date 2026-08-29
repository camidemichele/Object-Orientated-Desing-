public class Main {

    public static void main(String[] args) {

        User user = new User("Cami"); // creates a user
        // this creates the reggaeton songs
        Song song1 = new Song("EOO", "Bad Bunny", 2.57);
        Song song2 = new Song("Todo de Ti", "Rauw Alejandro", 3.35);
        Song song3 = new Song("NUEVAYoL", "Bad Bunny", 3.01);
        // this creates the techno songs
        Song song4 = new Song("I Run", "Haven", 3.45);
        Song song5 = new Song("I Can't Decide", "Haven", 3.30);
        // this creates the pop songs
        Song song8 = new Song("greedy", "Tate McRae", 2.11);
        Song song9 = new Song("Espresso", "Sabrina Carpenter", 2.55);
        Song song10 = new Song("Houdini", "Dua Lipa", 3.05);
        //this creates the rock playlist
        Song song11 = new Song("Verónica", "Caramelos de Cianuro", 4.00);
        Song song12 = new Song("Sanitarios", "Caramelos de Cianuro", 3.50);
        Song song13 = new Song("Rubia Sol, Morena Luna", "Caramelos de Cianuro", 4.00);
        //this creates the jazz playlist
        Song song14 = new Song("Feeling Good", "Nina Simone", 2.54);
        Song song15 = new Song("Dream a Little Dream of Me", "Ella Fitzgerald", 3.07);
        Song song16 = new Song("At Last", "Etta James", 2.59);
        // creates the playlists
        Playlist reggaeton = user.createPlaylist("Reggaeton Vibes", "reggaeton");
        Playlist techno = user.createPlaylist("Techno Night", "techno");
        Playlist pop = user.createPlaylist("Pop Songs", "pop");
        Playlist rock = user.createPlaylist("Rock Songs", "rock");
        Playlist jazz = user.createPlaylist("Jazz Songs", "jazz");

        // adds songs to the reggaeton playlist
        user.addSongToPlaylist(reggaeton, song1);
        user.addSongToPlaylist(reggaeton, song2);
        user.addSongToPlaylist(reggaeton, song3);

        // adds songs to the techno playlist
        user.addSongToPlaylist(techno, song4);
        user.addSongToPlaylist(techno, song5);
        // adds songs to the pop playlist
        user.addSongToPlaylist(pop, song8);
        user.addSongToPlaylist(pop, song9);
        user.addSongToPlaylist(pop, song10);

        // adds songs to the rock playlist  
        user.addSongToPlaylist(rock, song11);
        user.addSongToPlaylist(rock, song12);
        user.addSongToPlaylist(rock, song13);

        // adds songs to the jazz playlist
        user.addSongToPlaylist(jazz, song14);
        user.addSongToPlaylist(jazz, song15);
        user.addSongToPlaylist(jazz, song16);

        // goes through every playlist
        for (Playlist playlist : user.getPlaylists()) {
            playlist.playAllSongs(); // polymorphism happens here
        }
    }
}