// File: SocialMediaDemo.java

// Base class
class SocialMediaPost {
    protected String content;
    protected String author;

    public SocialMediaPost(String content, String author) {
        this.content = content;
        this.author = author;
    }

    // Base share() method
    public void share() {
        System.out.println("Sharing: \"" + content + "\" by " + author);
    }
}

// Subclass 1
class InstagramPost extends SocialMediaPost {
    private int likes;

    public InstagramPost(String content, String author, int likes) {
        super(content, author);
        this.likes = likes;
    }

    // Overriding the share() method for Instagram
    @Override
    public void share() {
        System.out.println("Instagram: \"" + content + "\" by @" + author + " [" + likes + " likes]");
    }
}

// Subclass 2
class TwitterPost extends SocialMediaPost {
    private int retweets;

    public TwitterPost(String content, String author, int retweets) {
        super(content, author);
        this.retweets = retweets;
    }

    // Overriding the share() method for Twitter
    @Override
    public void share() {
        System.out.println("Tweet: \"" + content + "\" by @" + author + " [" + retweets + " retweets]");
    }
}


public class SocialMediaDemo {
    public static void main(String[] args) {
        System.out.println("--- Social Media Feed Simulation ---");
        
        // 1. Create an array of SocialMediaPost references
        SocialMediaPost[] feed = new SocialMediaPost[3];

        // 2. Add an InstagramPost object
        feed[0] = new InstagramPost("Sunset vibes!", "john_doe", 245);

        // 3. Add a TwitterPost object
        feed[1] = new TwitterPost("Java is awesome!", "code_ninja", 89);

        // 4. Add a regular SocialMediaPost object
        feed[2] = new SocialMediaPost("Hello world!", "beginner");

        // 5. Loop through and call share() on each post
        for (SocialMediaPost post : feed) {
            // The JVM determines which share() method to call at runtime
            post.share(); 
        }
        System.out.println("\n// Observe the different behaviors from the same method call!");
    }
}