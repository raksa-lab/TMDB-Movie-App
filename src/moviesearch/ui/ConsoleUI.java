package moviesearch.ui;

import moviesearch.dto.SearchResult;
import moviesearch.models.Movie;
import moviesearch.utils.Constants;

import java.util.List;
import java.util.Scanner;

/**
 * Console UI handler for displaying the movie search interface.
 * Handles all user interaction, display formatting, and navigation.
 */
public class ConsoleUI {
    private final Scanner scanner;

    // ANSI color codes
    private static final String RESET = Constants.ANSI_RESET;
    private static final String CYAN = Constants.ANSI_CYAN;
    private static final String YELLOW = Constants.ANSI_YELLOW;
    private static final String GREEN = Constants.ANSI_GREEN;
    private static final String RED = Constants.ANSI_RED;
    private static final String BOLD = Constants.ANSI_BOLD;
    private static final String PURPLE = Constants.ANSI_PURPLE;

    /**
     * Constructor
     */
    public ConsoleUI() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Display the styled ASCII banner
     */
    public void displayBanner() {
        clearScreen();
        System.out.println();
        System.out.println(CYAN + BOLD + "╔══════════════════════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(CYAN + BOLD + "║" + YELLOW + "                        🎬 MOVIE SEARCH SYSTEM 🎬                        " + CYAN + "║" + RESET);
        System.out.println(CYAN + BOLD + "║" + GREEN + "                  Your Ultimate Movie Discovery Tool                     " + CYAN + "║" + RESET);
        System.out.println(CYAN + BOLD + "╚══════════════════════════════════════════════════════════════════════════╝" + RESET);
        System.out.println();
    }

    /**
     * Prompt user to enter a movie title
     * @return The entered movie title
     */
    public String promptMovieTitle() {
        System.out.print(YELLOW + BOLD + "[-] Enter movie title: " + RESET);
        String input = scanner.nextLine().trim();

        while (input.isEmpty()) {
            System.out.print(RED + "[!] Title cannot be empty. Enter movie title: " + RESET);
            input = scanner.nextLine().trim();
        }

        return input;
    }

    /**
     * Display search results in a formatted table
     * @param result The search result containing movies
     */
    public void displaySearchResults(SearchResult result) {
        if (result == null || result.isEmpty()) {
            System.out.println();
            System.out.println(RED + BOLD + "┌──────────────────────────────────────────────────────────────────────────┐" + RESET);
            System.out.println(RED + BOLD + "│              No movies found for your search query.                      │" + RESET);
            System.out.println(RED + BOLD + "└──────────────────────────────────────────────────────────────────────────┘" + RESET);
            System.out.println();
            return;
        }

        System.out.println();
        displayTableHeader();
        displayTableRows(result.getResults());
        displayPagination(result);
        displayNavigationMenu(result);
    }

    /**
     * Display the table header
     */
    private void displayTableHeader() {
        System.out.println(PURPLE + "┌─────────┬────────────────────────────────────────────────┬──────────────┬────────┬──────────────────────────────────────────┐" + RESET);
        System.out.printf(PURPLE + "│" + BOLD + "   ID    " + PURPLE + "│" + RESET + BOLD + "                   Title                       " + PURPLE + "│" + RESET + BOLD + " Release Date " + PURPLE + "│" + RESET + BOLD + " Rating " + PURPLE + "│" + RESET + BOLD + "              Trailer URL                 " + PURPLE + "│" + RESET + "%n");
        System.out.println(PURPLE + "├─────────┼────────────────────────────────────────────────┼──────────────┼────────┼──────────────────────────────────────────┤" + RESET);
    }

    /**
     * Display table rows for movies
     * @param movies List of movies to display
     */
    private void displayTableRows(List<Movie> movies) {
        for (Movie movie : movies) {
            String id = String.valueOf(movie.getId());
            String title = truncate(movie.getTitle(), 44);
            String releaseDate = movie.getReleaseDate() != null && !movie.getReleaseDate().isEmpty() ?
                    movie.getReleaseDate() : "N/A";
            String rating = String.format("%.1f", movie.getRating());
            String trailer = movie.getTrailerUrl() != null ?
                    truncate(movie.getTrailerUrl().replace("https://www.youtube.com/watch?v=", "youtu.be/"), 40) : "N/A";

            System.out.printf(CYAN + "│" + RESET + " %7s " + CYAN + "│" + RESET + " %-44s " + CYAN + "│" + RESET + " %-12s " + CYAN + "│" + RESET + " %6s " + CYAN + "│" + RESET + " %-40s " + CYAN + "│" + RESET + "%n",
                    id, title, releaseDate, rating, trailer);
        }
    }

    /**
     * Display pagination information
     * @param result The search result
     */
    private void displayPagination(SearchResult result) {
        System.out.println(PURPLE + "└─────────┴────────────────────────────────────────────────┴──────────────┴────────┴──────────────────────────────────────────┘" + RESET);
        System.out.println();
        System.out.println(GREEN + BOLD + String.format("   Page %d of %d | Total Results: %d",
                result.getPage(), result.getTotalPages(), result.getTotalResults()) + RESET);
        System.out.println();
    }

    /**
     * Display navigation menu
     * @param result Current search result for context
     */
    private void displayNavigationMenu(SearchResult result) {
        System.out.println(CYAN + "┌─────────────────────────────────────────────────────────────────────────────────────┐" + RESET);
        System.out.print(CYAN + "│ " + RESET + BOLD + "[n]" + RESET + " Next  ");

        if (result.hasPreviousPage()) {
            System.out.print(BOLD + "[p]" + RESET + " Previous  ");
        } else {
            System.out.print("       ");
        }

        System.out.print(BOLD + "[g]" + RESET + " Go To Page  ");
        System.out.print(BOLD + "[md]" + RESET + " Movie Detail  ");
        System.out.print(BOLD + "[s]" + RESET + " New Search  ");
        System.out.print(BOLD + "[e]" + RESET + " Exit");

        // Padding
        int remaining = 85 - 6 - 8 - 15 - 17 - 13 - 9 - 6;
        for (int i = 0; i < remaining; i++) {
            System.out.print(" ");
        }
        System.out.println(CYAN + "│" + RESET);
        System.out.println(CYAN + "└─────────────────────────────────────────────────────────────────────────────────────┘" + RESET);
    }

    /**
     * Display detailed information for a single movie
     * @param movie The movie to display
     */
    public void displayMovieDetails(Movie movie) {
        if (movie == null) {
            System.out.println(RED + "No movie details available." + RESET);
            return;
        }

        System.out.println();
        System.out.println(CYAN + BOLD + "╔══════════════════════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(CYAN + BOLD + "║" + YELLOW + "                         🎬 MOVIE DETAILS 🎬                             " + CYAN + "║" + RESET);
        System.out.println(CYAN + BOLD + "╠══════════════════════════════════════════════════════════════════════════╣" + RESET);

        printDetailLine("ID", String.valueOf(movie.getId()));
        printDetailLine("Title", movie.getTitle());
        printDetailLine("Release Date", movie.getReleaseDate() != null ? movie.getReleaseDate() : "N/A");
        printDetailLine("Rating", formatRating(movie.getRating()));
        printDetailLine("Language", formatLanguage(movie.getOriginalLanguage()));

        // Overview (multi-line)
        System.out.printf(CYAN + "║" + RESET + "  %-12s" + " ", "Overview:");
        String overview = movie.getOverview();
        if (overview == null || overview.isEmpty()) {
            System.out.println("N/A");
        } else {
            System.out.println();
            // Wrap long text
            int maxWidth = 68;
            int start = 0;
            while (start < overview.length()) {
                int end = Math.min(start + maxWidth, overview.length());
                String line = overview.substring(start, end);
                System.out.printf(CYAN + "║" + RESET + "    %s", line);
                // Padding
                int padding = 71 - 4 - line.length();
                for (int i = 0; i < Math.max(0, padding); i++) {
                    System.out.print(" ");
                }
                System.out.println(CYAN + "║" + RESET);
                start = end;
            }
        }

        printDetailLine("Trailer", movie.getTrailerUrl() != null ? movie.getTrailerUrl() : "N/A");

        System.out.println(CYAN + BOLD + "╚══════════════════════════════════════════════════════════════════════════╝" + RESET);
        System.out.println();
        System.out.println(GREEN + "Press ENTER to return to results..." + RESET);
        scanner.nextLine();
    }

    /**
     * Print a single line in the movie detail view
     */
    private void printDetailLine(String label, String value) {
        System.out.printf(CYAN + "║" + RESET + "  " + BOLD + "%-12s" + RESET + " %s", label, value);
        int padding = 71 - 2 - 12 - 1 - value.length();
        for (int i = 0; i < Math.max(0, padding); i++) {
            System.out.print(" ");
        }
        System.out.println(CYAN + "║" + RESET);
    }

    /**
     * Get user navigation input
     * @return The user's choice
     */
    public String getNavigationChoice() {
        System.out.print(YELLOW + BOLD + "[>] Enter your choice: " + RESET);
        return scanner.nextLine().trim().toLowerCase();
    }

    /**
     * Get movie ID for detail view
     * @return The movie ID entered by user
     */
    public int getMovieIdForDetails() {
        System.out.print(YELLOW + BOLD + "[>] Enter movie ID to view details: " + RESET);
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print(RED + "[!] Invalid ID. Please enter a numeric movie ID: " + RESET);
            }
        }
    }

