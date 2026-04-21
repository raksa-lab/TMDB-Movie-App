package moviesearch.api;

import moviesearch.utils.Constants;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * API Client for making HTTP requests to TMDB API.
 * Uses Java 11+ modern HttpClient for efficient requests.
 */
public class ApiClient {
    private final HttpClient httpClient;
    private final String baseUrl;
    private final String apiKey;

    /**
     * Constructor initializes the HTTP client
     */
    public ApiClient() {
        this.baseUrl = Constants.BASE_URL;
        this.apiKey = Constants.API_KEY;

        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();
    }

    /**
     * Make a GET request to the specified endpoint
     * @param endpoint The API endpoint (e.g., "/search/movie")
     * @param queryString The query string parameters (e.g., "query=batman&page=1")
     * @return JSON response string
     * @throws Exception if request fails
     */
    public String get(String endpoint, String queryString) throws Exception {
        String url = buildUrl(endpoint, queryString);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .header("Authorization", "Bearer " + Constants.BEARER_TOKEN)
                .timeout(Duration.ofSeconds(30))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("API request failed with status: " + response.statusCode() +
                    " - " + response.body());
        }

        return response.body();
    }

    /**
     * Make a GET request to the specified endpoint without additional query params
     * @param endpoint The API endpoint
     * @return JSON response string
     * @throws Exception if request fails
     */
    public String get(String endpoint) throws Exception {
        return get(endpoint, "");
    }

    /**
     * Build the full URL with API key and query parameters
     * @param endpoint The API endpoint
     * @param queryString Additional query parameters
     * @return Full URL string
     */
    private String buildUrl(String endpoint, String queryString) {
        StringBuilder url = new StringBuilder(baseUrl);
        url.append(endpoint);
        url.append("?api_key=").append(apiKey);

        if (queryString != null && !queryString.isEmpty()) {
            url.append("&").append(queryString);
        }

        return url.toString();
    }

    /**
     * URL encode a string for use in query parameters
     * @param value The string to encode
     * @return URL encoded string
     */
    public static String urlEncode(String value) {
        try {
            return java.net.URLEncoder.encode(value, "UTF-8");
        } catch (Exception e) {
            return value.replace(" ", "+");
        }
    }
}