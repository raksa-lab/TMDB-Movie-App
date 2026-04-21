package moviesearch.ui;

import moviesearch.dto.SearchResult;
import moviesearch.models.Movie;
import moviesearch.utils.Constants;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final Scanner scanner;

    private static final String RESET = Constants.ANSI_RESET;
    private static final String WHITE = Constants.ANSI_WHITE;
    private static final String CYAN = Constants.ANSI_CYAN;
    private static final String YELLOW = Constants.ANSI_YELLOW;
    private static final String GREEN = Constants.ANSI_GREEN;
    private static final String RED = Constants.ANSI_RED;
    private static final String PURPLE = Constants.ANSI_PURPLE;
    private static final String BOLD = Constants.ANSI_BOLD;

    public ConsoleUI() {
        this.scanner = new Scanner(System.in);
    }

    public void displayBanner() {
        clearScreen();
        System.out.println();
        System.out.println(CYAN + BOLD + "╔══════════════════════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(CYAN + BOLD + "║" + YELLOW + "                        MOVIE SEARCH SYSTEM                               " + CYAN + "║" + RESET);
        System.out.println(CYAN + BOLD + "║" + GREEN + "                  Your Ultimate Movie Discovery Tool                     " + CYAN + "║" + RESET);
        System.out.println(CYAN + BOLD + "╚══════════════════════════════════════════════════════════════════════════╝" + RESET);
        System.out.println();
    }

    public String promptMovieTitle() {
        System.out.println(CYAN + "────────────────────────────────────────────────────────────────────────────" + RESET);
        System.out.print(YELLOW + BOLD + "Enter movie title: " + RESET);
        String input = scanner.nextLine().trim();

        while (input.isEmpty()) {
            System.out.print(RED + "Title cannot be empty. Try again: " + RESET);
            input = scanner.nextLine().trim();
        }

        return input;
    }

    public void displaySearchResults(SearchResult result) {
        if (result == null || result.isEmpty()) {
            System.out.println();
            displayMessageBox(RED, "No movies found for your search query.");
            System.out.println();
            return;
        }

        System.out.println();
        displayMessageBox(GREEN, "Found " + result.getTotalResults() + " movie(s)");
        System.out.println();
        displayResultsTable(result.getResults());
        displayPagination(result);
        displayNavigationMenu(result);
    }

    private void displayResultsTable(List<Movie> movies) {
        Table table = new Table(5);
        CellStyle centered = createCenteredCellStyle();

        table.setColumnWidth(0, 8, 8);
        table.setColumnWidth(1, 35, 35);
        table.setColumnWidth(2, 12, 12);
        table.setColumnWidth(3, 7, 7);
        table.setColumnWidth(4, 30, 30);

        table.addCell("ID", centered);
        table.addCell("Title", centered);
        table.addCell("Release Date", centered);
        table.addCell("Rating", centered);
        table.addCell("Trailer URL", centered);

        for (Movie movie : movies) {
            String id = String.valueOf(movie.getId());
            String title = truncate(movie.getTitle(), 32);
            String releaseDate = movie.getReleaseDate() != null && !movie.getReleaseDate().isEmpty()
                    ? movie.getReleaseDate() : "N/A";
            String rating = String.format("%.1f", movie.getRating());
            String trailer = movie.getTrailerUrl() != null
                    ? truncate(movie.getTrailerUrl().replace("https://www.youtube.com/watch?v=", "youtu.be/"), 28)
                    : "N/A";

            table.addCell(id, centered);
            table.addCell(title);
            table.addCell(releaseDate, centered);
            table.addCell(rating, centered);
            table.addCell(trailer);
        }

        System.out.println(WHITE + table.render() + RESET);
    }

    private void displayPagination(SearchResult result) {
        System.out.println();
        System.out.println(GREEN + BOLD + String.format("Page %d of %d | Total Results: %d",
                result.getPage(), result.getTotalPages(), result.getTotalResults()) + RESET);
        System.out.println();
    }

    private void displayNavigationMenu(SearchResult result) {
        Table menuTable = new Table(3);
        CellStyle centered = createCenteredCellStyle();

        menuTable.setColumnWidth(0, 22, 22);
        menuTable.setColumnWidth(1, 22, 22);
        menuTable.setColumnWidth(2, 22, 22);

        menuTable.addCell("[n] Next", centered);
        menuTable.addCell(result.hasPreviousPage() ? "[p] Previous" : "[p] Previous (N/A)", centered);
        menuTable.addCell("[g] Go To Page", centered);
        menuTable.addCell("[md] Movie Detail", centered);
        menuTable.addCell("[s] New Search", centered);
        menuTable.addCell("[e] Exit", centered);

        System.out.println(WHITE + menuTable.render() + RESET);
    }

    public void displayMovieDetails(Movie movie) {
        if (movie == null) {
            displayMessageBox(RED, "No movie details available.");
            return;
        }

        System.out.println();
        displayMessageBox(PURPLE, "MOVIE DETAILS");

        Table detailsTable = new Table(2);
        CellStyle centered = createCenteredCellStyle();
        detailsTable.setColumnWidth(0, 16, 16);
        detailsTable.setColumnWidth(1, 58, 58);

        addDetailRow(detailsTable, centered, "ID", String.valueOf(movie.getId()));
        addDetailRow(detailsTable, centered, "Title", movie.getTitle());
        addDetailRow(detailsTable, centered, "Release Date", movie.getReleaseDate());
        addDetailRow(detailsTable, centered, "Rating", formatRating(movie.getRating()));
        addDetailRow(detailsTable, centered, "Language", formatLanguage(movie.getOriginalLanguage()));

        List<String> overviewLines = wrapText(movie.getOverview(), 58);
        addDetailRow(detailsTable, centered, "Overview", overviewLines.get(0));
        for (int i = 1; i < overviewLines.size(); i++) {
            addDetailRow(detailsTable, centered, "", overviewLines.get(i));
        }

        addDetailRow(detailsTable, centered, "Trailer", movie.getTrailerUrl());
        System.out.println(WHITE + detailsTable.render() + RESET);

        System.out.println();
        System.out.println(GREEN + BOLD + "Press ENTER to return to results..." + RESET);
        scanner.nextLine();
    }

    private void addDetailRow(Table table, CellStyle labelStyle, String label, String value) {
        table.addCell(label, labelStyle);
        table.addCell((value == null || value.isEmpty()) ? "N/A" : value);
    }

    public String getNavigationChoice() {
        System.out.print(YELLOW + BOLD + "Enter your choice: " + RESET);
        return scanner.nextLine().trim().toLowerCase();
    }

    public int getMovieIdForDetails() {
        System.out.print(YELLOW + BOLD + "Enter movie ID to view details: " + RESET);
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print(RED + "Invalid ID. Please enter a numeric movie ID: " + RESET);
            }
        }
    }

    public int getPageNumber(int maxPage) {
        System.out.printf(YELLOW + BOLD + "Enter page number (1-%d): " + RESET, maxPage);
        while (true) {
            try {
                int page = Integer.parseInt(scanner.nextLine().trim());
                if (page >= 1 && page <= maxPage) {
                    return page;
                }
                System.out.printf(RED + "Invalid page. Enter a number between 1 and %d: " + RESET, maxPage);
            } catch (NumberFormatException e) {
                System.out.printf(RED + "Invalid input. Enter a number between 1 and %d: " + RESET, maxPage);
            }
        }
    }

    public void displayError(String message) {
        System.out.println();
        displayMessageBox(RED, "ERROR: " + message);
        System.out.println();
    }

    public void displayLoading(String message) {
        System.out.println(YELLOW + "Loading: " + message + "..." + RESET);
    }

    public void displaySuccess(String message) {
        System.out.println(GREEN + "Success: " + message + RESET);
    }

    public void displayExitMessage() {
        System.out.println();
        displayMessageBox(CYAN, "Thank you for using Movie Search System! Goodbye!");
        System.out.println();
    }

    public void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

    private String truncate(String str, int maxLength) {
        if (str == null || str.trim().isEmpty()) return "N/A";
        if (str.length() <= maxLength) return str;
        return str.substring(0, maxLength - 3) + "...";
    }

    private void displayMessageBox(String color, String message) {
        Table messageTable = new Table(1);
        messageTable.setColumnWidth(0, 74, 74);
        messageTable.addCell(truncate(message, 74), createCenteredCellStyle());
        System.out.println(color + BOLD + messageTable.render() + RESET);
    }

    private CellStyle createCenteredCellStyle() {
        for (CellStyle.HorizontalAlign align : CellStyle.HorizontalAlign.values()) {
            if ("center".equalsIgnoreCase(align.name())) {
                return new CellStyle(align);
            }
        }
        return new CellStyle();
    }

    private List<String> wrapText(String text, int width) {
        List<String> lines = new ArrayList<>();
        String value = (text == null || text.trim().isEmpty()) ? "N/A" : text.trim();

        StringBuilder currentLine = new StringBuilder();
        String[] words = value.split(" ");
        for (String word : words) {
            if (currentLine.length() > 0 && currentLine.length() + word.length() + 1 > width) {
                lines.add(currentLine.toString());
                currentLine = new StringBuilder();
            }
            if (currentLine.length() > 0) {
                currentLine.append(' ');
            }
            currentLine.append(word);
        }
        if (currentLine.length() > 0) {
            lines.add(currentLine.toString());
        }
        if (lines.isEmpty()) {
            lines.add("N/A");
        }
        return lines;
    }

    private String formatRating(double rating) {
        int fullStars = (int) (rating / 2);
        StringBuilder stars = new StringBuilder();
        for (int i = 0; i < fullStars; i++) {
            stars.append("*");
        }
        return String.format("%.1f/10 %s", rating, stars.toString());
    }

    private String formatLanguage(String code) {
        if (code == null || code.isEmpty()) return "Unknown";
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

    public void close() {
        scanner.close();
    }
}
