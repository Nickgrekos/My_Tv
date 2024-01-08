package api;

        import org.junit.Test;
        import static org.junit.Assert.*;

        import java.util.ArrayList;

public class MoviesTest {

    @Test
    public void testMoviesConstructorAndGetters() {
        String title = "Interstellar";
        String description = "A space exploration epic";
        boolean isPgRated = true;
        ArrayList<String> categories = new ArrayList<>();
        categories.add("Sci-Fi");
        categories.add("Drama");
        ArrayList<String> stars = new ArrayList<>();
        stars.add("Matthew McConaughey");
        stars.add("Anne Hathaway");
        int yearOfDisplay = 2014;
        int duration = 169;

        // Act
        Movies movie = new Movies(title, description, isPgRated, categories, stars, yearOfDisplay, duration);

        // Assert
        assertEquals(title, movie.getTitle());
        assertEquals(description, movie.getDescription());
        assertTrue(movie.getIsPgRated());
        assertEquals(categories, movie.getCategories());
        assertEquals(stars, movie.getStars());
        assertEquals(yearOfDisplay, movie.getYearOfDisplay());
        assertEquals(duration, movie.getDuration());
    }
}
