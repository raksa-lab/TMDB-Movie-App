package moviesearch.dto;

import java.util.List;

/**
 * Wrapper class for the videos API response.
 * TMDB returns videos in a "results" array.
 */
public class VideosList {
    private List<VideoResponse> results;

    public List<VideoResponse> getResults() {
        return results;
    }

    public void setResults(List<VideoResponse> results) {
        this.results = results;
    }

    /**
     * Get the first trailer from the list
     * @return First YouTube trailer found, or null
     */
    public VideoResponse getFirstTrailer() {
        if (results == null) {
            return null;
        }
        for (VideoResponse video : results) {
            if (video.isTrailer() && video.isYouTube()) {
                return video;
            }
        }
        // If no trailer, return first YouTube video
        for (VideoResponse video : results) {
            if (video.isYouTube()) {
                return video;
            }
        }
        return null;
    }
}