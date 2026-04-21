package moviesearch.dto;

import moviesearch.models.Movie;
import java.util.List;

public class SearchResult {
    private int page;
    private List<Movie> results;
    private int totalPages;
    private int totalResults;

    public SearchResult() {
    }

    public SearchResult(int page, List<Movie> results, int totalPages, int totalResults) {
        this.page = page;
        this.results = results;
        this.totalPages = totalPages;
        this.totalResults = totalResults;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public List<Movie> getResults() {
        return results;
    }

    public void setResults(List<Movie> results) {
        this.results = results;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public int getTotalResults() {
        return totalResults;
    }

    public void setTotalResults(int totalResults) {
        this.totalResults = totalResults;
    }

    public boolean hasNextPage() {
        return page < totalPages;
    }

    public boolean hasPreviousPage() {
        return page > 1;
    }

    public boolean isEmpty() {
        return results == null || results.isEmpty();
    }

    @Override
    public String toString() {
        return String.format("SearchResult{page=%d, totalResults=%d, totalPages=%d, resultCount=%d}",
                page, totalResults, totalPages, results != null ? results.size() : 0);
    }
}