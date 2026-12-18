 //package oops; // package line commented out


 import java.util.*; // importing List and ArrayList from java.util
public abstract class Media { // abstract parent class for media items

    private String title; // private title variable
    private int duration; // private duration in minutes

    public Media(String title, int duration) { // constructor to set title and duration
        this.duration = duration; // saving duration
        this.title = title; // saving title
    }

    public String getTitle() { // getter for title
        return this.title; // returns title string
    }

    public void Gettitle(String title) { // extra empty void method
        return; // returns nothing
    }

    public int getDuration() { // getter for duration
        return this.duration; // Correctly hands back the number
    }

    public void setDuration(int duration) { // setter for duration
        this.duration = duration; // Correctly saves the new number
    }

    public abstract void play(); // abstract methd, child classes must write play()

}
    class Movie extends Media { // child class for movies
        private String direct; // private variable for director/movie info

        public Movie(String direct, String title, int duration) { // movie constructor
            super(title, duration); // passing title and duration to parent Media
            this.direct= direct ; // saving direct
            System.out.println("now Watchining " + title + "--" + duration); // prints watching message
        }

        @Override // overriding abstract play method
        public void play() {
            // Output uses the getters from the parent class
            System.out.println("Now watching: " + getTitle() + " directed by " + " (Length: " + getDuration () + " mins)"); // printing movie info
        }
    }

    class song extends Media { // child class for songs
            private String artist; // private artist field

            public song(String artist, String title, int  duration) { // song constructor
                super(title, duration); // calling parent Media constructor
                this.artist =  artist; // storing artist
                System.out.println("now listing " + title + "--" + duration); // prints listening message
            }

            @Override // overriding play method for song
            public void play () {
                    System.out.println("done"); // prints done
            }

        }

    class StreamingApp { // runner class with main
        public static void main(String[] args) { // main method starts execution

            List<Media> playlist = new ArrayList<>(); // creating list that can hold any Media type
            Media m1 = new Movie("Inception", "Christo", 45); // creating Movie object using Media reference
            Media m2 = new song(" Bohemian Rhapsody", "Queen",6 ); // creating song object using Media reference

            playlist.add(m1); // adding movie to playlist
            playlist.add(m2); // adding song to playlist
        }

}

/*
 * Summary: This file uses abstraction and polymorphism to model a media playlist.
 * Media is an abstract class with private title/duration, getters/setters and abstract play().
 * Movie and song extend Media, call super() in their constructors, and override play().
 * In main, an ArrayList of Media holds both a Movie and a song objct together.
 */