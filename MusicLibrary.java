import java.util.ArrayList;
import java.util.Random;

public class MusicLibrary {
  
    private ArrayList<String> songs;

 
    public MusicLibrary() {
        songs = new ArrayList<>();
    }

    public void addSong(String songTitle) {
        songs.add(songTitle);
        System.out.println("🎵 Song added: " + songTitle);
    }

  
    public void removeSong(String songTitle) {
        if (songs.remove(songTitle)) {
            System.out.println(" Song removed: " + songTitle);
        } else {
            System.out.println(" Song not found: " + songTitle);
        }
    }

 
    public void playRandomSong() {
        if (songs.isEmpty()) {
            System.out.println("🎧 No songs in the library to play.");
            return;
        }

        Random rand = new Random();
        int randomIndex = rand.nextInt(songs.size());
        String randomSong = songs.get(randomIndex);

        System.out.println(" Now playing: " + randomSong);
    }

  
    public void displaySongs() {
        System.out.println("\n--- Music Library ---");
        if (songs.isEmpty()) {
            System.out.println("No songs in the library.");
        } else {
            for (String song : songs) {
                System.out.println("- " + song);
            }
        }
        System.out.println("---------------------");
    }

    
    public static void main(String[] args) {
        MusicLibrary myLibrary = new MusicLibrary();

        
        myLibrary.addSong("Shape of You - Ed Sheeran");
        myLibrary.addSong("Blinding Lights - The Weeknd");
        myLibrary.addSong("Levitating - Dua Lipa");
        myLibrary.addSong("Bohemian Rhapsody - Queen");
  
        myLibrary.displaySongs();      
        myLibrary.playRandomSong();     
        myLibrary.removeSong("Levitating - Dua Lipa");      
        myLibrary.displaySongs();
        myLibrary.playRandomSong();
    }
}