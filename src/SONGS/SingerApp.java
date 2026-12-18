package SONGS; // package name for song practice files

public class SingerApp { // class SingerApp starts here

    // method prints one lyric line and waits for given milliseconds
    public static void sing(String lyrics, int pauseTime) throws InterruptedException {
        System.out.println("🎵 " + lyrics + " 👻 "); // printing lyrics with emojis
        Thread.sleep(pauseTime); // pausing program for pauseTime ms
    }

    // main method also declares throws InterruptedException because of Thread.sleep
    public static void main(String[] raje) throws InterruptedException {

        System.out.println("--- Darkhaast Song Starting... ---\n"); // printing song title
        Thread.sleep(1000); // waiting 1 second before first line

        sing("Ke darkhaast hai yeh", 1500); // singing line 1 and waiting 1.5 sec
        sing("Jo aayi raat hai yeh", 1500); // singing line 2 and waiting 1.5 sec
        sing("Tu meri bahon mein duniya bhula de...", 3000); // singing line 3 and waiting 3 sec

        System.out.println(); // printing blank line for spacing
        Thread.sleep(1200); // short break between verses

        sing("Jo ab lamhaat hai yeh", 1500); // calling sing methd for next line
        sing("Bade hi khaas hai yeh", 1500); // next lyric with 1.5 sec pause
        sing("Tu meri bahon mein duniya bhula de...", 3000); // chorus line with 3 sec pause

        System.out.println(); // blank line before humming part
        Thread.sleep(1200); // pause 1.2 sec

        sing("unn....aa..unn.....un", 2200); // printng humming lyric
        sing("unnn..aaa..unn.un.unn..un..a.un..", 3500); // last lyric line with 3.5 sec pause
    }// done
}

/*
 * This fun program prints song lyrics line by line with real-time pauses.
 * The custom sing method takes a lyrics string and pauseTime in milliseconds.
 * Thread.sleep makes the console wait between lines like a karaoke player.
 * Main calls sing multiple times to play through the verses of the song.
 */