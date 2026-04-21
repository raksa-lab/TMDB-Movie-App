package moviesearch.api;

import moviesearch.utils.Constants;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class ApiClient {
    private final HttpClient httpClient;
    private final String baseUrl;
    private final String apiKey;

    public ApiClient() {
        this.baseUrl = Constants.BASE_URL;
        this.apiKey = Constants.API_KEY;

        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();
    }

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

    public String get(String endpoint) throws Exception {
        return get(endpoint, "");
    }

    private String buildUrl(String endpoint, String queryString) {
        StringBuilder url = new StringBuilder(baseUrl);
        url.append(endpoint);
        url.append("?api_key=").append(apiKey);

        if (queryString != null && !queryString.isEmpty()) {
            url.append("&").append(queryString);
        }

        return url.toString();
    }

    public static String urlEncode(String value) {
        try {
            return java.net.URLEncoder.encode(value, "UTF-8");
        } catch (Exception e) {
            return value.replace(" ", "+");
        }
    }
}