import java.util.ArrayList;

public class Movie {

    private String title;
    private String director;
    private ArrayList<String> actors;
    private ArrayList<String> reviews;


    public Movie(String title, String director) {
        this.title = title;
        this.director = director;
        this.actors = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }

    public void addActor(String actor) {
        actors.add(actor);
        System.out.println(actor + " has been added to the movie cast.");
    }
  
    public void addReview(String review) {
        reviews.add(review);
        System.out.println("Review added: \"" + review + "\"");
    }
   
    public void displayReviews() {
        System.out.println("\nReviews for \"" + title + "\":");
        if (reviews.isEmpty()) {
            System.out.println("No reviews yet.");
        } else {
            for (String review : reviews) {
                System.out.println("- " + review);
            }
        }
    }


    public void displayMovieDetails() {
        System.out.println("\n=== Movie Details ===");
        System.out.println("Title: " + title);
        System.out.println("Director: " + director);
        System.out.println("Actors:");
        if (actors.isEmpty()) {
            System.out.println("No actors added yet.");
        } else {
            for (String actor : actors) {
                System.out.println("- " + actor);
            }
        }
    }

    
    public static void main(String[] args) {
   
        Movie movie = new Movie("Inception", "Christopher Nolan");

        movie.addActor("Leonardo DiCaprio");
        movie.addActor("Joseph Gordon-Levitt");
        movie.addActor("Elliot Page");

        movie.addReview("A masterpiece of science fiction!");
        movie.addReview("Mind-bending visuals and storytelling.");
       
        movie.displayMovieDetails();
       
        movie.displayReviews();
    }
}