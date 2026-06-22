// File: EntertainmentHub.java

// Base Class
class Entertainment {
    protected String title;

    public Entertainment(String title) {
        this.title = title;
    }

    public void start() {
        System.out.println("Starting \"" + title + "\"");
    }

    public void stop() {
        System.out.println("Stopping \"" + title + "\"");
    }
}

// Subclass 1
class Movie extends Entertainment {
    private String genre;

    public Movie(String title, String genre) {
        super(title);
        this.genre = genre;
    }

    public void showSubtitles() {
        System.out.println("Showing subtitles for \"" + title + "\" (" + genre + ")");
    }

    public void adjustQuality() {
        System.out.println("Adjusting video quality for \"" + title + "\"");
    }
}

// Subclass 2
class Game extends Entertainment {
    private String platform;

    public Game(String title, String platform) {
        super(title);
        this.platform = platform;
    }

    public void saveProgress() {
        System.out.println("Saving \"" + title + "\" progress on " + platform);
    }

    public void showLeaderboard() {
        System.out.println("\"" + title + "\" leaderboard on " + platform);
    }
}


public class EntertainmentHub {
    public static void main(String[] args) {
        System.out.println("--- Entertainment Center Simulation (Downcasting) ---");

        // --- Movie Example ---
        System.out.println("\n--- Testing Movie ---");
        // 1. Create Entertainment reference pointing to a Movie object
        Entertainment entertainment1 = new Movie("Avengers", "Action");
        
        // 2. Call a method from the base class
        entertainment1.start();
        
        // 3. Explicitly downcast the reference to Movie
        Movie movieRef = (Movie) entertainment1;
        
        // 4. Now we can call Movie-specific methods
        movieRef.showSubtitles();
        movieRef.adjustQuality();
        
        // --- Game Example ---
        System.out.println("\n--- Testing Game ---");
        // 5. Repeat with a Game object
        Entertainment entertainment2 = new Game("FIFA 24", "PlayStation");
        entertainment2.start();
        
        Game gameRef = (Game) entertainment2;
        gameRef.saveProgress();
        gameRef.showLeaderboard();

        // 6. Demonstrate what happens with a wrong downcast
        System.out.println("\n--- Demonstrating Wrong Downcast ---");
        try {
            // This will fail because entertainment1 points to a Movie, not a Game.
            Game wrongCast = (Game) entertainment1; 
            wrongCast.saveProgress();
        } catch (ClassCastException e) {
            System.out.println("ERROR: " + e.getMessage());
            System.out.println("You can't cast a Movie object to a Game reference!");
        }
    }
}