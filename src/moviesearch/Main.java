package moviesearch;

import moviesearch.api.MovieService;
import moviesearch.dto.SearchResult;
import moviesearch.models.Movie;
import moviesearch.ui.ConsoleUI;
import moviesearch.utils.Constants;

import java.util.List;
import java.util.Scanner;

public class Main {
    private final ConsoleUI ui;
    private final MovieService movieService;
    private String currentQuery;
    private int currentPage;
    private SearchResult currentResult;
    public Main() {
        this.ui = new ConsoleUI();
        this.movieService = new MovieService();
        this.currentPage = 1;
    }
    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }
    public void run() {
        boolean running = true;

        ui.displayBanner();

        while (running) {
            try {
                currentQuery = ui.promptMovieTitle();
                currentPage = 1;
                performSearch();
                running = navigationLoop();

            } catch (Exception e) {
                ui.displayError("An error occurred: " + e.getMessage());
                System.out.println(Constants.ANSI_YELLOW + "[?] Would you like to search again? (y/n): " + Constants.ANSI_RESET);
                String choice = new Scanner(System.in).nextLine().trim().toLowerCase();
                if (!choice.equals("y") && !choice.equals("yes")) {
                    running = false;
                }
            }
        }
        ui.displayExitMessage();
        ui.close();
    }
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
    private boolean navigationLoop() {
        while (true) {
            String choice = ui.getNavigationChoice();

            switch (choice) {
                case "n":
                    if (currentResult != null && currentResult.hasNextPage()) {
                        currentPage++;
                        performSearch();
                    } else {
                        ui.displayError("No next page available.");
                    }
                    break;

                case "p":
                    if (currentResult != null && currentResult.hasPreviousPage()) {
                        currentPage--;
                        performSearch();
                    } else {
                        ui.displayError("No previous page available.");
                    }
                    break;
                case "g":
                    if (currentResult != null && currentResult.getTotalPages() > 0) {
                        int newPage = ui.getPageNumber(currentResult.getTotalPages());
                        currentPage = newPage;
                        performSearch();
                    } else {
                        ui.displayError("No pages available.");
                    }
                    break;

                case "md":
                    if (currentResult != null && !currentResult.isEmpty()) {
                        handleMovieDetails();
                    } else {
                        ui.displayError("No movies in current results.");
                    }
                    break;

                case "s":
                    return true;

                case "e":
                case "exit":
                case "quit":
                    return false;

                default:
                    ui.displayError("Invalid command. Use: [n]ext, [p]rev, [g]o, [md]detail, [s]earch, [e]xit");
            }
        }
    }
    private void handleMovieDetails() {
        try {
            int movieId = ui.getMovieIdForDetails();
            ui.displayLoading("Fetching movie details");
            Movie movieWithDetails = movieService.getMovieWithTrailer(movieId);
            if (movieWithDetails == null) {
                ui.displayError("Movie with ID " + movieId + " not found.");
                return;
            }
            ui.displayMovieDetails(movieWithDetails);
            ui.displaySearchResults(currentResult);
        } catch (Exception e) {
            ui.displayError("Failed to fetch movie details: " + e.getMessage());
        }
    }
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