    /**
     * Get page number for "Go to page" feature
     * @param maxPage Maximum valid page number
     * @return The page number entered by user
     */
    public int getPageNumber(int maxPage) {
        System.out.printf(YELLOW + BOLD + "[>] Enter page number (1-%d): " + RESET, maxPage);
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int page = Integer.parseInt(input);
                if (page >= 1 && page <= maxPage) {
                    return page;
                } else {
                    System.out.printf(RED + "[!] Invalid page. Enter a number between 1 and %d: " + RESET, maxPage);
                }
            } catch (NumberFormatException e) {
                System.out.printf(RED + "[!] Invalid input. Enter a number between 1 and %d: " + RESET, maxPage);
            }
        }
    }

    /**
     * Display an error message
     * @param message The error message
     */
    public void displayError(String message) {
        System.out.println();
        System.out.println(RED + BOLD + "┌──────────────────────────────────────────────────────────────────────────┐" + RESET);
        System.out.printf(RED + BOLD + "│  ERROR: %-63s│%n", truncate(message, 63) + RESET);
        System.out.println(RED + BOLD + "└──────────────────────────────────────────────────────────────────────────┘" + RESET);
        System.out.println();
    }

    /**
     * Display a loading message
     * @param message The loading message
     */
    public void displayLoading(String message) {
        System.out.println(YELLOW + "  ⏳ " + message + "..." + RESET);
    }

    /**
     * Display a success message
     * @param message The success message
     */
    public void displaySuccess(String message) {
        System.out.println(GREEN + "  ✓ " + message + RESET);
    }

    /**
     * Display exit message
     */
    public void displayExitMessage() {
        System.out.println();
        System.out.println(CYAN + BOLD + "╔══════════════════════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(CYAN + BOLD + "║" + GREEN + "           Thank you for using Movie Search System! Goodbye! 🎬           " + CYAN + "║" + RESET);
        System.out.println(CYAN + BOLD + "╚══════════════════════════════════════════════════════════════════════════╝" + RESET);
        System.out.println();
    }

    /**
     * Clear the console screen
     */
    public void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
            }
        } catch (Exception e) {
            // If clearing fails, just print some newlines
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

    /**
     * Truncate a string to specified length
     */
    private String truncate(String str, int maxLength) {
        if (str == null) return "N/A";
        if (str.length() <= maxLength) return str;
        return str.substring(0, maxLength - 3) + "...";
    }

    /**
     * Format rating with stars
     */
    private String formatRating(double rating) {
        int fullStars = (int) (rating / 2); // Convert to 5-star scale
        StringBuilder stars = new StringBuilder();
        for (int i = 0; i < fullStars; i++) {
            stars.append("⭐");
        }
        return String.format("%.1f/10 %s", rating, stars.toString());
    }

    /**
     * Format language code to full name
     */
    private String formatLanguage(String code) {
        if (code == null) return "Unknown";
        switch (code.toLowerCase()) {
            case "en": return "English";
            case "es": return "Spanish";
            case "fr": return "French";
            case "de": return "German";
            case "it": return "Italian";
            case "ja": return "Japanese";
            case "ko": return "Korean";
            case "zh": return "Chinese";
            case "hi": return "Hindi";
            case "th": return "Thai";
            case "vi": return "Vietnamese";
            default: return code.toUpperCase();
        }
    }

    /**
     * Close the scanner
     */
    public void close() {
        scanner.close();
    }
}