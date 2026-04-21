package moviesearch;

import moviesearch.api.MovieService;
import moviesearch.dto.SearchResult;
import moviesearch.models.Movie;
import moviesearch.ui.ConsoleUI;
import moviesearch.utils.Constants;

import java.util.List;

/**
 * Main entry point for the Movie Search System.
 * Manages the application lifecycle and user interaction flow.
 */
public class Main {
    private final ConsoleUI ui;
    private final MovieService movieService;
    private String currentQuery;
    private int currentPage;
    private SearchResult currentResult;

    /**
     * Constructor
     */
    public Main() {
        this.ui = new ConsoleUI();
        this.movieService = new MovieService();
        this.currentPage = 1;
    }

    /**
     * Main entry point
     */
    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }

    /**
     * Main application loop
     */
    public void run() {
        boolean running = true;

        // Display welcome banner
        ui.displayBanner();

        while (running) {
            try {
                // Prompt for movie title
                currentQuery = ui.promptMovieTitle();
                currentPage = 1;

                // Perform search
                performSearch();

                // Navigation loop
                running = navigationLoop();

            } catch (Exception e) {
                ui.displayError("An error occurred: " + e.getMessage());
                // Ask if user wants to try again
                System.out.println(Constants.ANSI_YELLOW + "[?] Would you like to search again? (y/n): " + Constants.ANSI_RESET);
                String choice = new java.util.Scanner(System.in).nextLine().trim().toLowerCase();
                if (!choice.equals("y") && !choice.equals("yes")) {
                    running = false;
                }
            }
        }

        // Display exit message
        ui.displayExitMessage();
        ui.close();
    }

    /**
     * Perform movie search
     */
    private void performSearch() {
        ui.displayLoading("Searching for '" + currentQuery + "'");

        try {
            currentResult = movieService.searchMoviesWithTrailers(currentQuery, currentPage);
            ui.displaySearchResults(currentResult);
        } catch (Exception e) {
            ui.displayError("Failed to search movies: " + e.getMessage());
            currentResult = null;
        }
    }

    /**
     * Handle navigation commands
     * @return true to continue running, false to exit
     */
    private boolean navigationLoop() {
        while (true) {
            String choice = ui.getNavigationChoice();

            switch (choice) {
                case "n":
                    // Next page
                    if (currentResult != null && currentResult.hasNextPage()) {
                        currentPage++;
                        performSearch();
                    } else {
                        ui.displayError("No next page available.");
                    }
                    break;

                case "p":
                    // Previous page
                    if (currentResult != null && currentResult.hasPreviousPage()) {
                        currentPage--;
                        performSearch();
                    } else {
                        ui.displayError("No previous page available.");
                    }
                    break;

                case "g":
                    // Go to page
                    if (currentResult != null && currentResult.getTotalPages() > 0) {
                        int newPage = ui.getPageNumber(currentResult.getTotalPages());
                        currentPage = newPage;
                        performSearch();
                    } else {
                        ui.displayError("No pages available.");
                    }
                    break;

                case "md":
                    // Movie details
                    if (currentResult != null && !currentResult.isEmpty()) {
                        handleMovieDetails();
                    } else {
                        ui.displayError("No movies in current results.");
                    }
                    break;

                case "s":
                    // New search - return to main loop
                    return true;

                case "e":
                case "exit":
                case "quit":
                    // Exit
                    return false;

                default:
                    ui.displayError("Invalid command. Use: [n]ext, [p]rev, [g]o, [md]detail, [s]earch, [e]xit");
            }
        }
    }

    /**
     * Handle movie details view
     */
    private void handleMovieDetails() {
        try {
            int movieId = ui.getMovieIdForDetails();

            ui.displayLoading("Fetching movie details");

            // Fetch full details with trailer from API
            Movie movieWithDetails = movieService.getMovieWithTrailer(movieId);

            if (movieWithDetails == null) {
                ui.displayError("Movie with ID " + movieId + " not found.");
                return;
            }

            ui.displayMovieDetails(movieWithDetails);

            // Re-display the results after viewing details
            ui.displaySearchResults(currentResult);

        } catch (Exception e) {
            ui.displayError("Failed to fetch movie details: " + e.getMessage());
        }
    }

    /**
     * Find a movie in the current results by ID
     */
    private Movie findMovieInResults(int movieId) {
        if (currentResult == null || currentResult.getResults() == null) {
            return null;
        }

        for (Movie movie : currentResult.getResults()) {
            if (movie.getId() == movieId) {
                return movie;
            }
        }

        return null;
    }

    /**
     * Refresh the current page
     */
    private void refreshCurrentPage() {
        if (currentQuery != null && !currentQuery.isEmpty()) {
            try {
                currentResult = movieService.searchMoviesWithTrailers(currentQuery, currentPage);
                ui.displaySearchResults(currentResult);
            } catch (Exception e) {
                ui.displayError("Failed to refresh: " + e.getMessage());
            }
        }
    }
}